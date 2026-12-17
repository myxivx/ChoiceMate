package com.choicemate.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class EnvLoader {

    private static final Logger logger = LoggerFactory.getLogger(EnvLoader.class);
    private static final Map<String, String> envMap = new HashMap<>();
    private static boolean loaded = false;

    public static synchronized void load() {
        if (loaded) return;

        try (InputStream is = EnvLoader.class.getClassLoader()
                .getResourceAsStream(".env")) {
            if (is != null) {
                parseStream(is);
                logger.info("[EnvLoader] .env 파일 로드 완료");
            } else {
                logger.warn("[EnvLoader] .env 파일을 찾을 수 없습니다.");
            }
        } catch (IOException e) {
            logger.error("[EnvLoader] .env 파일 읽기 실패: {}", e.getMessage());
        }

        loaded = true;
    }

    private static void parseStream(InputStream is) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(is, "UTF-8"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int idx = line.indexOf('=');
                if (idx > 0) {
                    String key   = line.substring(0, idx).trim();
                    String value = line.substring(idx + 1).trim();
                    value = value.replaceAll("^\"|\"$", "")
                                 .replaceAll("^'|'$", "");
                    envMap.put(key, value);
                }
            }
        }
    }

    public static String get(String key) {
        if (!loaded) load();
        String sysVal = System.getenv(key);
        if (sysVal != null && !sysVal.isEmpty()) return sysVal;
        return envMap.getOrDefault(key, "");
    }

    public static String get(String key, String defaultValue) {
        String val = get(key);
        return (val == null || val.isEmpty()) ? defaultValue : val;
    }

    public static int getInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(get(key));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
