package src.farm;

// fait par Malak
public class Farmer {

    // ==================== Attributs ====================

    private final String name;
    private int balance; // solde
    private Location position;

    // ==================== Constructeur ====================

    // constructeur de farmer
    public Farmer(String p_name, int p_balance) {
        this.name = p_name;
        this.balance = p_balance;
        this.position = new Location(0, 0);
    }

    // ==================== Getters ====================

    // Getter qui retourne le nom
    public String getName() {
        return (this.name);
    }

    // ------------------------------------------------------------

    // Getter qui retourne balance
    public int getBalance() {
        return (this.balance);
    }

    // ------------------------------------------------------------

    // Getter qui retourne position - Théo
    /**
     * Donne la position du fermier dans la ferme.
     *
     * @author Théo
     * @return la position du fermier
     */
    public Location getPosition() {
        return (this.position);
    }

    // ==================== Méthodes ====================

    public void addBalance(int amount) {
        this.balance += amount;
    }

    // ------------------------------------------------------------

    public void subBalance(int amount) {
        this.balance -= amount;
    }

    // ------------------------------------------------------------

    public boolean verifBalance(int p_balance) { // Si le solde n'est pas suffisant
        if (this.balance < p_balance) { // retourne false, n'a plus de sous t'es pauvres - ITERAI
            return false;
        }
        return true;
    }

    // ------------------------------------------------------------

    /**
     * Déplace le fermier en remplaçant son ancienne position par la nouvelle.
     *
     * @author Ambre
     * @param p_position la nouvelle position
     */
    public void move(Location p_position) { // déplacement fermier sur map (Ambre)
        this.position = p_position;
    }

}
