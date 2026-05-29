package nsm_nsv_programs;

public class Account {
	public String accountHolderName;
	public long accountNo;
	public int balance;
	public String accountType;
	public void showAccountDetails()
	{
		System.out.println("AccountHolderName:"+accountHolderName);
		System.out.println("AccountNo:"+accountNo);
		System.out.println("Balance:"+balance);
		System.out.println("AccountType:"+accountType);
	}
	public static void main(String[] args)
	{
		Account a=new Account();
		a.accountHolderName="Vasavi";
		a.accountNo=47383738392l;
		a.balance=1000;
		a.accountType="CurrentAccount";
		a.showAccountDetails();
	}

}
