package com.demo.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class StudentController {
	@GetMapping("/")
	public String Home() {
		return "Home" ;
	}
	
	@GetMapping("/Login")
	public String Login() {
		return "Login" ;
	}
	
	@GetMapping("/Demo")
	public String Demo() {
		return "Demo" ;
	}
	
	@GetMapping("/Admin")
	public String Admin() {
		return "Admin" ;
	}
	

}
