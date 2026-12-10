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
        int[] levels = new int[4];
        for(int j = 0; j < passwords.length; j++){
            levels[ level(passwords[j]) ] += 1;
        }
        System.out.println("There are " + levels[1] + " passwords at level 1 with 8 or more characters");
        System.out.println("There are " + levels[2] + " passwords at level 2 with a special symbol");
        System.out.println("There are " + levels[3] + " passwords at level 3 with both strength 1 and 2");
        System.out.println("There are " + levels[0] + " passwords at level 0 with no strength");
		
	}

    public static int level(String str){
        int level = 0;
        if(str.length() >= 8){
            level += 1;
        }
        if(str.contains("!") || str.contains("@") || str.contains("#") || str.contains("$") || str.contains("%") || str.contains("^") || str.contains("&") || str.contains("*")){
            level += 2;
        }
        
        return level;
    }
    
}
