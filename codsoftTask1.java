import java.util.Random;
import java.util.Scanner;


public class Main {
	public static void main(String[] args) {
       
       		Scanner sc = new Scanner(System.in);
       		Random  random = new Random();
       		
       		int randomInt = random.nextInt(100)+1;
       	//	System.out.println(randomInt);
       	System.out.println("");
       		int i =1;
       		while(i<=7){
       			
       			System.out.println("New Round Started! (You have "  +  i + " attempts)");
       		System.out.print("Ener you guess (1-100) :  ");
       		int user = sc.nextInt();
       		//System.out.println(user);
       		
       		if(randomInt == user){
       		     System.out.println("Coorect ! You guessed the number in " +  i  + "  attempts.");
       		     break;
       		}else if(user<randomInt){
                     System.out.println("Too  low! Try a higher number."); 		
        		}else if(user>randomInt){
        		     System.out.println("Too high! Try a lower number.");
        		}
       			
       		i++;	
       		}
	}
} 