package com.choicemate.model.request;

public class PlaceRequest {
    private String purpose;
    private String atmosphere;
    private String placeType;
    private String location;
    private String duration;
    private String budget;
    private boolean withPets;

    public boolean isValid() {
        return purpose != null && !purpose.trim().isEmpty();
    }

    public String getPurpose()           { return purpose; }
    public void setPurpose(String v)     { this.purpose = v; }
    public String getAtmosphere()        { return atmosphere; }
    public void setAtmosphere(String v)  { this.atmosphere = v; }
    public String getPlaceType()         { return placeType; }
    public void setPlaceType(String v)   { this.placeType = v; }
    public String getLocation()          { return location; }
    public void setLocation(String v)    { this.location = v; }
    public String getDuration()          { return duration; }
    public void setDuration(String v)    { this.duration = v; }
    public String getBudget()            { return budget; }
    public void setBudget(String v)      { this.budget = v; }
    public boolean isWithPets()          { return withPets; }
    public void setWithPets(boolean v)   { this.withPets = v; }
}
