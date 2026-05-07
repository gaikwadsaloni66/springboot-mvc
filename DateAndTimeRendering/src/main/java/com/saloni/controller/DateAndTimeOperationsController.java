package com.saloni.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.saloni.service.IDateAndTimeService;

@Controller
public class DateAndTimeOperationsController {
	@Autowired
	private IDateAndTimeService service;
	@RequestMapping("/showdateandtime")
public String showDateAndTime(Map <String , Object> map)
{
		map.put("CurrentDate", service.createDate());
		map.put("CurrentTime", service.createTime());
	return "display";
}
}
