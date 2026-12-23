package com.car.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarControler {

	@GetMapping("getCar")
	public String getCarData() {
		System.out.println("getCarData");
		return "Fetching data from CAR API by using restTemplate deployed using docker and jenkins!!!";

	}

}
