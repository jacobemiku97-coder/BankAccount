package BankAccount;
import java.util.Scanner;
public class BankAccountMain {
	
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		BankAccount u=new BankAccount(6700,67543893,"John");
		while(true) {
		System.out.println("Whats your purpose today?");
		String b=scanner.nextLine();
		if(b.equals("deposit")) {
			System.out.println("How much do you wanna deposit?");
			double c = scanner.nextDouble();
			scanner.nextLine();
			u.deposit(c);
			System.out.println(u.getBalance());
		}
		else if
			(b.equals("withdraw")) {
				System.out.println("How much do you wanna withdraw?");
				double  d= scanner.nextDouble();
				scanner.nextLine();
				u.withdraw(d);
				System.out.println(u.getBalance());
		}
		else if(b.equals("Check balance")) {
			System.out.println(u.getBalance());
		}
		else if(b.equals("quit")) {
			break;
		}
			
		}
	}
	
}

