package com.hcl.payment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HomeController {

	/*
	 * URL : http://localhost:8081/home/user
	 * 
	 *  */
	@GetMapping("/user")
	public String getUser() {
		System.out.println("Getting users");
		return "Users";
	}
}
