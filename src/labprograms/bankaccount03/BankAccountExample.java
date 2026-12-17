package labprograms.bankaccount03;

class BankAccount {
    private double balance;

    //setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed");
        }
    }

    //Getter method
    public double getbalance() {
        return balance;
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();


        //setting vaild balance
        b1.setBalance(5000);
        System.out.println("Balance:" + b1.getbalance());

        //Trying to set negative balance
        b1.setBalance(-2000);

        // balance should remain unchanged
        System.out.println("Balance:" + b1.getbalance());

        //direct access is not allowed


    }
}
