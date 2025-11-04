package Scanner;

import java.util.Scanner;

public class AritmeticOperator {

	public static void main(String[] args) {
		  Scanner sc= new Scanner(System.in);

		  int num1, num2;

		          System.out.print("Enter the first integer: ");
		          num1 = sc.nextInt();
		          
		          System.out.print("Enter the second integer: ");
		          num2 = sc.nextInt();

		          int sum = num1 + num2;            
		          int difference = num1 - num2;     
		          int product = num1 * num2;        
		          int quotient = num1 / num2;       
		          int remainder = num1 % num2;

		          System.out.println("\nArithmetic Operations:");
		          System.out.println("Sum: " + sum);
		          System.out.println("Difference: " + difference);
		          System.out.println("Product: " + product);
		          System.out.println("Quotient: " + quotient);
		          System.out.println("Remainder: " + remainder);
		          
		          sc.close();


	}

}
