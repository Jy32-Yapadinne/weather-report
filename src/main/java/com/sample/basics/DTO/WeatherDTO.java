package com.sample.basics.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class WeatherDTO {

    private String city;
    private double temperature;
    private int humidity;
    private String description;

}
