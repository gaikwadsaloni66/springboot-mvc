package com.saloni.service;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Service;
@Service
public class DateAndTimeImpl implements IDateAndTimeService
{

	@Override
	public LocalDate createDate() {
		
		return LocalDate.now();
	}

	@Override
	public LocalTime createTime() {
		// TODO Auto-generated method stub
	return LocalTime.now();
	}
	
}