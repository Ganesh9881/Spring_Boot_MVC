package com.nit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.nit.service.ISeasonFinderService;

@Controller
public class SeasonFinderOperationController 
{
	@Autowired
	private ISeasonFinderService service;
	
	
	//handler method for home page
	@GetMapping("/")
	public String showHomePage()
	{
		System.out.println("SeasonFinderOperationController.showHomePage()");
		return"welcome";
		
	}
	
	@GetMapping("/season")
	public String showSeason(Map<String,Object>map)
	{
		System.out.println("SeasonFinderOperationController.showSeason()");
		
		//use Service
		String msg=service.findSeason();
		
		//add result as model attribute
		map.put("resultMsg", msg);
		
		//return LVN
		return"display";
		
	}
	

}
