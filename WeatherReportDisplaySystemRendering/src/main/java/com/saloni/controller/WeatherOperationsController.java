package com.saloni.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.saloni.model.Weather;

@Controller
public class WeatherOperationsController {
@RequestMapping("/weather")
	public String showWeather(Map<String , Object>map)
{
	Weather weather = new Weather("Hyderabad","32c", "Sunny","60%");
map.put("WeatherDetails", weather);	
	return "display";
}
}
