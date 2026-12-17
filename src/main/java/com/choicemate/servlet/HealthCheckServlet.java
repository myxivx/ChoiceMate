package com.choicemate.servlet;

import com.choicemate.model.response.ApiResponse;
import com.choicemate.util.JsonUtil;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.OffsetDateTime;

public class HealthCheckServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        var data = new java.util.HashMap<String, Object>();
        data.put("status", "UP");
        data.put("timestamp", OffsetDateTime.now().toString());
        data.put("version", "1.0.0");
        String json = JsonUtil.toJson(ApiResponse.success(data, "서버가 정상 동작 중입니다."));
        resp.getWriter().write(json);
    }
}
