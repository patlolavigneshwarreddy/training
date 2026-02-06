package com.example.traning;

import java.util.Optional;

public class ReverseString {

	public static void main(String[] args) {
		String StringValue = "vicky";
		
		//normal way to reverse
		StringBuffer buffer = new StringBuffer(StringValue);
		
		String reverseString = buffer.reverse().toString();
	 
		// in java 8 
		
	String result =  StringValue.chars().mapToObj(n->(char)n).map(c->String.valueOf(c)).reduce((a,b)-> b+a ).get();
		 System.out.println(result);
		
	}
	
}
