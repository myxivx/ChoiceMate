package com.choicemate.external;

import com.choicemate.util.EnvLoader;
import okhttp3.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class WeatherClient {
    private static final OkHttpClient http = new OkHttpClient();

    private static String apiKey() {
        String key = EnvLoader.get("WEATHER_API_KEY");
        if (key == null || key.isEmpty()) key = EnvLoader.get("WEATHERAPIKEY");
        return key;
    }

    public static String currentByCity(String city) throws IOException {
        String key = apiKey();
        if (key == null || key.isEmpty()) throw new IOException("날씨 API 키 누락");
        String q = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" + q + "&appid=" + key + "&units=metric&lang=kr";
        return get(url);
    }

    public static String currentByLatLon(double lat, double lon) throws IOException {
        String key = apiKey();
        if (key == null || key.isEmpty()) throw new IOException("날씨 API 키 누락");
        String url = "https://api.openweathermap.org/data/2.5/weather?lat=" + lat + "&lon=" + lon + "&appid=" + key + "&units=metric&lang=kr";
        return get(url);
    }

    private static String get(String url) throws IOException {
        Request req = new Request.Builder().url(url).get().build();
        try (Response res = http.newCall(req).execute()) {
            String body = res.body() != null ? res.body().string() : "";
            if (!res.isSuccessful()) {
                throw new IOException("Weather API 실패: " + res.code() + " " + body);
            }
            return body;
        }
    }
}
