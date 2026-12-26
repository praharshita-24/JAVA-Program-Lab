package Basic;
import java.util.*;
public class GretestAmongThree {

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
			if(a>b)
			{
				if(a>c)
					System.out.println("a is greatest among three");
				else
					System.out.println("c is greatest among three");
			}
			else
			{	
				if(b>c)
					System.out.println("b is greatest among three");
				else
					System.out.println("c is greatest among three");
			}
			sc.close();	
	}

}
