package BankAccount;

public class Program {

	public static void main(String[] args) {
Account bobsAccount = new Account();
bobsAccount.withdrawFunds(100.0);
System.out.println(bobsAccount);
	}

}
