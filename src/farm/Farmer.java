package src.farm;

// fait par Malak
/**
 * La classe Farmer représente le fermier : son nom, son solde et sa localisation dans la ferme, ainsi que les méthodes qui lui sont propres.
 *
 * @author Malak
 * @author Théo
 * @author Iterai
 * @author Ambre
 */
public class Farmer {

    // ==================== Attributs ====================

    private final String name;
    private int balance; // solde
    private Location position;

    // ==================== Constructeur ====================

    // constructeur de farmer
    /**
     * Permet d'instancier la classe Farmer en attribuant un nom, un solde et une position par défaut de (0, 0).
     *
     * @author Malak
     * @param p_name le nom du fermier
     * @param p_balance son solde
     */
    public Farmer(String p_name, int p_balance) {
        this.name = p_name;
        this.balance = p_balance;
        this.position = new Location(0, 0);
    }

    // ==================== Getters ====================

    // Getter qui retourne le nom
    /**
     * Renvoie le nom du fermier.
     *
     * @author Malak
     * @return le nom du fermier
     */
    public String getName() {
        return (this.name);
    }

    // ------------------------------------------------------------

    // Getter qui retourne balance
    /**
     * Renvoie le solde du fermier.
     *
     * @author Malak
     * @return le solde du fermier
     */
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

    /**
     * Permet l'ajout au solde du fermier.
     *
     * @author Malak
     * @param amount un entier à ajouter au solde
     */
    public void addBalance(int amount) {
        this.balance += amount;
    }

    // ------------------------------------------------------------

    /**
     * Permet de retirer du solde du fermier.
     *
     * @author Malak
     * @param amount un entier à retirer du solde
     */
    public void subBalance(int amount) {
        this.balance -= amount;
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le joueur a le solde suffisant pour acheter.
     *
     * @author Iterai
     * @param p_balance le prix à payer
     * @return true si le solde est suffisant, false sinon
     */
    public boolean verifBalance(int p_balance) { // Vérifie si le solde est suffisant
        if (this.balance < p_balance) { // si le solde n'est pas suffisant, retourne false - Iterai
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
