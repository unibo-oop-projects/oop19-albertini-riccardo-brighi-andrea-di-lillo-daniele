package view.bonus;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import model.bonusblock.BonusBlock;

public final class BonusViewImpl extends Circle implements BonusView {

    private final BonusBlock logicBonus;
    private boolean hitted;

    BonusViewImpl(final BonusBlock b) {
        super(b.getPosition().getX(), b.getPosition().getY(), b.getRadius());
        this.logicBonus = b;
        this.hitted = false;
        this.setFill(new ImagePattern(new Image("@/../images/" + this.logicBonus.getImg() + ".png")));
    }

    @Override
    public Point2D getPosition() {
        return new Point2DImpl(this.getCenterX(), this.getCenterY());
    }

    @Override
    public void setPosition(final Point2D newPosition) {
        this.setCenterX(newPosition.getX());
        this.setCenterY(newPosition.getY());
        this.logicBonus.setPosition(newPosition);
    }

    @Override
    public boolean isHitted() {
        return this.hitted;
    }

    @Override
    public boolean hit() {
        this.hitted = true;
        this.logicBonus.hitted();
        return this.logicBonus.isInstatDelete();
    }
}
