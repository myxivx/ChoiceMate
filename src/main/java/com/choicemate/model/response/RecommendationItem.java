package com.choicemate.model.response;

import java.util.List;

public class RecommendationItem {
    private int id;
    private String name;
    private String emoji;
    private String category;
    private String reason;
    private List<String> tags;
    private String estimatedPrice;

    public int getId()                      { return id; }
    public void setId(int v)               { this.id = v; }
    public String getName()                { return name; }
    public void setName(String v)          { this.name = v; }
    public String getEmoji()               { return emoji; }
    public void setEmoji(String v)         { this.emoji = emoji; this.emoji = v; }
    public String getCategory()            { return category; }
    public void setCategory(String v)      { this.category = v; }
    public String getReason()              { return reason; }
    public void setReason(String v)        { this.reason = v; }
    public List<String> getTags()          { return tags; }
    public void setTags(List<String> v)    { this.tags = v; }
    public String getEstimatedPrice()      { return estimatedPrice; }
    public void setEstimatedPrice(String v){ this.estimatedPrice = v; }
}
