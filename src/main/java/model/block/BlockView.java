package model.block;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.util.Arrays;

public class BlockView extends Rectangle {

    private final Block bi;
    private final Text text;
    private final double blockStroke = 3;

    private final int[] colorValue = new int[3];

    public BlockView(double x, double y, int number) {
        this.setStrokeWidth(this.blockStroke);

        this.bi = new BlockImpl(number, this.getStrokeWidth());
        this.text = new Text();

        this.setX(x+this.getStrokeWidth()/2);
        this.setY(y+this.getStrokeWidth()/2);

        this.setWidth(this.getBi().getBlockSize());
        this.setHeight(this.getBi().getBlockSize());

        this.setBlockColor();
        this.setTextCoordination(x, y, number);
        this.setTextFormat();
    }

    private void setTextCoordination(double x, double y, int number){
        if (number >= 100) {
            this.text.setX(x + 10);
        } else if (number >= 10){
            this.text.setX(x + 15);
        } else {
            this.text.setX(x + 20);
        }

        this.text.setY(y + 30);
    }

    public void updateTextCoordination(){
        if(this.getBi().getValueBlock() < 100 && (this.getX()-this.blockStroke/2) == this.text.getX()-10
            || this.getBi().getValueBlock() < 10 && (this.getX()-this.blockStroke/2) == this.text.getX()-15)
            this.text.setX(this.text.getX()+5);
    }

    public void updateBrightenColor(double fraction) {
        this.colorValue[0] = (int) Math.round(Math.min(255, this.colorValue[0] + 255 * fraction));
        this.colorValue[1] = (int) Math.round(Math.min(255, this.colorValue[1] + 255 * fraction));
        this.colorValue[2] = (int) Math.round(Math.min(255, this.colorValue[2] + 255 * fraction));

        this.setStroke(Color.rgb(this.colorValue[0], this.colorValue[1], this.colorValue[2]));
        this.text.setFill(Color.rgb(this.colorValue[0], this.colorValue[1], this.colorValue[2]));
    }

    public void setTextFormat() {
        this.text.setText(Integer.toString(this.bi.getValueBlock()));
        this.text.setFill(Color.rgb(this.colorValue[0], this.colorValue[1], this.colorValue[2]));
        this.text.setStyle("-fx-font: 18 arial;");
    }

    public void setBlockColor() {
        if (this.bi.getValueBlock() <= 10 && !Arrays.equals(this.colorValue, new int[]{255, 0, 0}))
            this.setColorValue(255, 0, 0);      //rosso
        else if (this.bi.getValueBlock() > 9 && this.bi.getValueBlock() <= 20 && !Arrays.equals(this.colorValue, new int[]{242, 255, 0}))
            this.setColorValue(242, 255, 0);    //giallo
        else if (this.bi.getValueBlock() > 19 && this.bi.getValueBlock() <= 30 && !Arrays.equals(this.colorValue, new int[]{184, 49, 191}))
            this.setColorValue(184, 49, 191);   //viola
        else if (this.bi.getValueBlock() > 29 && this.bi.getValueBlock() <= 40 && !Arrays.equals(this.colorValue, new int[]{64, 188, 1}))
            this.setColorValue(64, 188, 1);     //verde
        else if (this.bi.getValueBlock() > 39 && this.bi.getValueBlock() <= 50 && !Arrays.equals(this.colorValue, new int[]{255, 132, 0}))
            this.setColorValue(255, 132, 0);    //arancione
        else if (this.bi.getValueBlock() > 49 && this.bi.getValueBlock() <= 60 && !Arrays.equals(this.colorValue, new int[]{0, 255, 255}))
            this.setColorValue(0, 255, 255);    //azzurro
        else if (this.bi.getValueBlock() > 59 && this.bi.getValueBlock() <= 70 && !Arrays.equals(this.colorValue, new int[]{41, 84, 255}))
            this.setColorValue(41, 84, 255);    //blu
        else if (this.bi.getValueBlock() > 69 && !Arrays.equals(this.colorValue, new int[]{255, 0, 255}))
            this.setColorValue(255, 0, 255);    //fucsia
    }

    private void setColorValue(int red, int green, int blue){
        this.colorValue[0] = red;
        this.colorValue[1] = green;
        this.colorValue[2] = blue;

        this.setStroke(Color.rgb(red, green, blue));
    }

    public Text getText() { return this.text; }

    public Block getBi() { return this.bi; }

    public boolean deletedBlock() { return this.bi.getValueBlock() <= 0; }

    public void getHit(int value) {
        this.bi.setValueBlock(this.bi.getValueBlock()-value);
        this.setBlockColor();
        this.updateBrightenColor(0.30f);
        this.setTextFormat();
        this.updateTextCoordination();
    }

}
