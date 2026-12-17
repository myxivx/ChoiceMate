package com.choicemate.model.request;

public class NearbyRequest {
    private String foodName;
    private double latitude;
    private double longitude;
    private int radius;

    public boolean isValid() {
        return foodName != null && !foodName.trim().isEmpty()
            && latitude != 0 && longitude != 0;
    }

    public int getRadius()              { return radius > 0 ? radius : 1000; }
    public String getFoodName()         { return foodName; }
    public void setFoodName(String v)   { this.foodName = v; }
    public double getLatitude()         { return latitude; }
    public void setLatitude(double v)   { this.latitude = v; }
    public double getLongitude()        { return longitude; }
    public void setLongitude(double v)  { this.longitude = v; }
    public void setRadius(int v)        { this.radius = v; }
}
