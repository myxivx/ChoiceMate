package com.choicemate.ai;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ResponseParser {
    // chat/completions의 단순 JSON 추출 (model 응답 형식에 맞춰 최소 구현)
    public static String extractContent(String openAiRawJson) {
        JsonObject root = JsonParser.parseString(openAiRawJson).getAsJsonObject();
        var choices = root.getAsJsonArray("choices");
        if (choices == null || choices.size()==0) return "";
        JsonObject first = choices.get(0).getAsJsonObject();
        JsonObject message = first.getAsJsonObject("message");
        JsonElement content = message.get("content");
        return content!=null ? content.getAsString() : "";
    }
}
