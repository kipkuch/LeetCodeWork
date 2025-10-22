package com.scratch;

import java.io.IOException;

public class AddStrings {
	
	public String addStrings(String num1, String num2) {
		int maxNumLength = 0;
		if(num1.length() > num2.length()) {
			maxNumLength = num1.length() + 1;
		} else {
			maxNumLength = num2.length() + 1;
		}
		
		
		double sum = doAddition(num1, num2, maxNumLength);
				
		return "" + (long)sum;
		
    }

	private double doAddition(String num1, String num2, int maxNumLength) {
		
		long sum = 0;
		
		for(int i = 0; i < maxNumLength; i++) {
			int digitPlace = i+1;
			double placeValSum = addPlaceValue(num1, num2, digitPlace); 
			sum = (long)(sum + (placeValSum  * Math.pow(10, i)));
		}
		
		return sum;
	}

	private double addPlaceValue(String num1, String num2, int place) {
		int placeValue1 = getPlace(num1, place);
		int placeValue2 = getPlace(num2, place);
		
		return placeValue1 + placeValue2;
	}
	
	private int getPlace(String num, int position) {
		if(num.length() < position) {
			return 0;
		}
		
		return Integer.parseInt(num.substring(num.length() - position,
											(num.length() - position) + 1));
	}
	
	public static void main(String[] args) throws IOException {
		String num1 = "18582506933032752";
		String num2 = "366213329703";
		
		AddStrings as = new AddStrings();
		System.out.println(as.addStrings(num1, num2));
		
		Long num1l = Long.parseLong(num1);
		Long num2l = Long.parseLong(num2);
		System.out.println(num1l + num2l);
		
		
	}
}
