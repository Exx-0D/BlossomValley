package src.farm;

/**
 * Représente une position (x, y) dans la ferme.
 *
 * @author Iterai
 * @author Malak
 * @author Théo
 */
public class Location { //iterai

    // ==================== Attributs ====================

    private int xPos;
    private int yPos;

    // ==================== Constructeur ====================

    /**
     * Instancie la classe avec une position x et une position y.
     *
     * @author Iterai
     * @param p_xPos la position x
     * @param p_yPos la position y
     */
    public Location(int p_xPos, int p_yPos) { //iterai
        this.xPos = p_xPos;
        this.yPos = p_yPos;
    }

    // ==================== Getters / Setters ====================

    //getter qui retourne xposition
    /**
     * Renvoie la position x.
     *
     * @author Iterai
     * @return la position x
     */
    public int getXPos() {
        return this.xPos;
    }

    // ------------------------------------------------------------

    //getter qui retourne yposition
    /**
     * Renvoie la position y.
     *
     * @author Iterai
     * @return la position y
     */
    public int getYPos() {
        return this.yPos;
    }

    // ------------------------------------------------------------

    /**
     * Modifie la variable xPos.
     *
     * @author Iterai
     * @param xPos la nouvelle position x
     */
    public void setXPos(int xPos) { // Iterai
        this.xPos = xPos;
    }

    // ------------------------------------------------------------

    /**
     * Modifie la variable yPos.
     *
     * @author Iterai
     * @param yPos la nouvelle position y
     */
    public void setYPos(int yPos) { // Iterai
        this.yPos = yPos;
    }

    // ==================== Méthodes ====================

    /**
     * Affichage des coordonnées de la position actuelle.
     *
     * @author Malak
     */
    public void showLocation() {
        System.out.println("Location: (" + this.xPos + ", " + this.yPos + ")");
    } //Malak

    // ------------------------------------------------------------

    /**
     * Donne la position sous forme de texte, par exemple "(2, 3)".
     *
     * @author Théo
     * @return le texte "(x, y)"
     */
    @Override
    public String toString() { // Théo
        return "(" + this.xPos + ", " + this.yPos + ")";
    }

}
