package com.example.assesment_hello.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Spy;

import com.example.assesment_hello.exception.InvalidNameException;

class HelloServiceTest {

	@Spy
	@InjectMocks
	private HelloService helloService;

	private static final String ERROR_MSG = "Invalid Input";

	@BeforeEach
	void setUp() {
		helloService = new HelloService();
	}

	@Test
	void whenNameStartsWithAtoM_thenReturnGreeting() {
		String result = helloService.Validate("Alice");
		assertEquals("Hello Alice", result);

		result = helloService.Validate("mary");
		assertEquals("Hello Mary", result);
	}

	@Test
	void whenNameStartsWithNtoZ_thenThrowInvalidNameException() {
		InvalidNameException exception = assertThrows(InvalidNameException.class, () -> helloService.Validate("Nancy"));
		assertEquals(ERROR_MSG, exception.getMessage());
	}

	@Test
	void whenNameIsBlank_thenThrowInvalidNameException() {
		InvalidNameException exception = assertThrows(InvalidNameException.class, () -> helloService.Validate("   "));
		assertEquals(ERROR_MSG, exception.getMessage());
	}

	@Test
	void whenNameIsNull_thenThrowInvalidNameException() {
		InvalidNameException exception = assertThrows(InvalidNameException.class, () -> helloService.Validate(null));
		assertEquals(ERROR_MSG, exception.getMessage());
	}

	@Test
	void whenNameSingleLetterA_thenReturnGreeting() {
		String result = helloService.Validate("A");
		assertEquals("Hello A", result);
	}

	@Test
	void whenNameSingleLetterN_thenThrowInvalidNameException() {
		InvalidNameException exception = assertThrows(InvalidNameException.class, () -> helloService.Validate("N"));
		assertEquals(ERROR_MSG, exception.getMessage());
	}
}
