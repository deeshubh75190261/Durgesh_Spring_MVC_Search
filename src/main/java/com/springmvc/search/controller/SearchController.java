package com.springmvc.search.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class SearchController {

	@RequestMapping("/user/{userId}/{userName}")
	public String getUserDetails(@PathVariable("userId") int id, @PathVariable("userName") String uname) {
		System.out.println("User id is : " + id);
		System.out.println("User name is : " + uname);

		int parseInt = Integer.parseInt(uname);
		return "home";
	}

	@RequestMapping("/home")
	public String home() {

		String name = null;
		System.out.println(name.length());
		System.out.println("This is home url : ");
		return "home";
	}

	@RequestMapping("/search")
	public RedirectView search(@RequestParam("queryBox") String query) {

		System.out.println("Inside redirect controller : ");
		// Make a dynamic url
		String url = "https://www.google.com/search?q=" + query;
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl(url);
		return redirectView;
	}

//	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
//	@ExceptionHandler(value = NullPointerException.class)
//	public String excentionHandlerNull(Model model) {
//
//		model.addAttribute("exception", "Null Pointer Exception");
//		return "null_page";
//	}
//
//	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
//	@ExceptionHandler(value = NumberFormatException.class)
//	public String exceptionHandlerNumebr(Model model) {
//
//		model.addAttribute("exception", "Number Format Ecepetion");
//		return "null_page";
//	}
//
//	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
//	@ExceptionHandler(value = Exception.class)
//	public String exceptionHandlerException(Model model) {
//
//		model.addAttribute("exception", "Exception occur in page");
//		return "null_page";
//	}

}
