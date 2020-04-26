package model.block;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class BlockView extends Rectangle {

    private BlockImpl bi;
    private Text text;

    private String colorValue = "40BC01";

    public BlockView() { }

    public BlockView(int x, int y, int number) {
        this.bi = new BlockImpl(number);
        this.text = new Text();

        this.setX(x);
        this.setY(y);

        this.setWidth(this.getBi().getBlockSize());
        this.setHeight(this.getBi().getBlockSize());

        this.setBlockColor();
        this.setTextCoordination(x, y, number);
        this.setTextFormat();
    }

    private void setTextCoordination(int x, int y, int number){
        if (number >= 10) {
            this.text.setX(x + 15);
        } else {
            this.text.setX(x + 20);
        }

        this.text.setY(y+30);
    }

    public void updateTextCoordination(){
        if(this.getBi().getValueBlock() < 10 && this.getX() == this.text.getX()-15)
            this.text.setX(this.text.getX()+5);
    }

    public void setTextFormat() {
        this.text.setText(Integer.toString(this.bi.getValueBlock()));
        this.text.setFill(Color.valueOf(this.colorValue));
        this.text.setStyle("-fx-font: 18 arial;");
    }

    public void setBlockColor() {
        if (this.bi.getValueBlock() < 20) colorValue = "FF0000";
        else if (this.bi.getValueBlock() < 40) colorValue = "F2FF00";
        else if (this.bi.getValueBlock() < 60) colorValue = "0062FF";

        this.setFill(new ImagePattern(new Image(String.valueOf(ClassLoader.getSystemResource("images/bottone_" + colorValue + ".png")))));
    }

    public Text getText() { return this.text; }

    public String getColorValue() {
        return this.colorValue;
    }

    public BlockImpl getBi() {
        return this.bi;
    }

    public boolean deletedBlock() {
        if (this.bi.getValueBlock() <= 0)
            return true;
        else return false;
    }

    public void getHit(int value) {
        this.bi.setValueBlock(this.bi.getValueBlock()-value);
        this.setBlockColor();
    }

}
