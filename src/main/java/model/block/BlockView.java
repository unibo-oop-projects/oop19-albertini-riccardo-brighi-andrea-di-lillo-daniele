package model.block;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class BlockView extends Rectangle {

    private int number;
    private BlockImpl bi;

    private String colorValue = "40BC01";

    public BlockView() {
    }

    public BlockView(int x, int y, int number) {
        bi = new BlockImpl(x, y);
        this.setX(x);
        this.setY(y);

        this.number = number;

        this.setWidth(this.getBi().getBlockSize());
        this.setHeight(this.getBi().getBlockSize());

        this.setColor();
    }

    public void setColor() {
        if (number < 20) colorValue = "FF0000";
        else if (number < 40) colorValue = "F2FF00";
        else if (number < 60) colorValue = "0062FF";

        this.setFill(new ImagePattern(new Image(String.valueOf(ClassLoader.getSystemResource("images/bottone_" + colorValue + ".png")))));
    }

    public String getColorValue() {
        return this.colorValue;
    }

    public BlockImpl getBi() {
        return this.bi;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void deleteBlock() {
        if (this.number <= 0)
            this.setVisible(false);
    }

    public void getHit(int value) {
        this.number-=value;
        this.setColor();
        this.deleteBlock();
    }

}
