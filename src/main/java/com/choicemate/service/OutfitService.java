package com.choicemate.service;

import com.choicemate.model.request.OutfitRequest;
import com.choicemate.model.response.RecommendationItem;

import java.util.*;

public class OutfitService {

    public Map<String, Object> recommend(OutfitRequest r){
        double t = r.getTemperature()==0 ? 20 : r.getTemperature();
        String weather = Optional.ofNullable(r.getWeather()).orElse("sunny");

        String summary = weatherKr(weather) + ", " + (int)t + "°C — " + tip(t);

        List<RecommendationItem> items = new ArrayList<>();
        items.add(make(1,"라이트 아우터 캐주얼","🧥",
                "얇은 재킷/셔츠 + 청바지 + 스니커즈", List.of("환절기","가벼움")));
        items.add(make(2,"포멀 미팅룩","👔",
                "셔츠 + 슬랙스 + 로퍼 (얇은 코트 옵션)", List.of("포멀","미팅")));
        items.add(make(3,"스트릿 데일리","🧢",
                "후디 + 조거팬츠 + 스니커즈", List.of("스트릿","편안함")));

        Map<String,Object> res = new HashMap<>();
        res.put("weatherSummary", summary);
        res.put("items", items);
        return res;
    }

    private String weatherKr(String w){
        if (w == null) return "맑음";
        switch (w) {
            case "cloudy": return "구름 많음";
            case "rainy":  return "비";
            case "snowy":  return "눈";
            case "windy":  return "바람";
            default:       return "맑음";
        }
    }
    
    private String tip(double t){
        if (t < 5) return "매우 추움";
        if (t < 12) return "쌀쌀함";
        if (t < 20) return "선선함";
        if (t < 27) return "따뜻함";
        return "더움";
    }

    private RecommendationItem make(int id, String title, String emoji, String reason, List<String> tags){
        RecommendationItem it = new RecommendationItem();
        it.setId(id); it.setName(title); it.setEmoji(emoji);
        it.setReason(reason); it.setTags(tags);
        return it;
    }
}
