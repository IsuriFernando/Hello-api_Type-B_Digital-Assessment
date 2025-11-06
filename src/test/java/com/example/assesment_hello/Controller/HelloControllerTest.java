package com.example.assesment_hello.Controller;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import com.example.assesment_hello.controller.HelloController;
import com.example.assesment_hello.exception.InvalidNameException;
import com.example.assesment_hello.service.HelloService;

@AutoConfigureMockMvc
@ContextConfiguration(classes = { HelloController.class })
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@WebMvcTest
public class HelloControllerTest {

	@MockBean
	HelloService helloService;
	@Autowired
	private MockMvc mockMvc;

	private static final String URL = "/hello-world";
	private static final String ERROR_MSG = "Invalid Input";

	@Test
	void whenValidName_thenReturnHelloMessage() throws Exception {
		when(helloService.Validate("Alice")).thenReturn("Hello Alice");

		mockMvc.perform(get(URL).param("name", "Alice")).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Hello Alice"));

		verify(helloService, times(1)).Validate("Alice");
	}

	@Test
	void whenNameStartsWithN_thenReturnBadRequest() throws Exception {
		when(helloService.Validate("Nancy")).thenThrow(new InvalidNameException(ERROR_MSG));

		mockMvc.perform(get(URL).param("name", "Nancy")).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value(ERROR_MSG));
	}

	@Test
	void whenNameMissing_thenReturnBadRequest() throws Exception {
		when(helloService.Validate(null)).thenThrow(new InvalidNameException(ERROR_MSG));

		mockMvc.perform(get(URL)).andExpect(status().isBadRequest()).andExpect(jsonPath("$.error").value(ERROR_MSG));
	}

	@Test
	void whenNameBlank_thenReturnBadRequest() throws Exception {
		when(helloService.Validate("   ")).thenThrow(new InvalidNameException(ERROR_MSG));

		mockMvc.perform(get(URL).param("name", "   ")).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value(ERROR_MSG));
	}

}
