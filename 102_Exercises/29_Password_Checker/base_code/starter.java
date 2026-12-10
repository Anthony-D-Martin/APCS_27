import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int strength=0;
        int s1count=0;
        int s2count=0;
        int s3count=0;
        for(int j=0; j<passwords.length-1; j++){
        if(is8long(passwords, j)&&hasChars(passwords, j)){
            strength=3;
            s3count++;
        }
        else if(is8long(passwords, j)){
            strength=1;
            s1count++;
        }
        else if(hasChars(passwords, j)){
            strength=2;
            s2count++;
        }
        }
        System.out.println((passwords.length-(s1count+s2count+s3count))+" strength 0 passwords");
        System.out.println(s1count+" strength 1 passwords");
        System.out.println(s2count+" strength 2 passwords");
        System.out.println(s3count+" strength 3 passwords");    
    }
        public static boolean is8long(String[] arr, int i){
            if(arr[i].length()>=8){
                return true;
            }
            else{
                return false;
            }
        }
        public static boolean hasChars(String[] arr, int i){
            if(arr[i].contains("!")){
                return true;
            }
            else if(arr[i].contains("@")){
                return true;
            }
            else if(arr[i].contains("#")){
                return true;
            }
            else if(arr[i].contains("$")){
                return true;
            }
            else if(arr[i].contains("%")){
                return true;
            }
            else if(arr[i].contains("^")){
                return true;
            }
            else if(arr[i].contains("&")){
                return true;
            }
            else if(arr[i].contains("*")){
                return true;
            }
                return false;
        }
}
