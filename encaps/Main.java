package encaps;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount a1=new BankAccount(11122,5000);
		a1.deposit(5000);
		a1.withdraw(2000);
		System.out.println(a1.getaccbalance());
		

	}

}
