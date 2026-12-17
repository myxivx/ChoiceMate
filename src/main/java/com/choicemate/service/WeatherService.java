package com.choicemate.service;

import com.choicemate.external.WeatherClient;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WeatherService {

    public JsonObject currentByCity(String city) throws Exception {
        String json = WeatherClient.currentByCity(city);
        return JsonParser.parseString(json).getAsJsonObject();
    }

    public JsonObject currentByLatLon(double lat, double lon) throws Exception {
        String json = WeatherClient.currentByLatLon(lat, lon);
        return JsonParser.parseString(json).getAsJsonObject();
    }
}
