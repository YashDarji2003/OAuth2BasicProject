package com.example.demo;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@GetMapping("/")
	public String home() {
		return "Application Running";
	}

	@GetMapping("/profile")
	public Map<String, Object> profile(@AuthenticationPrincipal OAuth2User user) {

		return user.getAttributes();
	}
}
