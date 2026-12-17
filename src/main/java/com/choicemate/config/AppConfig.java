package com.choicemate.config;

import com.choicemate.util.EnvLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppConfig implements ServletContextListener {

    private static final Logger log = LoggerFactory.getLogger(AppConfig.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        log.info("=== ChoiceMate starting ===");
        EnvLoader.load();

        check("OPENAI_API_KEY", "OpenAI");
        check("WEATHER_API_KEY", "OpenWeather");
        check("NAVER_CLIENT_ID", "Naver");
        log.info("App Version: {}", EnvLoader.get("APP_VERSION", "1.0.0"));
        log.info("=== ChoiceMate started ===");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        log.info("=== ChoiceMate stopped ===");
    }

    private void check(String key, String name) {
        String v = EnvLoader.get(key);
        if (v == null || v.isEmpty() || v.startsWith("your_")) {
            log.warn("[{}] API key not set. Related features may be disabled.", name);
        } else {
            log.info("[{}] API key detected.", name);
        }
    }
}
