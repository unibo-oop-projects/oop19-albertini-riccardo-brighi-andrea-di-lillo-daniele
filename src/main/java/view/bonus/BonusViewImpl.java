package view.bonus;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import model.bonusBlock.BonusBlock;
import model.bonusBlock.BonusType;

public class BonusViewImpl extends Circle implements BonusView{

    double radius;
    BonusBlock block;

    public BonusViewImpl(Point2D position, double radius, String img, BonusBlock b) {
        super(position.getX(), position.getY(), radius);
        this.radius = radius;
        this.block = b;
        //this.setFill(new ImagePattern(new Image("@/images/" + img + ".png")));
        this.setFill(new ImagePattern(new Image(String.valueOf(ClassLoader.getSystemResource("images/coin.png")))));
    }

    @Override
    public Point2D getPosition() {
        return new Point2DImpl(this.getCenterX(), this.getCenterY());
    }

    @Override
    public void setPosition(Point2D newPosition) {
        this.setCenterX(newPosition.getX());
        this.setCenterY(newPosition.getY());
        this.block.setPosition(newPosition);
    }

    public BonusType hit(){
        this.block.hitted();
        return this.block.getType();
    }
}
