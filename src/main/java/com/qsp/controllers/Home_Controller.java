package com.qsp.controllers;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Home_Controller {

	@RequestMapping("/")
	public String getHomePage() {
		return "home";
	}
	
	@RequestMapping("/form/add")
	public String addStudentPage() {
		return "addStudentForm";
	}
	
	@RequestMapping("/form/update")
	public String updateStudentForm() {
		return "updateStudentForm";
	}
	
	@RequestMapping("/form/read")
	public String readStudentForm() {
		return "readStudentForm";
	}
	@RequestMapping("/form/delete")
	public String deleteStudentForm() {
		return "deleteStudentForm";
	}
}
