package com.sample.basics.controller;

import com.sample.basics.DTO.WeatherDTO;
import com.sample.basics.service.WeatherReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")

public class WeatherReportController {

    @Autowired
    public WeatherReportService weatherReportService;


    @GetMapping
    public ResponseEntity<?> getWeatherReport(@RequestParam String city) {
        try {
            WeatherDTO dto = weatherReportService.getWeatherInfo(city);

            System.out.println(dto.getCity());
            System.out.println(dto.getDescription());
            System.out.println(dto.getTemperature());

            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error " + e.getMessage());
        }
    }

}
