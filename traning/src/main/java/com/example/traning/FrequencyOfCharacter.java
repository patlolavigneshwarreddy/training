package com.example.traning;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfCharacter {

	//frequency of each char plus merge
	
	public static void main(String[] args) {
		String stringValue = "ababef"; //2a2b1e1f
        //find frequency of each char  
		Map<Character,Long> findFrequencyOfChar =     stringValue.chars().mapToObj(n->(char) n)
				                                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));      
                 System.out.println(findFrequencyOfChar);
                 
               // stringValue = "ababef"; //2a2b1e1f
                 String stringResult =     findFrequencyOfChar.entrySet().stream()
                		 .map(n-> n.getKey()+""+n.getValue()).collect(Collectors.joining());
                 System.out.println(stringResult);
	}
}