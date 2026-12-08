/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.*;


class starter {
	public static void main(String args[]) {
		Scanner Put_inay = new Scanner(System.in);
      String pig = Put_inay.nextLine();
      String piggy = pig;
      int i = 0;
      boolean go = true;
      while(go){
         if(piggy.indexOf(" ") == -1){
            go = false;
         }
         else{
         piggy = piggy.substring(piggy.indexOf(" ")+1);
         i++;
         }
      }
      i++;
      String[] pigs = new String[i];
      for(int j = 0; j < i; j++){
         if(pig.indexOf(" ") != -1){
            pigs[j] = toPigLatin(pig.substring(0,pig.indexOf(" ")));
            pig = pig.substring(pig.indexOf(" ")+1);
         }
         else{
            pigs[j] = toPigLatin(pig.substring(0));
         }
      }
      for(int j = 0; j < pigs.length; j++){
         System.out.print(pigs[j]);
         if(j != pigs.length-1){
         System.out.print(" ");
         }
      }
   }

   public static boolean isVowel(String tring_Say){
      if(tring_Say.equals("a") || tring_Say.equals("e") || tring_Say.equals("i") || tring_Say.equals("o") || tring_Say.equals("u")){
         return true;
      } 
      return false;
   }

   public static String toPigLatin(String pig){
      if(isVowel(pig.substring(0,1))){
         return pig+"-way"; 
      }
      else{
         if(isVowel(pig.substring(1,2))){
            return pig.substring(1)+"-"+pig.substring(0,1)+"ay";
         }
         else{
            return pig.substring(2)+"-"+pig.substring(0,2)+"ay";
         }
      }
   }
}
