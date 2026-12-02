package src.farm;

// fait par Malak
public class Farmer {

    private final String name;
    private int balance; // solde
    private Location position;

    // constructeur de farmer
    public Farmer(String p_name, int p_balance) {
        this.name = p_name;
        this.balance = p_balance;
    }

    // Getter qui retourne le nom 
    public String getName() {
        return (this.name);
    }

    // Getter qui retourne balance 
    public int getBalance() {
        return (this.balance);
    }

    public void addBalance(int amount) {
        this.balance += amount;
    }

    public void subBalance(int amount) {
        this.balance -= amount;
    }

}