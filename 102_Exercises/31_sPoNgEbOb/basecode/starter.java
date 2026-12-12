/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner Input = new Scanner(System.in);
		System.out.print("Input your sentence: ");
		String sponge = Input.nextLine();
		String SpOnGe = "";
		while(sponge.indexOf(" ")!=-1){
		String spongy = sponge.substring(0,sponge.indexOf(" "));
		sponge = sponge.substring(sponge.indexOf(" ")+1);
		for(int i = 0; i < spongy.length(); i++){
			if(i%2==0){
				SpOnGe = SpOnGe+spongy.substring(i,i+1).toLowerCase();
			}
			else{
				SpOnGe = SpOnGe+spongy.substring(i,i+1).toUpperCase();
			}
		}
		SpOnGe = SpOnGe + " ";
	}
	for(int i = 0; i < sponge.length(); i++){
			if(i%2==0){
				SpOnGe = SpOnGe+sponge.substring(i,i+1).toLowerCase();
			}
			else{
				SpOnGe = SpOnGe+sponge.substring(i,i+1).toUpperCase();
			}
		}
	System.out.println("Here is the SeNtEnCe: ");
	System.out.println(SpOnGe);
	}
}
