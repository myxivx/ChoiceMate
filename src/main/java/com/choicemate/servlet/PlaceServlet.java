package com.choicemate.servlet;

import com.choicemate.model.request.PlaceRequest;
import com.choicemate.model.response.ApiResponse;
import com.choicemate.model.response.RecommendationItem;
import com.choicemate.service.PlaceService;
import com.choicemate.util.JsonUtil;
import com.choicemate.util.ValidationUtil;

import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class PlaceServlet extends HttpServlet {

    private final PlaceService service = new PlaceService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            PlaceRequest pr = JsonUtil.parseRequest(req, PlaceRequest.class);
            if (pr == null || !pr.isValid()) {
                write(resp, ApiResponse.fail("목적은 필수입니다.", "INVALID_INPUT")); return;
            }
            if (pr.getPurpose()!=null) pr.setPurpose(ValidationUtil.sanitize(pr.getPurpose()));
            if (pr.getLocation()!=null) pr.setLocation(ValidationUtil.sanitize(pr.getLocation()));
            if (pr.getAtmosphere()!=null) pr.setAtmosphere(ValidationUtil.sanitize(pr.getAtmosphere()));
            if (pr.getPlaceType()!=null) pr.setPlaceType(ValidationUtil.sanitize(pr.getPlaceType()));

            List<RecommendationItem> items = service.recommend(pr);
            Map<String,Object> data = new HashMap<>();
            data.put("recommendations", items);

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
