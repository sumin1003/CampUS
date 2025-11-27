package com.example.minwoong.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minwoong.repository.MinwoongRepository;


@Service
public class MinwoongServiceImpl implements MinwoongService {
	@Autowired
	private MinwoongRepository repo;
	
}
