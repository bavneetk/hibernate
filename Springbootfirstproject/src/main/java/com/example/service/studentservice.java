package com.example.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class studentservice {
	
	
	public List<String> addname(String name){
		List<String> names =new ArrayList<String>(){{
			add("a");
			add("b");
			add("c");
			}};
		
		
		names.add(name);
		
		return names;
		
	}

}
