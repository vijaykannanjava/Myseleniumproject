package webdriver;
import java.util.Scanner;

public class bank {

	static double balance = 0.0;

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\nWelcome to Simple Banking System");
	            System.out.println("1. Deposit");
	            System.out.println("2. Withdraw");
	            System.out.println("3. Check Balance");
	            System.out.println("4. Exit");
	            System.out.print("Enter your choice: ");

	            choice = sc.nextInt();

	            switch(choice) {
	                case 1:
	                    deposit(sc);
	                    break;

	                case 2:
	                    withdraw(sc);
	                    break;

	                case 3:
	                    checkBalance();
	                    break;

	                case 4:
	                    System.out.println("Thank you for using the Banking System!");
	                    break;

	                default:
	                    System.out.println("Invalid choice! Try again.");
	            }
	        } while(choice != 4);

	        sc.close();
	    }

	    public static void deposit(Scanner sc) {
	        // Your logic here
	    }

	    public static void withdraw(Scanner sc) {
	        // Your logic here
	    }

	    public static void checkBalance() {
	        // Your logic here
	    }
	}



