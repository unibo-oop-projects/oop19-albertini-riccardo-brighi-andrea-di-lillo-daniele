package view.bonus;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import model.bonusblock.BonusBlock;

import java.util.Objects;

public final class BonusViewImpl extends Circle implements BonusView {

    private final BonusBlock logicBonus;
    public static BonusViewImpl createBonusView(final BonusBlock bonus) {
        if (Objects.isNull(bonus)) {
            throw new IllegalStateException();
        }
        return new BonusViewImpl(bonus);
    }

    BonusViewImpl(final BonusBlock b) {
        super(b.getPosition().getX(), b.getPosition().getY(), b.getRadius());
        this.logicBonus = b;
        this.setFill(new ImagePattern(new Image(String.valueOf(ClassLoader.getSystemResource("images/" + this.logicBonus.getImg() + ".png")))));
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
    public BonusBlock getLogicBonus() {
        return this.logicBonus;
    }

}

