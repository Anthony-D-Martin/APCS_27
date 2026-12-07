/*
 *	Author:  Anthony Martin
 *  Date: 12/7/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		double avg=0;
		int [][] arr=new int[3][3];
		arr[0][0]=1;
		arr[0][1]=2;
		arr[0][2]=3;
		arr[1][0]=4;
		arr[1][1]=5;
		arr[1][2]=6;
		arr[2][0]=7;
		arr[2][1]=8;
		arr[2][2]=9;
		for(int i=0; i<arr.length; i++){
			for(int j=0; j<arr[0].length; j++){
				avg+=arr[i][j];
			}
		}
		System.out.println(avg/((arr.length)*(arr[0].length)));
		
		
	}
}
