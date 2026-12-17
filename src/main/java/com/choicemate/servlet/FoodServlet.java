package com.choicemate.servlet;

import com.choicemate.model.request.FoodRequest;
import com.choicemate.model.response.ApiResponse;
import com.choicemate.model.response.RecommendationItem;
import com.choicemate.service.FoodService;
import com.choicemate.util.JsonUtil;
import com.choicemate.util.ValidationUtil;

import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class FoodServlet extends HttpServlet {

    private final FoodService service = new FoodService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            FoodRequest fr = JsonUtil.parseRequest(req, FoodRequest.class);
            if (fr == null || !fr.isValid()) {
                write(resp, ApiResponse.fail("상황/기분은 필수입니다.", "INVALID_INPUT")); return;
            }
            // sanitize
            fr.setMood(ValidationUtil.sanitize(fr.getMood()));
            if (fr.getCuisine()!=null) fr.setCuisine(ValidationUtil.sanitize(fr.getCuisine()));
            if (fr.getExclude()!=null) fr.setExclude(ValidationUtil.sanitize(fr.getExclude()));

            List<RecommendationItem> items = service.recommend(fr);
            Map<String,Object> data = new HashMap<>();
            data.put("recommendations", items);
            data.put("followUpQuestion", "근처 맛집을 찾아드릴까요?");
            data.put("canSearchNearby", true);

            write(resp, ApiResponse.success(data, "추천이 완료되었습니다."));
        } catch (Exception e) {
            write(resp, ApiResponse.fail("서버 오류: "+e.getMessage(), "INTERNAL_ERROR"));
        }
    }

    private void write(HttpServletResponse resp, Object body) throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        resp.getWriter().write(JsonUtil.toJson(body));
    }
}
