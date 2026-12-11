/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Input a sentence");
		String a=sc.nextLine();
		String d="";
		while(a.indexOf(" ")!=-1){
			String c=a.substring(0,a.indexOf(" "));
			a=a.substring(a.indexOf(" ")+1);
			d=d+spongeify(c)+" ";
		}
		System.out.println(d+(spongeify(a)));
	}
	public static String spongeify(String a){
		String e="";
		for(int i=0; i<a.length(); i++){
			if(i%2==1){
				e+=(a.substring(i, i+1).toUpperCase());
			}
			else{
				e+=(a.substring(i, i+1).toLowerCase());
			}
		}
		return e;
	}
}