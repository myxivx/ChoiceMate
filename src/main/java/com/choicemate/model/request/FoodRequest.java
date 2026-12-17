package com.choicemate.model.request;

public class FoodRequest {
    private String mood;
    private String weather;
    private Integer people;
    private String mealTime;
    private String cuisine;
    private String exclude;
    private String budget;
    private String location;

    public boolean isValid() {
        return mood != null && !mood.trim().isEmpty();
    }

    public String getMood()           { return mood; }
    public void setMood(String v)     { this.mood = v; }
    public String getWeather()        { return weather; }
    public void setWeather(String v)  { this.weather = v; }
    public Integer getPeople()        { return people; }
    public void setPeople(Integer v)  { this.people = v; }
    public String getMealTime()       { return mealTime; }
    public void setMealTime(String v) { this.mealTime = v; }
    public String getCuisine()        { return cuisine; }
    public void setCuisine(String v)  { this.cuisine = v; }
    public String getExclude()        { return exclude; }
    public void setExclude(String v)  { this.exclude = v; }
    public String getBudget()         { return budget; }
    public void setBudget(String v)   { this.budget = v; }
    public String getLocation()       { return location; }
    public void setLocation(String v) { this.location = v; }
}
