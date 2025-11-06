package com.example.assesment_hello.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.assesment_hello.exception.InvalidNameException;
import com.example.assesment_hello.service.HelloService;

@RestController
@RequestMapping("/hello-world")
public class HelloController {

	@Autowired
	private HelloService helloService;

	@GetMapping
	public ResponseEntity<Map<String, String>> hello(@RequestParam(value = "name", required = false) String name) {

		try {
			String message = helloService.Validate(name);
			return ResponseEntity.ok(Map.of("message", message));
		} catch (InvalidNameException e) {
			return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
		}
	}

}
