package com.choicemate.servlet;

import com.choicemate.model.response.ApiResponse;
import com.choicemate.service.WeatherService;
import com.choicemate.util.JsonUtil;

import javax.servlet.http.*;
import java.io.IOException;

public class WeatherServlet extends HttpServlet {

    private final WeatherService service = new WeatherService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String city = req.getParameter("city");
            String lat = req.getParameter("lat");
            String lon = req.getParameter("lon");

            var data = (city != null && !city.isBlank())
                    ? service.currentByCity(city)
                    : service.currentByLatLon(Double.parseDouble(lat), Double.parseDouble(lon));

            resp.setContentType("application/json; charset=UTF-8");
            resp.getWriter().write(JsonUtil.toJson(ApiResponse.success(data, "날씨 정보를 가져왔습니다.")));
        } catch (Exception e) {
            resp.getWriter().write(JsonUtil.toJson(ApiResponse.fail("날씨 API 오류: "+e.getMessage(), "WEATHER_ERROR")));
        }
    }
}
