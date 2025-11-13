package com.nit.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class SeasonFinderServiceImpl implements ISeasonFinderService {

	
	@Override
	public String findSeason() 
	{
		//get system date 
		LocalDate ldate = LocalDate.now();
		
		//get current month value
		int month = ldate.getMonthValue();
		
		if(month>=3 && month<=6)
			return"Summer Season";
		
		else if(month>=7 && month<=10)
			return"Rainy Season";
		
		 else
		return	"Winter Season";
		
		
	}

}
