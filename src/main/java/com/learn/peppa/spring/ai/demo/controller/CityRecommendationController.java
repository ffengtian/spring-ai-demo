package com.learn.peppa.spring.ai.demo.controller;

import com.learn.peppa.spring.ai.demo.service.CityRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/city")
@CrossOrigin(origins = "*")
public class CityRecommendationController {

    @Autowired
    private CityRecommendationService cityRecommendationService;

    @GetMapping("/recommendations")
    public Map<String, Object> getCityRecommendations(@RequestParam String cityName) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String recommendations = cityRecommendationService.getCityRecommendations(cityName);
            response.put("success", true);
            response.put("city", cityName);
            response.put("recommendations", recommendations);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
        }
        
        return response;
    }

    @PostMapping("/recommendations")
    public Map<String, Object> getCityRecommendationsPost(@RequestBody Map<String, String> request) {
        String cityName = request.get("cityName");
        return getCityRecommendations(cityName);
    }

    @GetMapping("/test")
    public Map<String, Object> testConnection() {
        Map<String, Object> response = new HashMap<>();
        try {
            String result = cityRecommendationService.getCityRecommendations("测试");
            response.put("success", true);
            response.put("message", "API连接成功");
            response.put("result", result);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            response.put("errorType", e.getClass().getSimpleName());
        }
        return response;
    }
}
