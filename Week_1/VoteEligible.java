package Week_1;
import java.util.Scanner;
public class VoteEligible {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int age;
		System.out.println("Enter age:");
		age=sc.nextInt();
		if(age>=18)
			System.out.println("You are eligible to vote and to apply for driving license");
		else
            System.out.println("You are not eligible to vote and to apply for driving license");
		if(age>=60)
			System.out.println("The person is a senior person");
		else
			System.out.println("The person is not a senior citizen");
		sc.close();	
	}
}
