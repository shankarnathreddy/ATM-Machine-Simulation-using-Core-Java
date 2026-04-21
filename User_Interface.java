package atm;

import java.util.Scanner;

public class User_Interface {
	public static void main(String[] args) {
		atm_implementing res = new atm_implementing();
		Scanner sc = new Scanner(System.in);
		int atmNumber = 123456;
		int pin = 123;
		System.out.println("========== Welcome to ATM Machine ==========");
		System.out.println("Enter the Atm Number");
		int useratm = sc.nextInt();
		System.out.println("Enter the Atm Pin");
		int userpin = sc.nextInt();
		
		if (atmNumber == useratm && pin == userpin) {
			while (true) {
				System.out.println(" 1. ViewBalance\n 2. WithdrawAmount\n 3. DepositAmount\n 4. ViewMiniStatement\n 5. Exit");
				System.out.println("Enter the Choice");
				int choice = sc.nextInt();
				if (choice == 1) {
					res.viewbalance();
				}
				else if (choice == 2) {
					System.out.println("Enter the Withdraw Amount");
					int amount = sc.nextInt();
					res.withdrawAmount(amount);
				}
				else if (choice == 3) {
					System.out.println("Enter the Deposited Amount");
					int deposit = sc.nextInt();
					res.depositAmount(deposit);
				}
				else if (choice == 4) {
					res.viewMiniStatement();
				}
				else if (choice == 5) {
					System.out.println("Collect Your Atm Card\n    Thank You");
					break;
				}
			}
		}
		else
		{
			System.out.println("Enter the Valid Atm Credentails");
		}
	}
}
