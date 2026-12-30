package Week_1;
import java.util.*;
public class Largest {

	public static void main(String[] args)
	{

	    Scanner sc = new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter value of a:");
		a=sc.nextInt();
		System.out.println("Enter value of b:");
		b=sc.nextInt();
		System.out.println("Enter value of c:");
		c=sc.nextInt();
		if(a==b && b==c)
			System.out.println("All three are equal");
		else if(a==b)
			System.out.println("The numbers a and b are equal");
		else if(b==c)
			System.out.println("The numbers b and c are equal");
		else if(a==c)
			System.out.println("The nummbers a and c are equal");
		else if(a>b && a>c)
			System.out.printf("Greatest number is %d",a);
		else if(b>a && b>c)
			System.out.printf("Greatest number is %d",b);
		else
			System.out.printf("Greatest number is %d",c);
		sc.close();	
	}
}
