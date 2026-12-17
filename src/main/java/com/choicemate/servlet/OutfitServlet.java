package com.choicemate.servlet;

import com.choicemate.model.request.OutfitRequest;
import com.choicemate.model.response.ApiResponse;
import com.choicemate.service.OutfitService;
import com.choicemate.util.JsonUtil;
import com.choicemate.util.ValidationUtil;

import javax.servlet.http.*;
import java.io.IOException;
import java.util.Map;

public class OutfitServlet extends HttpServlet {

    private final OutfitService service = new OutfitService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            OutfitRequest or = JsonUtil.parseRequest(req, OutfitRequest.class);
            if (or == null || !or.isValid()) {
                write(resp, ApiResponse.fail("날씨 값은 임시로 필수입니다.", "INVALID_INPUT")); return;
            }
            if (or.getStyle()!=null) or.setStyle(ValidationUtil.sanitize(or.getStyle()));
            if (or.getOccasion()!=null) or.setOccasion(ValidationUtil.sanitize(or.getOccasion()));
            if (or.getWeather()!=null) or.setWeather(ValidationUtil.sanitize(or.getWeather()));

            Map<String,Object> data = service.recommend(or);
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
