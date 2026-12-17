package com.choicemate.service;

import com.choicemate.model.request.FoodRequest;
import com.choicemate.model.response.RecommendationItem;

import java.util.*;
import java.util.stream.Collectors;

public class FoodService {

    private static final Map<String, List<String>> MOOD_MAP = Map.of(
            "든든", List.of("국밥","칼국수","부대찌개","수육국밥"),
            "가벼움", List.of("샐러드","초밥","비빔국수","쌀국수"),
            "매콤", List.of("짬뽕","떡볶이","마라탕","김치찌개"),
            "따뜻", List.of("칼국수","우동","라멘","순두부찌개")
    );

    private static final Map<String, String> EMOJI = Map.ofEntries(
            Map.entry("국밥","🍲"), Map.entry("칼국수","🍜"), Map.entry("부대찌개","🥘"),
            Map.entry("수육국밥","🍲"), Map.entry("샐러드","🥗"), Map.entry("초밥","🍣"),
            Map.entry("비빔국수","🍜"), Map.entry("쌀국수","🍜"), Map.entry("짬뽕","🍜"),
            Map.entry("떡볶이","🍢"), Map.entry("마라탕","🍲"), Map.entry("김치찌개","🥘"),
            Map.entry("우동","🍜"), Map.entry("라멘","🍜"), Map.entry("순두부찌개","🥘")
    );

    public List<RecommendationItem> recommend(FoodRequest req) {
        String mood = Optional.ofNullable(req.getMood()).orElse("").toLowerCase(Locale.ROOT);
        String exclude = Optional.ofNullable(req.getExclude()).orElse("");
        Set<String> excluded = Arrays.stream(exclude.split(","))
                .map(String::trim).filter(s->!s.isEmpty()).collect(Collectors.toSet());

        // 키워드 매핑
        List<String> pool = new ArrayList<>();
        if (mood.contains("비") || mood.contains("춥") || mood.contains("따뜻")) pool.addAll(MOOD_MAP.get("따뜻"));
        if (mood.contains("든든") || mood.contains("배고파")) pool.addAll(MOOD_MAP.get("든든"));
        if (mood.contains("가볍") || mood.contains("깔끔")) pool.addAll(MOOD_MAP.get("가벼움"));
        if (mood.contains("매운") || mood.contains("얼큰")) pool.addAll(MOOD_MAP.get("매콤"));

        // 선호 반영(있다면 가중)
        String cuisine = Optional.ofNullable(req.getCuisine()).orElse("");
        if (cuisine.contains("한식")) pool.addAll(List.of("국밥","김치찌개","순두부찌개","비빔국수"));
        if (cuisine.contains("일식")) pool.addAll(List.of("라멘","초밥","우동"));
        if (cuisine.contains("중식")) pool.addAll(List.of("짬뽕","마라탕"));
        if (cuisine.contains("양식")) pool.addAll(List.of("파스타","스테이크"));
        if (cuisine.contains("분식")) pool.addAll(List.of("떡볶이","라볶이"));

        if (pool.isEmpty()) {
            pool = new ArrayList<>(List.of("국밥","칼국수","초밥","파스타","쌀국수","김치찌개","순두부찌개"));
        }

        // 제외 필터
        pool = pool.stream().filter(n-> excluded.stream().noneMatch(n::contains)).collect(Collectors.toList());

        // 상위 3개 샘플
        Collections.shuffle(pool);
        List<String> picks = pool.stream().distinct().limit(3).collect(Collectors.toList());

        List<RecommendationItem> items = new ArrayList<>();
        int idx=1;
        for (String name : picks) {
            RecommendationItem it = new RecommendationItem();
            it.setId(idx++);
            it.setName(name);
            it.setEmoji(EMOJI.getOrDefault(name, "🍽️"));
            it.setCategory(guessCategory(name));
            it.setReason(buildReason(name, req));
            it.setTags(List.of("빠른식사","가성비","인기메뉴"));
            it.setEstimatedPrice(estimatePrice(name));
            items.add(it);
        }
        return items;
    }

    private String guessCategory(String name){
        if (List.of("초밥","라멘","우동").contains(name)) return "일식";
        if (List.of("짬뽕","마라탕").contains(name)) return "중식";
        if (List.of("파스타","스테이크").contains(name)) return "양식";
        return "한식";
    }

    private String estimatePrice(String n){
        if (List.of("스테이크").contains(n)) return "2~4만원";
        if (List.of("초밥","파스타").contains(n)) return "1.2~2만원";
        return "8천~1.2만원";
    }

    private String buildReason(String name, FoodRequest r){
        StringBuilder sb = new StringBuilder();
        if (r.getPeople()!=null && r.getPeople()>=3) sb.append("여럿이 먹기 좋아요. ");
        if (r.getMood()!=null && r.getMood().contains("따뜻")) sb.append("따뜻한 메뉴로 ");
        if (r.getExclude()!=null && !r.getExclude().isBlank()) sb.append("제외 조건을 반영해 ");
        sb.append(name).append("을(를) 추천해요.");
        return sb.toString();
    }
}
