package Week_1;
import java.util.*;
public class ShoppingDiscount {

	    public static void main(String[] args) 
	    {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the purchase amount (₹): ");
	        float purchaseAmount = sc.nextFloat();
	        float discountPercent;
	        if (purchaseAmount < 1000) 
	        {
	            discountPercent = 0;
	        }
	        else if (purchaseAmount <= 4999) 
	        {
	            discountPercent = 5;
	        }
	        else if (purchaseAmount <= 9999) 
	        {
	            discountPercent = 10;
	        } else 
	        {
	            discountPercent = 15;
	        }
	        float discountAmount = (purchaseAmount * discountPercent) / 100;
	        float finalAmount = purchaseAmount - discountAmount;

	        System.out.println("\n--- Shopping Bill ---");
	        System.out.printf("Original Purchase Amount : ₹%.2f%n", purchaseAmount);
	        System.out.printf("Discount Percentage      : %.1f%n", discountPercent);
	        System.out.printf("Discount Amount          : ₹%.2f%n", discountAmount);
	        System.out.printf("Final Payable Amount     : ₹%.2f%n", finalAmount);
            sc.close();
	    }
	}

