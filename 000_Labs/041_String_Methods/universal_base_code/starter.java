/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner Input = new Scanner(System.in);
		System.out.println("What is your name?(first last)");
		String last = Input.nextLine();
		last = last.substring(last.indexOf(" ")+1);
		System.out.println("Your last name is " + last);

		
	}
}
