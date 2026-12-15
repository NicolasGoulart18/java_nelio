package EX5Encapsulamento.entities;
public class Account{
    private int number;
    private String name;
    private double balance;
    
    
    public Account(int number, String name) {
        this.number = number;
        this.name = name;
    }


    public Account(int number, String name, double balance) {
        this.number = number;
        this.name = name;
        this.balance = balance;
    }


    public int getAccountNumber() {
        return number;
    }
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }


}