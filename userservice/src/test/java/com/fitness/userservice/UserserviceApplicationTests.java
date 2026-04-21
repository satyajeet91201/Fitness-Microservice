package com.fitness.userservice;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponseDto;
import com.fitness.userservice.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class UserserviceApplicationTests {

	@Test
	void contextLoads() {
	}



	@Autowired
	private UserService userService;

	@Test
	public void registerUser() {



		RegisterRequest registerRequest = RegisterRequest.builder()
				.email("postbox9120@gmailll.com")
				.firstName("Satyajeet")
				.lastName("Lokande")
				.password("iamsatyabestt")
				.build();

		UserResponseDto response = userService.register(registerRequest);

		// Assertions (VERY IMPORTANT)
		assertNotNull(response);
		assertEquals("postbox9120@gmail.com", response.getEmail());

		System.out.println(response);
	}

}
