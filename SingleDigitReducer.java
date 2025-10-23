package com.codegnan.controlstatements;

import java.util.Scanner;

public class SingleDigitReducer {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int number = scanner.nextInt();
		
		/*1234
		 * number>=10
		 * digitSum=0;
		 * 1234>0
		 * lastDigit=number%10-->1234%10-->4==>123%10
		 * digitSum=digitSum+lastDigit--->0+4=4
		 * number/10--->1234/10--->123
		 */
		
		

		while (number >= 10) {// if number has more than one single digit
			int digitSum = 0;// variable to store the sum of digits fo this round
			while (number > 0) {// extract and sum all digits of the current number
				int lastDigit = number % 10;// get the lastdigit
				digitSum += lastDigit;// add it to the running total
				number = number / 10;// remove the last digit
			}
			// after summing all digits,set number's to the new sum.
			// and repeat if it still has morethan one digit.
			number = digitSum;
		}
		//when the number becomes a single digit print the result
		System.out.println(number);
		scanner.close();
	}

}
