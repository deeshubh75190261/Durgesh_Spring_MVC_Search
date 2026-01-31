package com.springmvc.search.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.springmvc.search.entity.Student;

@Controller
public class FormController {

	@RequestMapping("/complex")
	public String showForm() {
		System.out.println("This ic showForm url :  ");
		String sname = null;
		System.out.println(sname.charAt(0));

		return "complex_form";
	}

	@RequestMapping(path = "/handleForm", method = RequestMethod.POST)
	public String formHandler(@ModelAttribute("student") Student student, BindingResult result) {

		if (result.hasErrors()) {
			return "complex_form";
		}
		System.out.println("This is formHandel url: ");
		System.out.println(student);
		System.out.println("++++++++++++++++++++++++++++\n");
		System.out.println(student.getAddress());
		return "success";
	}

}
