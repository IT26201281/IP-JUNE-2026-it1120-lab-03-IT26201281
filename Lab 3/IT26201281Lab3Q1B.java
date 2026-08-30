import java.util.Scanner;

public class IT26201281Lab3Q1B {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the price of 1kgof rice: ");
		double price = sc.nextDouble();
		
		System.out.print("Enter the number of kilograms you want to buy: ");
		double kg = sc.nextDouble();  
		
		double total = price * kg;
		double discount = total * 0.10;
		double finalAmount = total - discount;
		
		System.out.println("\nThe total amount with 10% discount is: " + finalAmount);
		
		sc.close();
	}
}	