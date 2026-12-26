public class BankAccount {
    private double amount = 0.0;

    public synchronized void deposit(double amount){
        this.amount += amount;
    }

    public synchronized void withdraw(double amount){
        this.amount -= amount;
    }

    public synchronized double getAmount(){
        return amount;
    }
}
