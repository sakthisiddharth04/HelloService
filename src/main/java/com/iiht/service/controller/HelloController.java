package com.iiht.service.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	private static final String PAGE = """
			<!DOCTYPE html>
			<html lang="en">
			<head>
			  <meta charset="UTF-8">
			  <title>%s</title>
			</head>
			<body style="font-family: Arial, sans-serif; text-align: center; margin-top: 20vh; background-color: #f4f7fa;">
			  <h1 style="color: #1f6f8b;">%s</h1>
			</body>
			</html>
			""";

	@GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
	public String home() {
		return PAGE.formatted("HelloService", "Welcome to The Demo Project Deployment!!");
	}

	@GetMapping(value = "/greet", produces = MediaType.TEXT_HTML_VALUE)
	public String greet() {
		return PAGE.formatted("Greeting", "Welcome to demo project");
	}

}
