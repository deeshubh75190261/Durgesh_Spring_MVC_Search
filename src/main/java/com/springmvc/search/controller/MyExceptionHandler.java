package com.springmvc.search.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class MyExceptionHandler {

	@ResponseStatus(value = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(value = NullPointerException.class)
	public String excentionHandlerNull(Model model) {
		System.out.println("From controllerADvice ");
		model.addAttribute("exception", "Null Pointer Exception");
		return "null_page";
	}

	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(value = NumberFormatException.class)
	public String exceptionHandlerNumebr(Model model) {
		System.out.println("From controllerADvice ");
		model.addAttribute("exception", "Number Format Ecepetion");
		return "null_page";
	}

	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(value = Exception.class)
	public String exceptionHandlerException(Model model) {
		System.out.println("From controllerADvice ");
		model.addAttribute("exception", "Exception occur in page");
		return "null_page";
	}
}
