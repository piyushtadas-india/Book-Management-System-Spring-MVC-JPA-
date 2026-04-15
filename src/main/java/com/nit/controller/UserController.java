package com.nit.controller;

import java.util.Arrays;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// new way
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class UserController {

	@GetMapping("/goodmorning")
	public ModelAndView welcome() {
		ModelAndView mav = new ModelAndView();
		mav.setViewName("goodmorning"); 
		// welcome.jsp file will load when welcome method is call.
		return mav;
	}

	@GetMapping("/welcome")
	public ModelAndView showPage() {
		ModelAndView mav = new ModelAndView();
		// view name set [ कोणती page open करायची ते सांगतो ]
		mav.setViewName("welcome");
		
		// data send to view
		// "message" नावाने data पाठवतो
		// HTML मध्ये ${message} ने access करतो
		mav.addObject("message", "Welcome Piyush 🚀");
		mav.addObject("names", "Piyush Tadas");
		mav.addObject("studen", Arrays.asList("java", "oracle", "sql", "spring boot"));
		return mav; 
		} 
	 }