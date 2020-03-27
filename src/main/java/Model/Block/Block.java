package Model.Block;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;

public class Block extends Label {

    private final int BlockSize = 50;
    private int posx, posy;
    private int number;

    public int getPosx() {
        return posx;
    }

    /*public void setPosx(int posx) {
        this.posx = posx;
    }*/

    public void incPosx() { this.posx++; }

    public int getPosy() { return posy; }

    public void incPosY() { this.posy++;}

    /*public void setPosy(int posy) {
        this.posy = posy;
    }*/

    public int getNumber() { return number; }

    /*public void setNumber(int number) {
        this.number = number;
    }*/

    public void inizializeBlock(int x, int y, int number) {
        this.posx = x;
        this.posy = y;
        this.number = number;
    }

    private void deleteBlock() {
        if(this.number == 0)
            this.setVisible(false);
    }

    public void getHit() {
        this.number--;
        this.setText(Integer.toString(this.number));
        this.deleteBlock();
    }

    public void display()
    { }

}
