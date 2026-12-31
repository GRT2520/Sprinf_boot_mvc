package com.qsp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.qsp.entites.Student;
import com.qsp.services.Student_Service;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class Student_Controller {
	
	private final Student_Service stu_service;
	
	@RequestMapping("/addaction")
	public ModelAndView addStudentController(Student stu) {
		String response = stu_service.addStudentService(stu);
		ModelAndView mod_view = new ModelAndView("common_response");
		mod_view.addObject("message",response);
		return mod_view;
	}
}
