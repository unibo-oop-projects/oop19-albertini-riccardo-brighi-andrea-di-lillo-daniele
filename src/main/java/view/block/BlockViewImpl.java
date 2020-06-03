package view.block;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import model.block.Block;
import model.block.BlockImpl;

public class BlockViewImpl extends Rectangle implements BlockView{

    private final Block block;
    private final Text text;
    private final double blockStroke = 3;
    private Color colorValue;

    public BlockViewImpl(double x, double y, int number) {
        this.setStrokeWidth(this.blockStroke);

        this.block = new BlockImpl(number, this.getStrokeWidth());
        this.text = new Text();

        this.setX(x+this.getStrokeWidth()/2);
        this.setY(y+this.getStrokeWidth()/2);

        this.setWidth(this.getBlock().getBlockSize());
        this.setHeight(this.getBlock().getBlockSize());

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

    private void updateTextCoordination(){
        if(this.getBlock().getValueBlock() < 100 && (this.getX()-this.blockStroke/2) == this.text.getX()-10
                || this.getBlock().getValueBlock() < 10 && (this.getX()-this.blockStroke/2) == this.text.getX()-15)
            this.text.setX(this.text.getX()+5);
    }

    public void updateBrightnessColor(boolean control) {
        if(control)
            this.colorValue = this.colorValue.desaturate().desaturate().brighter().brighter();
        else
            this.colorValue = this.colorValue.desaturate().brighter();

        this.setStroke(this.colorValue);
        this.text.setFill(this.colorValue);
    }

    private void setTextFormat() {
        this.text.setText(Integer.toString(this.block.getValueBlock()));
        this.text.setFill(this.colorValue);
        this.text.setStyle("-fx-font: 18 arial;");

        this.updateTextCoordination();
    }

    private void setBlockColor() {
        if (this.block.getValueBlock() <= 10 && this.colorValue != Color.RED)
            this.setColorValue(Color.RED);       //rosso
        else if (this.block.getValueBlock() > 9 && this.block.getValueBlock() <= 20 && this.colorValue != Color.YELLOW)
            this.setColorValue(Color.YELLOW);    //giallo
        else if (this.block.getValueBlock() > 19 && this.block.getValueBlock() <= 30 && this.colorValue != Color.PURPLE)
            this.setColorValue(Color.PURPLE);    //viola
        else if (this.block.getValueBlock() > 29 && this.block.getValueBlock() <= 40 && this.colorValue != Color.GREEN)
            this.setColorValue(Color.GREEN);     //verde
        else if (this.block.getValueBlock() > 39 && this.block.getValueBlock() <= 50 && this.colorValue != Color.ORANGE)
            this.setColorValue(Color.ORANGE);    //arancione
        else if (this.block.getValueBlock() > 49 && this.block.getValueBlock() <= 60 && this.colorValue != Color.LIGHTBLUE)
            this.setColorValue(Color.LIGHTBLUE); //azzurro
        else if (this.block.getValueBlock() > 59 && this.block.getValueBlock() <= 70 && this.colorValue != Color.BLUE)
            this.setColorValue(Color.BLUE);      //blu
        else if (this.block.getValueBlock() > 69 && this.colorValue != Color.FUCHSIA)
            this.setColorValue(Color.FUCHSIA);   //fuchsia
    }

    private void setColorValue(Color color){
        this.colorValue = color;
        this.setStroke(this.colorValue);
    }

    public Text getText() { return this.text; }

    public Block getBlock() { return this.block; }

    public boolean deletedBlock() { return this.block.getValueBlock() <= 0; }

    public void getHit(int value) {
        this.block.setValueBlock(this.block.getValueBlock()-value);
        this.setBlockColor();
        this.updateBrightnessColor(true);
        this.setTextFormat();
    }

}
