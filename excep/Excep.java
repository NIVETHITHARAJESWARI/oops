package excep;

public class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException(String message) {
        super(message);
    }
	class BankAccount {

	    private int balance = 5000;

	    public void withdraw(int amount)
	            throws InsufficientBalanceException {

	        if(amount > balance) {
	            throw new InsufficientBalanceException(
	                "Insufficient Balance"
	            );
	        }

	        balance -= amount;
	        System.out.println("Withdrawn: " + amount);
	    }
	}
	public class Main {

	    public static void main(String[] args) {

	        BankAccount acc = new BankAccount();

	        try {
	            acc.withdraw(7000);
	        }
	        catch(InsufficientBalanceException e) {
	            System.out.println(e.getMessage());
	        }
	    }
	}

}
