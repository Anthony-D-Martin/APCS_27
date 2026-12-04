/*
 *	Author:
 *  Date:
 * 
 * Check doesnt work
*/

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();		// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Uses the fillArray method that has been built below. This fills the array 'arr' with each word individually in the text file.
		System.out.println();


		/*
			The only time you should use Scanner with (System.in) is within the 'main' method.
			At no point should any other method use Scanner(System.in)
		*/
		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();
			if(choice.equalsIgnoreCase("file")){
				System.out.println("The file is "+textFile);
			}
			if(choice.equalsIgnoreCase("print")){
				printsArray(arr);
			}
			if(choice.equalsIgnoreCase("printback")){
				printsArrayBack(arr);
			}
			if(choice.equalsIgnoreCase("printNum")){
				System.out.println("How many words do you want to print?");
				printsNumber(arr, sc.nextInt());
				sc.nextLine();
			}			
			if(choice.equalsIgnoreCase("change")){
				System.out.println("Which file do you want to choose?");
				textFile=sc.nextLine();
				arr=fillArray(textFile);
			}	
			if(choice.equalsIgnoreCase("check")){
				System.out.println("What word do you want to check for?");
				System.out.println("It is printed "+checksArray(arr, sc.nextLine())+" times");
			}	
			if(choice.equalsIgnoreCase("common")){
				System.out.println("The most common word is "+mostCommon(arr));
			}	
			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		for(int i=0; i<arr.length; i++){
			System.out.print(arr[i]+" ");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		for(int i=arr.length-1; i>0; i--){
			System.out.print(arr[i]+" ");
		}
		System.out.println(arr[0]);
	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
			This should immediately end the method.
	*/
	public static void printsNumber(String[] arr, int num){
		if(num>arr.length){
			System.out.println("Too large. Try again");
			return;
		}
		else{
			for(int i=0; i<num; i++)
				System.out.print(arr[i]+" ");
		}
		
	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String check){
		int count=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i].equalsIgnoreCase(check)){
				count++;
			}
		}
		return count;
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String a="";
		int aCount=0;
		int bCount=0;
		for(int i=0; i<arr.length-1; i++){
			for(int j=0; j<arr.length-1; j++){
				if(arr[i].equals(arr[j+1])){
					bCount++;
				}
			}
			if(bCount>aCount){
					aCount=bCount;
					a=arr[i];
				}
				bCount=0;
		}
		return a;
	}




	// ---------------------------------------------------------------------------------------
	/*
		The fillArray method returns an array filled of all of the words in a given text file (String).
		Each word is slotted into its own index in the array.
		The array length is the number of words in the text file.
		A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
	*/
	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}