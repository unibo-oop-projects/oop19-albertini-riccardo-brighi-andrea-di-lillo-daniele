package view.bonus;

import element.Point2D;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import model.bonusBlock.BonusBlock;

public class BonusViewImpl extends Circle implements BonusView{

    Point2D position;
    double radius;
    BonusBlock block;

    public BonusViewImpl(Point2D position, double radius, String img, BonusBlock b) {
        super(position.getX(), position.getY(), radius);
        this.position = position;
        this.radius = radius;
        this.block = b;
        //this.setFill(new ImagePattern(new Image("@/images/" + img + "png")));
        this.setFill(new ImagePattern(new Image("@/images/coin.png")));
    }

    @Override
    public Point2D getPosition() {
        return this.position;
    }

    @Override
    public void setPosition(Point2D newPosition) {
        this.setCenterX(newPosition.getX());
        this.setCenterY(newPosition.getY());
    }

    public void hit(){
        this.block.hitted();
    }
}
