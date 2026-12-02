package src.farm;

public class Location {//iterai

    private int xPos;
    private int yPos;

    public Location (int p_xPos, int p_yPos){ //iterai
        this.xPos = p_xPos;
        this.yPos = p_yPos;
    }

    //getter qui retourne xposition
    public int getXPos(){
        return this.xPos;
    }

    //getter qui retourne yposition
    public int getYPos(){
        return this.yPos;
    }

    public void setxPos(int xPos){ // Iterai
        this.xPos = xPos;
    }

    public void setyPos(int yPos){// Iterai
        this.yPos = yPos;
    }

    public void showLocation() {
        System.out.println("Location: (" + this.xPos + ", " + this.yPos + ")");
    }


}