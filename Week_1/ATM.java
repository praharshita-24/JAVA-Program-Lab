package Week_1;
import java.util.*;
public class ATM {

	    public static void main(String[] args) 
	    {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter your current account balance (₹): ");
	        double balance = sc.nextDouble();
	        System.out.print("Enter the amount to withdraw (₹): ");
	        double withdrawalAmount = sc.nextDouble();
	        if (withdrawalAmount <= 0) 
	        {
	            System.out.println("Error: Withdrawal amount must be greater than zero.");
	        } 
	        else if (withdrawalAmount % 100 != 0) 
	        {
	            System.out.println("Error: Withdrawal amount must be a multiple of ₹100.");
	        } 
	        else if (withdrawalAmount > balance) 
	        {
	            System.out.println("Error: Insufficient account balance.");
	        } else 
	        {
	            balance -= withdrawalAmount;
	            System.out.println("\nTransaction Successful! Please collect your cash.");
	            System.out.printf("Remaining Balance: ₹%.2f%n", balance);
	        }

	        sc.close();
	    }
	}