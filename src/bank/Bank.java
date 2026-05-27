package bank;
import user.User;

public class Bank {
	public void welcome(User user) {
		System.out.println("Welcome "+user.getName()+" to the bank");
	}
}