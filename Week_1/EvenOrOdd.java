package Week_1;
import java.util.*;
public class EvenOrOdd {
	
	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner(System.in);
		int num;
		System.out.println("Enter number:");
		num=sc.nextInt();
		if(num>0 && num%2==0)
			System.out.println("Even Number and Positive");
		else if(num<0 && num%2==0)
			System.out.println("Even Number and Negative");
		else if(num<0 && num%2!=0)
			System.out.println("Odd Number and Negative");
		else if(num>0 && num%2!=0)
			System.out.println("Odd Number and Positive");
		else 
			System.out.println("Number is Zero");
		sc.close();
	}
}
