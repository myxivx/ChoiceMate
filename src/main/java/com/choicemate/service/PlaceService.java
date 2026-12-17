package com.choicemate.service;

import com.choicemate.model.request.PlaceRequest;
import com.choicemate.model.response.RecommendationItem;

import java.util.*;

public class PlaceService {

    public List<RecommendationItem> recommend(PlaceRequest r){
        String purpose = Optional.ofNullable(r.getPurpose()).orElse("데이트");
        String location = Optional.ofNullable(r.getLocation()).orElse("서울");

        List<RecommendationItem> list = new ArrayList<>();

        list.add(card(1, location+" 감성 카페", "☕", "카페",
                purpose+"에 어울리는 조용한 대화 공간", List.of("감성","대화"), null));
        list.add(card(2, location+" 전시/갤러리", "🖼️", "문화",
                "산책과 대화에 좋은 코스", List.of("문화","산책"), null));
        list.add(card(3, location+" 공원 산책", "🌳", "야외",
                "가벼운 산책과 휴식", List.of("야외","힐링"), null));

        return list;
    }

    private RecommendationItem card(int id, String name, String emoji, String cat,
                                    String reason, List<String> tags, String price){
        RecommendationItem it = new RecommendationItem();
        it.setId(id); it.setName(name); it.setEmoji(emoji);
        it.setCategory(cat); it.setReason(reason); it.setTags(tags);
        it.setEstimatedPrice(price);
        return it;
    }
}
