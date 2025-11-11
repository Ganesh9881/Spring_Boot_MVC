package com.nit.controller;



import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

/*@Controller
public class ShowHomeController 
{
	
	@RequestMapping("/home")
	public String showHome()
	{
		return"welcome";
	}
	
}*/


/*Example code 1*/
/*@Controller
public class ShowHomeController
{
	@RequestMapping("/process")
	public String process(Map<String, Object>map)
	{
		System.out.println("ShowHomeController.process():: ShareMemory Object Class name ::"+map.getClass());
		//add model attribute to shared memeory
		map.put("attr1","val1");
		map.put("sysDt",LocalDateTime.now());
		
		
		//return LVN
		return "Show_data";
	}
}*/

/*Best of way representing shared memory becoz it makes the code non-invasive good practice*/


/*Example code 2*/

/*@Controller
public class ShowHomeController
{
	@RequestMapping("/process")
	public String process(Model model)
	{
		System.out.println("ShowHomeController.process():: ShareMemory Object Class name ::"+model.getClass());
		//add model attribute to shared memeory
		model.addAttribute("attr1","val1");
		model.addAttribute("sysDt",LocalDateTime.now());
		
		
		//return LVN
		return "Show_data";
	}
}
*/

/*This is bad pratice becoz madel (I) is spring api specific interface makes the code as invasive code*/


/*Example code 3*/

/*@Controller
public class ShowHomeController
{
	@RequestMapping("/process")
	public String process(ModelMap map)
	{
		System.out.println("ShowHomeController.process():: ShareMemory Object Class name ::"+map.getClass());
		//add model attribute to shared memeory
		map.put("attr1","val1");
		map.put("sysDt",LocalDateTime.now());
		
		
		//return LVN
		return "Show_data";
	}
}*/

/*Not good pratice becoz model map is spring api class code becomes invasive*/


/*Example code 4*/
/*@Controller
public class ShowHomeController
{
	@RequestMapping("/process")
	public Model process()
	{
		Model model = new BindingAwareModelMap(); //manually created shared memory
		
		//add model attribute to shared memory
		model.addAttribute("attr1", "val1");
		model.addAttribute("sysDt",LocalDateTime.now());
	return model;
	}
}

Taking handler method return type as model
here we need to create shared memeory to place the model attributes manually more over the lvn will be request path itself.

*/

/*Example code 5
@Controller
public class ShowHomeController
{
	@RequestMapping("/process")
	public Map<String,Object> process()
	{
		//create shared memeory
		Map<String,Object> map=new HashMap();
		//add model attribute to shared memory
		map.put("attr1", "val1");
		map.put("sysDt",LocalDateTime.now());
	return map;
	}
}
Taking map<String, Object> as the return type of handler method

*/


@Controller
public class ShowHomeController
{
	@RequestMapping("/process")
	public ModelAndView process()
	{
		ModelAndView mav = new ModelAndView (); //manually created shared memory
		
		//add model attribute to shared memory
		mav.addObject("attr1", "val1");
		mav.addObject("sysDt",LocalDateTime.now());
		
		//place lvn and mvn object
		mav.setViewName("Show_data");
	return mav;
	}
}



