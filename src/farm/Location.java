package src.farm;

public class Location { //iterai

    // ==================== Attributs ====================

    private int xPos;
    private int yPos;

    // ==================== Constructeur ====================

    public Location(int p_xPos, int p_yPos) { //iterai
        this.xPos = p_xPos;
        this.yPos = p_yPos;
    }

    // ==================== Getters / Setters ====================

    //getter qui retourne xposition
    public int getXPos() {
        return this.xPos;
    }

    // ------------------------------------------------------------

    //getter qui retourne yposition
    public int getYPos() {
        return this.yPos;
    }

    // ------------------------------------------------------------

    public void setXPos(int xPos) { // Iterai
        this.xPos = xPos;
    }

    // ------------------------------------------------------------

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
