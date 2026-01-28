package com.bss.sbapi.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:8888")
@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {
	
	  @GetMapping("/gm")
	  public String haiGM() {
	    return "Hello, Good Morning...";
	  }

	  @GetMapping("/ga")
	  public String haiGA() {
	    return "Hello, Good Afternoon...";
	  }

	  @GetMapping("/ge")
	  public String haiGE() {
	    return "Hello, Good Evening...";
	  }
	  
	  @GetMapping("/gn")
	  public String haiGN() {
	    return "Hello, Good Night...";
	  }
}
