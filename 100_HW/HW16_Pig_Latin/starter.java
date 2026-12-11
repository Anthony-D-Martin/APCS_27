/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.*;
class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
      String a=sc.nextLine();
      String d="";
		while(a.indexOf(" ")!=-1){
			String c=a.substring(0,a.indexOf(" "));
			a=a.substring(a.indexOf(" ")+1);
			d=d+pigify(c)+" ";
		}
		System.out.println(d+(pigify(a)));
	}
   public static boolean isVowel(String a){
      if(a.indexOf("aeiou")>=0){
         return true;
      }
      return false;
   }
   public static String pigify(String c){
      String e="";
      if(!(isVowel(c.substring(0,1)))&&isVowel(c.substring(1,2))){
         e=(c.substring(1)+"-"+c.substring(0,1)+"ay");
      }
      else if(!(isVowel(c.substring(0,1)))&&!(isVowel(c.substring(1,2)))){
         e=(c.substring(2)+"-"+c.substring(0,2)+"ay");
      }
      else if(isVowel(c.substring(0,1))){
         e=(c+"-way");
      }
      return e;
   }
}
