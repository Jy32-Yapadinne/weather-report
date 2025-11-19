package com.sample.basics.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sample.basics.DTO.WeatherDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherReportService {

    @Autowired
    private RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${openweather.api.key}")
    private String apiKey;


    @Value("${openweather.api.url}")
    private String apiUrl;

    public WeatherDTO getWeatherInfo(String city) throws JsonProcessingException {


        apiUrl = apiUrl + "?q=" + city + "&appid=" + apiKey + "&units=metric";
        String response = restTemplate.getForObject(apiUrl, String.class);
        System.out.println("HI");


        JsonNode root = objectMapper.readTree(response);

        String name = root.path("name").asText();
        double temp = root.path("main").path("temp").asDouble();
        int humidity = root.path("main").path("humidity").asInt();
        String description = root.path("weather").get(0).path("description").asText();

        return new WeatherDTO(name, temp, humidity, description);
    }
}
