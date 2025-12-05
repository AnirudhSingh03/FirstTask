package com.firsttask.firsttask.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@GetMapping("/welcome")
	public String welcome(@RequestParam String name) {
	    return "Hii "+name;
	}
	
	@GetMapping("palindrome")
	public String isPalindrome(@RequestParam String str) {
		int n=str.length();
		int l=0,r=n-1;
		while(l<=r) {
			if(str.charAt(l)!=str.charAt(r))
				return "NO";
			l++;
			r--;
		}
		return "Yes";
	}
}
