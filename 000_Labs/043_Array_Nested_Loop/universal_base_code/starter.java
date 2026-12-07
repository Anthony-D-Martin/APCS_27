/*
 *	Author:  Anthony Martin
 *  Date: 12/7/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("What symbol would you like to use?");
		String symbol=sc.nextLine();
		System.out.println("Whats the width of the box?");
		int w=sc.nextInt();
		sc.nextLine();
		System.out.println("Whats the height of the box?");
		int h=sc.nextInt();
		for(int i=0; i<h; i++){
			for(int j=0; j<w; j++){
				System.out.print(symbol);
			}
			System.out.println();
		}
	}
}
