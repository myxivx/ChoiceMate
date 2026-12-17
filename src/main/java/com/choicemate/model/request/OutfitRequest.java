package com.choicemate.model.request;

public class OutfitRequest {
    private double temperature;
    private String weather;
    private String style;
    private String occasion;
    private String gender;
    private String season;

    public boolean isValid() {
        return weather != null && !weather.trim().isEmpty();
    }

    public String getAutoSeason() {
        if (season != null && !season.isEmpty()) return season;
        int month = java.time.LocalDate.now().getMonthValue();
        if (month >= 3 && month <= 5)  return "spring";
        if (month >= 6 && month <= 8)  return "summer";
        if (month >= 9 && month <= 11) return "fall";
        return "winter";
    }

    public double getTemperature()        { return temperature; }
    public void setTemperature(double v)  { this.temperature = v; }
    public String getWeather()            { return weather; }
    public void setWeather(String v)      { this.weather = v; }
    public String getStyle()              { return style; }
    public void setStyle(String v)        { this.style = v; }
    public String getOccasion()           { return occasion; }
    public void setOccasion(String v)     { this.occasion = v; }
    public String getGender()             { return gender; }
    public void setGender(String v)       { this.gender = v; }
    public String getSeason()             { return season; }
    public void setSeason(String v)       { this.season = v; }
}
