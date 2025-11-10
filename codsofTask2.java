import java.util.*;
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the total subject : ");
		int totalS = sc.nextInt();
		int i =1;
		int totalM = 0;
		while(i<=totalS){
		System.out.print("Enter subject  "+ i + "  Mark(out of 100) : ");
		int subject = sc.nextInt();
		totalM+=subject;
		i++;
		}
		System.out.println("Total Marks :	" + totalM);
		int pre = totalM/totalS;
		System.out.println("Average Percentage : " + pre +"%");
		
		if(pre>=80){
		   System.out.println("Grade : A+" );
		}else if (pre>=70 ){
			System.out.println("Grade: B+");
			}else if (pre>=60){
	         System.out.println("Grade: C");		
			}else if (pre>=40){
			System.out.println("Grade: D");
			}else{
				System.out.println("Fail (try next year !)");
				}
		
	}
}