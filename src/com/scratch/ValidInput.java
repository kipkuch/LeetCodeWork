package com.scratch;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidInput {

	public static void main(String[] args) {
		String allowedChars = "()[]{}";
		String validInput = "([]{})";
		String validInput2 = "([{()()()()[][][][]}]){}";
		String invalidInput = "([){}";
		String invalidInput2 = "([)g{}";
		
		ValidInput validInputChecker = new ValidInput();
		System.out.println("Input: " + validInput + " is valid: " + validInputChecker.isValid(allowedChars, validInput));
		System.out.println("Input: " + validInput2 + " is valid: " + validInputChecker.isValid(allowedChars, validInput2));
		System.out.println("Input: " + invalidInput + " is valid: " + validInputChecker.isValid(allowedChars, invalidInput));
		System.out.println("Input: " + invalidInput2 + " is valid: " + validInputChecker.isValid(allowedChars, invalidInput2));
	}

	private boolean isValid(String allowedChars, String input) {
		
		//remove obvious invalid inputs
		for(int i = 0; i < input.length(); i++) {
			if(!allowedChars.contains("" + input.charAt(i))) {
                return false;
            }
		}
		
		//build hashmap of pairs
		Map<Character, Character> pairs = new HashMap<>();
		for (int j = 0; j < allowedChars.length(); j += 2) {
			pairs.put(allowedChars.charAt(j), allowedChars.charAt(j + 1));
		}
		
		//check if the input is valid
		char lastOpened = '\0';
		Stack<Character> openedItems = new Stack<>();
		for(int j = 0; j < input.length(); j++) {
			char currChar = input.charAt(j);
			if(pairs.containsKey(currChar)) { //parentheses opened
				lastOpened = currChar;
				openedItems.push(lastOpened);
			} else if(pairs.get(lastOpened) == currChar) { //parentheses closed
				openedItems.pop();
				if(!openedItems.isEmpty()) {
					lastOpened = openedItems.peek();
				}
			} else {
				return false;
			}
		}
		
		return true;
	}

}
