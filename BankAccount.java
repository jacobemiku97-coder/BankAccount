package BankAccount;

public class BankAccount {
	private double balance;
	private int accountnumber;
	private String accountName;
	
	public BankAccount(double balance,int accountnumber,String accountName) {
		this.balance=balance;
		this.accountName=accountName;
		this.accountnumber=accountnumber;
	}
	public double getBalance() {
		return this.balance;
	}
	public int getAccountnumber() {
		return accountnumber;
	}
	public String getAccountName() {
		return accountName;
	}
	public void deposit(double amount) {
		this.balance=this.balance+amount;
	}
	public void withdraw(double amount) {
		if(amount>this.balance) {
			System.out.println("Not enough funds");
		}else {
		this.balance=this.balance-amount;
	}
	}
	

}
