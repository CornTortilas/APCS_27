/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String[] var0) {
	Wizard[] wizArr = new Wizard[100];
    Warrior[] warArr = new Warrior[100];

      for(int i = 0; i < 100; i++) {
         wizArr[i] = new Wizard();
         warArr[i] = new Warrior();
      }

      int firstWiz = 0;
      int firstWar = 0;

      while(!wizArr[99].isDead() && !warArr[99].isDead()) {
		wizArr[firstWiz].attack(warArr[firstWar]);
		if(warArr[firstWar].isDead()){
			if(firstWar != 99){
				firstWar++;
			}
		}

		warArr[firstWar].attack(wizArr[firstWiz]);
		if(wizArr[firstWiz].isDead()){
			if(firstWiz != 99){
				firstWiz++;
			}
		}
	  }

      if (wizArr[99].isDead()) {
         System.out.println("Warriors won with " + (100 - firstWar) + " left in their army.");
      }

      if (warArr[99].isDead()) {
         System.out.println("Wizards won with " + (100 - firstWiz) + " left in their army.");
      }

   }
}
