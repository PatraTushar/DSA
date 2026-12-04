package java_Jspider.Encapsulation.concept;

public class BankAccount {

    static final String BANK_NAME = "ICICI";
    static final String LOCATION = "JNTU";
    static final double MIN_BALANCE = 1000;


    private String accountHolderName;
    private long accountNumber;

    private String accountType;

    private double currentBalance;

    private long mobileNumber;

    public BankAccount(String accountHolderName, long accountNumber, String accountType, double currentBalance, long mobileNumber) {

        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.currentBalance = currentBalance;
        this.mobileNumber = mobileNumber;
    }


    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }


    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }


    public double getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(double currentBalance) {
        this.currentBalance = currentBalance;
    }

    public long getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(long mobileNumber) {
        this.mobileNumber = mobileNumber;
    }


    void printDetails() {

        System.out.println(" Bank Name :" + BANK_NAME);
        System.out.println(" Location :" + LOCATION);
        System.out.println(" Account Holder :" + accountHolderName);
        System.out.println(" Account Number :" + accountNumber);
        System.out.println("Account Type :" + accountType);
        System.out.println("Balance" + currentBalance);
        System.out.println(" Mobile Number " + mobileNumber);
    }


}
