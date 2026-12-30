package Week_1;
import java.util.*;
public class ElectricityBill {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of units consumed:");
		int units=sc.nextInt();
		if(units<=100)
			System.out.println("bill amount="+(units*2));
		else if(units<=200)
			System.out.println("bill amount="+(100*2+(units-100)*3));
		else if(units<=300)
			System.out.println("bill amount="+(100*2+100*3+(units-200)*5));
		else 
			System.out.println("bill amount="+(100*2+100*3+100*5+(units-300)*7));
		sc.close();
	}

}
