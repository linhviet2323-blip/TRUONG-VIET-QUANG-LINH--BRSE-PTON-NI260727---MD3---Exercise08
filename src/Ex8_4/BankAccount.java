package Ex8_4;

public class BankAccount implements IBank{
    private String accountId;
    private double balance;
    private String userName;
    private String phoneNumber;

    public BankAccount() {
    }

    public BankAccount(String accountId, String userName, String phoneNumber) {
        this.accountId = accountId;
        this.balance = 0;
        this.userName = userName;
        this.phoneNumber = phoneNumber;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Da nhan tien: "+amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Da rut tien: "+amount);
        }else {
            System.out.println("So du khong du!!!");
        }
    }
    public void displayBalance(){
        System.out.println("So du tai khoan ("+accountId+"): "+balance);
    }

}
