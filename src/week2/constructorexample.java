package week2;

class Bank{
    int amount;//1000

    void deposit(int amount){
        this.amount = amount;
    }

    void checkBalance(){
        System.out.println(amount);

    }
}

public class constructorexample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposit( 1000);
        obj.checkBalance();

    }
}
