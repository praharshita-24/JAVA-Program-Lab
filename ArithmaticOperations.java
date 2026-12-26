package Basic;
import java.util.*;
public class ArithmaticOperations {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int a,b;
		System.out.println("Enter value 1:");
		a=sc.nextInt();
		System.out.println("Enter value 2:");
		b=sc.nextInt();
		System.out.println("Addition:"+(a+b));
		System.out.println("Subtraction:"+(a-b));
		System.out.println("Multiplication:"+(a*b));
		System.out.println("Division:"+(a/b));
		sc.close();
	}
}
