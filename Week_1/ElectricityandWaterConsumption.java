package Week_1;
import java.util.*;
public class ElectricityandWaterConsumption {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter monthly electricity consmption in units and water in litrs:");
		float units,litres;
		units=sc.nextFloat();
		litres=sc.nextFloat();
		if(units<100 && litres<=5000)
			System.out.println("low consumption");
		else if(units>100 && units<300 || litres>5000 && litres<10000)
			System.out.println("moderate consumption");
		else 
			System.out.println("High consumption");
		sc.close();
	}

}
