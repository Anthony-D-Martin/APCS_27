/*
   * Author:
   * Date:
   * Collaborator(s):
*/

class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
      String b=sc.nextLine();
      if(!(isVowel(b.substring(0,1)))&&isVowel(b.substring(1,2))){
         System.out.println(b.substring(1)+"-"+b.substring(0,1)+"ay");
      }
      else if(!(isVowel(b.substring(0,1)))&&!(isVowel(b.substring(1,2)))){
         System.out.println(b.substring(2)+"-"+b.substring(0,2)+"ay");
      }
      else if(isVowel(b.substring(0,1)))

	}
   public static boolean isVowel(String a){
      if(a.indexOf("aeiou")>=0){
         return true;
      }
      return false;
   }
}
