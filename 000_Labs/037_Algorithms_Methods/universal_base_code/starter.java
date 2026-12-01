/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void toString(int [] arr){
		for(int i = 0; i < arr.length; i++){
			System.out.println(arr[i]);
		}
		return;
	}

	public static int getArrayAverage(int [] arr){
		int average = 0;
		for(int i = 0; i < arr.length; i++){
			average += arr[i];
		}
		average /= arr.length;
		return average;
	}

	public static int getArrayMax(int [] arr){
		int max = Integer.MIN_VALUE;
		for(int i = 0; i < arr.length; i++){
			max = (arr[i]>max)? arr[i]:max;
		}
		return max;
	}

	public static int getArrayMin(int [] arr){
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++){
			min = (arr[i]<min)? arr[i]:min;
		}
		return min;
	}

	public static void main(String args[]) {
		int [] arr = new int [1000]; 
		for(int i = 0; i < arr.length; i++){
			arr[i] = (int)(Math.random()*100+1);
		}

		toString(arr);
      	System.out.println("The maximum of 1000 random numbers is: " + getArrayMax(arr));
      	System.out.println("The minumum of 1000 random numbers is: " + getArrayMin(arr));
      	System.out.println("The average of 1000 random numbers is: " + getArrayAverage(arr));

		
	}
}
