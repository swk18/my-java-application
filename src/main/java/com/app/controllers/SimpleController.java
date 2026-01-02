package com.app.controllers;

import com.app.dto.Machine;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController // Marks this class as a REST controller
public class SimpleController {

	@GetMapping("/hello1") // Maps HTTP GET requests to the /hello URL
	@ResponseBody()
	public String sayHello1() {
		return "Hello, Spring Boot!"; // Returns the string directly as the response body
	}

	//TODO: прикрутить xml конвертер
	@GetMapping(value = "/helloXml", produces = MediaType.APPLICATION_XML_VALUE) // Maps HTTP GET requests to the /hello URL
	@ResponseBody()
	public Machine helloXml() {
		Machine machine = new Machine();
		machine.setRegNumber(123123);
		machine.setVin("asdasd");

		return machine;
	}

	@GetMapping(value = "/helloJson", produces = MediaType.APPLICATION_JSON_VALUE) // Maps HTTP GET requests to the /hello URL
	@ResponseBody()
	public Machine helloJson() {
		Machine machine = new Machine();
		machine.setRegNumber(123123);
		machine.setVin("asdasd");

		return machine;
	}
}