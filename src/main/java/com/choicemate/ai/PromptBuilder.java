package com.choicemate.ai;

import com.choicemate.model.request.*;

public class PromptBuilder {

    public static String forFood(FoodRequest r) {
        StringBuilder sb = new StringBuilder();
        sb.append("역할: 당신은 한국 사용자에게 일상 의사결정 도움을 주는 추천 전문가.\n");
        sb.append("작업: 음식 3가지를 추천하고 각 항목에 이모지, 카테고리, 추천 이유, 태그, 예상가격을 JSON으로 반환.\n");
        sb.append("출력형식: {\"recommendations\":[{");
        sb.append("\"name\":\"\", \"emoji\":\"\", \"category\":\"\", \"reason\":\"\", \"tags\":[], \"estimatedPrice\":\"\"}]} 만 출력.\n");
        sb.append("사용자 조건:\n");
        if (r.getMood()!=null) sb.append("- 기분: ").append(r.getMood()).append("\n");
        if (r.getWeather()!=null) sb.append("- 날씨: ").append(r.getWeather()).append("\n");
        if (r.getPeople()!=null) sb.append("- 인원: ").append(r.getPeople()).append("\n");
        if (r.getMealTime()!=null) sb.append("- 식사시간: ").append(r.getMealTime()).append("\n");
        if (r.getCuisine()!=null) sb.append("- 선호: ").append(r.getCuisine()).append("\n");
        if (r.getExclude()!=null) sb.append("- 제외: ").append(r.getExclude()).append("\n");
        if (r.getBudget()!=null) sb.append("- 예산: ").append(r.getBudget()).append("\n");
        return sb.toString();
    }

    public static String forPlace(PlaceRequest r) {
        return "역할: 일상 장소 추천 전문가.\n"
            + "작업: 목적/분위기/유형/지역을 고려해 3곳 추천. JSON으로 반환.\n"
            + "출력: {\"recommendations\":[{\"name\":\"\", \"emoji\":\"\", \"category\":\"\", "
            + "\"address\":\"\", \"reason\":\"\", \"tags\":[], \"naverMapUrl\":\"\", \"estimatedCost\":\"\", \"bestTime\":\"\"}]}\n"
            + "조건: purpose=" + n(r.getPurpose()) + ", atmosphere=" + n(r.getAtmosphere())
            + ", placeType=" + n(r.getPlaceType()) + ", location=" + n(r.getLocation());
    }

    public static String forOutfit(OutfitRequest r) {
        return "역할: 코디 추천 스타일리스트.\n"
            + "작업: 날씨/온도/상황/스타일에 맞춰 3가지 코디 세트 추천. JSON 반환.\n"
            + "출력: {\"weatherSummary\":\"\", \"recommendations\":[{\"title\":\"\", \"emoji\":\"\", "
            + "\"items\":{\"top\":\"\",\"bottom\":\"\",\"outer\":\"\",\"shoes\":\"\",\"accessory\":\"\"},"
            + "\"reason\":\"\",\"colorPalette\":[]}]} \n"
            + "조건: temp=" + r.getTemperature() + ", weather=" + n(r.getWeather())
            + ", style=" + n(r.getStyle()) + ", occasion=" + n(r.getOccasion())
            + ", gender=" + n(r.getGender()) + ", season=" + r.getAutoSeason();
    }

    private static String n(String s){ return s==null? "": s; }
}
