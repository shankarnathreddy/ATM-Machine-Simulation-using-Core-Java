package atm;

import java.util.ArrayList;
import java.util.List;

public class atm_implementing implements Atm_Interface {

	ULC_atm atm = new ULC_atm();
	List<String> minist = new ArrayList<>();
	public void viewbalance() {
		System.out.println("Available Balance = " + atm.getBalance());
	}

	public void depositAmount(int depositAmount) {
		System.out.println("Deposited Amount - " + depositAmount);
		atm.setBalance(atm.getBalance() + depositAmount);
		minist.add(depositAmount + " Amount Deposited");
	}

	public void withdrawAmount(int withdrawAmount) 
	{
		if (withdrawAmount > 0) 
		{
			if (withdrawAmount <= atm.getBalance()) 
			{
				System.out.println("Collect Your Amount - " + withdrawAmount);
				atm.setBalance(atm.getBalance() - withdrawAmount);
				minist.add(withdrawAmount + " Amount Withdrawn");
			}
			else
			{
				System.out.println("Insufficient Balance");
			}
		}
		else
		{
			System.out.println("Enter the Valid Amount");
		}
	}

	public void viewMiniStatement() {
		System.out.println("===== Mini Statement =====");
		for (String res : minist) {
			System.out.println(res);
		}
		
		if (minist.isEmpty()) {
			System.out.println("No Transaction has Done yet !!!");
		}
	}

}
