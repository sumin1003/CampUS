package com.example.minwoong.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.minwoong.service.MinwoongService;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class MinwoongController {
	@Autowired
	private MinwoongService service;
	
}
