/*
 *	Author:  Anthony Martin
 *  Date: 12/7/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {			
		int [][] arr=new int[4][4];		
		for(int i=0; i<arr.length; i++){
			for(int j=0; j<arr[0].length; j++){
				arr[i][j]=(int)(Math.random()*10)+1;
			}	
		}
	System.out.println("------------------");
	avgRow(arr, 0);
	System.out.println("------------------");
	System.out.println(avgTotal(arr));
	System.out.println("------------------");
	printArray(arr);
	System.out.println("------------------");
	}
	public static void avgRow(int[][] arr, int a){
		double avg=0;	
		for(int j=0; j<arr[0].length; j++){
				System.out.print(arr[a][j]+" ");
				avg+=arr[a][j];
			}
		System.out.println();
		System.out.println(avg/(arr[0].length));
	}
	public static double avgTotal(int[][] arr){
		double avg=0;
		for(int i=0; i<arr.length; i++){
			for(int j=0; j<arr[0].length; j++){
				avg+=arr[i][j];
			}
		}
		return(avg/((arr.length)*(arr[0].length)));
	}
	public static void printArray(int[][] arr){
		for(int i=0; i<arr.length; i++){
			for(int j=0; j<arr[0].length; j++){
				System.out.print(arr[i][j]+" ");
			}	
			System.out.println();
		}
	}
}
