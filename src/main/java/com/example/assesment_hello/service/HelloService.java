package com.example.assesment_hello.service;

import org.springframework.stereotype.Service;

import com.example.assesment_hello.exception.InvalidNameException;

import io.micrometer.common.util.StringUtils;

@Service
public class HelloService {

	public String Validate(String name) {

		if (StringUtils.isBlank(name)) {
			throw new InvalidNameException("Invalid Input");
		}
		String trimmedName = name.trim().toLowerCase();
		char firstLetter = trimmedName.charAt(0);
		char uppserCaseFirstLetter = Character.toUpperCase(firstLetter);
		if (uppserCaseFirstLetter >= 'A' && uppserCaseFirstLetter <= 'M') {
			String formattedName = trimmedName.substring(0, 1).toUpperCase()
					+ (trimmedName.length() > 1 ? trimmedName.substring(1) : "");
			return "Hello " + formattedName;
		} else {
			throw new InvalidNameException("Invalid Input");
		}
	}

}
