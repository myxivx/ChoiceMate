package com.choicemate.ai;

import com.choicemate.util.EnvLoader;
import okhttp3.*;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class OpenAIClient {
    private static final OkHttpClient http = new OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build();

    private static String apiKey() {
        String key = EnvLoader.get("OPENAI_API_KEY");
        if (key == null || key.isEmpty()) key = EnvLoader.get("OPENAIAPIKEY");
        return key;
    }

    private static String model() {
        String model = EnvLoader.get("OPENAI_MODEL");
        if (model == null || model.isEmpty()) model = EnvLoader.get("OPENAIMODEL");
        return (model == null || model.isEmpty()) ? "gpt-4o-mini" : model;
    }

    public static String chat(String prompt) throws IOException {
        if (apiKey() == null || apiKey().trim().isEmpty()) {
            throw new IOException("OpenAI API 키가 설정되지 않았습니다. src/main/resources/.env에 OPENAI_API_KEY를 입력하세요.");
        }

        String bodyJson = "{"
                + "\"model\":\"" + escapeJson(model()) + "\"," 
                + "\"messages\":["
                + "{\"role\":\"system\",\"content\":\"당신은 한국어로 답하는 추천 서비스 엔진입니다. 반드시 요청한 JSON 형식만 반환하세요.\"},"
                + "{\"role\":\"user\",\"content\":\"" + escapeJson(prompt) + "\"}"
                + "],"
                + "\"temperature\":0.7"
                + "}";

        Request req = new Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")
                .addHeader("Authorization", "Bearer " + apiKey())
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(bodyJson, MediaType.parse("application/json; charset=utf-8")))
                .build();

        try (Response res = http.newCall(req).execute()) {
            String responseBody = res.body() != null ? res.body().string() : "";
            if (!res.isSuccessful()) {
                throw new IOException("OpenAI 호출 실패: HTTP " + res.code() + " - " + responseBody);
            }
            return responseBody;
        }
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
