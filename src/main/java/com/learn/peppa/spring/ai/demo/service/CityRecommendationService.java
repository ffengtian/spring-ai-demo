package com.learn.peppa.spring.ai.demo.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class CityRecommendationService {

    private static final Logger logger = LoggerFactory.getLogger(CityRecommendationService.class);

    @Autowired
    private ChatModel chatModel;

    public String getCityRecommendations(String cityName) {
        logger.info("Getting city recommendations for: {}", cityName);
        
        String promptText = String.format(
            "请为城市'%s'推荐好玩的地方和好吃的美食。请按照以下格式回答：\n\n" +
            "## 好玩的地方\n" +
            "- [景点名称1]：简要描述\n" +
            "- [景点名称2]：简要描述\n" +
            "- [景点名称3]：简要描述\n\n" +
            "## 好吃的美食\n" +
            "- [美食名称1]：简要描述\n" +
            "- [美食名称2]：简要描述\n" +
            "- [美食名称3]：简要描述\n\n" +
            "请提供真实、实用的推荐信息。", 
            cityName
        );

        logger.info("Sending prompt to AI model: {}", promptText);
        
        try {
            Prompt prompt = new Prompt(promptText);
            ChatResponse response = chatModel.call(prompt);
            String result = response.getResult().getOutput().getText();
            logger.info("AI response received successfully");
            return result;
        } catch (Exception e) {
            logger.error("Error calling AI model: ", e);
            throw e;
        }
    }
}
