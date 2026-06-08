package encaps;

public class BankAccount {
	private int accbalance;
	private int accountno;
	public BankAccount(int accountno,int accbalance) {
	this.accountno=accountno;
		if(accbalance>=0) {
		this.accbalance=accbalance;
		}
		else {
			this.accbalance=0;
		}
	}

		public void withdraw(int amount) {

		    if(amount <= 0) {
		        System.out.println("Invalid amount");
		    }
		    else if(amount > accbalance) {
		        System.out.println("Insufficient balance");
		    }
		    else {
		        accbalance -= amount;
		        System.out.println("Withdrawn: " + amount);
		    }
		}
	
	public void deposit(int amount) {
		if(amount>=0) {
			accbalance+=amount;
			System.out.println("Depsoited amount"+amount);
		}
		else {
			System.out.println("Invalid amount");
		}
	}
	public int getaccbalance(){
		return accbalance;
	}

	

}
