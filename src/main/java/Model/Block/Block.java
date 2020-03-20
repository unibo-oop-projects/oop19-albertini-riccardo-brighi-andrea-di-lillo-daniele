package Model.Block;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;

public class Block extends Label {

    final int BlockSize = 50;
    float posx, posy;
    int number;

    public void inizializeBlock(float x, float y, int number) {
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
