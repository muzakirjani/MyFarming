package com.farm.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.farm.common.constants.URLContants;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@CrossOrigin(origins = URLContants.ALL, allowedHeaders = URLContants.ALL)
@RequestMapping(URLContants.APP_BASE_URL)
public class TestController implements URLContants {

	@GetMapping(value = URLContants.CONN)
	public String testConnection(HttpServletRequest req) throws IOException {
		System.out.println("testConnection called.");
		System.out.println("User-Agent: " + req.getHeader("user-agent"));
		System.out.println("getRemoteAddr: " + req.getRemoteAddr());
		return CONN;
	}
}
