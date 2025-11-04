package Scanner;

import java.util.Scanner;

public class IntFloatBooleanStringValues {

	public static void main(String[] args) {
		
		  Scanner sc = new Scanner(System.in);
	        
		  System.out.print("Enter an integer value: ");
		          int num = sc.nextInt();
		          
		          System.out.print("Enter a float value: ");
		          float f = sc.nextFloat();
		          
		          System.out.print("Enter a double value: ");
		          double d= sc.nextDouble();
		          
		          System.out.print("Enter a boolean value (true/false): ");
		          boolean b = sc.nextBoolean();
		          sc.nextLine(); 
		         System.out.print("Enter a string: ");
		          String str = sc.nextLine();
		         
		          System.out.println("Integer: " + num);
		          System.out.println("Float: " + f);
		          System.out.println("Double: " + d);
		          System.out.println("Boolean: " + b);
		          System.out.println("String: " + str);
		          
		          sc.close();

		

	}

}
