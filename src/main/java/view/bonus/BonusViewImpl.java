package view.bonus;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import model.bonusblock.BonusBlock;
import model.bonusblock.BonusEnum;

public class BonusViewImpl extends Circle implements BonusView {

    double radius;
    BonusBlock block;
    boolean hitted;

    public BonusViewImpl(final Point2D position, final double radius, final BonusBlock b) {
        super(position.getX(), position.getY(), radius);
        this.radius = radius;
        this.block = b;
        this.hitted = false;
        this.setFill(new ImagePattern(new Image(String.valueOf(ClassLoader.getSystemResource("images/" + this.block.getType().getImg() + ".png")))));
    }

    @Override
    public Point2D getPosition() {
        return new Point2DImpl(this.getCenterX(), this.getCenterY());
    }

    @Override
    public boolean ishitted() {
        return this.hitted;
    }

    @Override
    public void setPosition(final Point2D newPosition) {
        this.setCenterX(newPosition.getX());
        this.setCenterY(newPosition.getY());
        this.block.setPosition(newPosition);
    }

    public BonusEnum hit() {
        this.hitted = true;
        this.block.hitted();
        return this.block.getType();
    }
}
