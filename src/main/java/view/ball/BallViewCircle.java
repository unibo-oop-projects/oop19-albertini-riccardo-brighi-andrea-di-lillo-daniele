package view.ball;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.shape.Circle;

public class BallViewCircle extends Circle implements BallView {

    BallViewCircle(final Point2D point2D, final double radius, final javafx.scene.paint.Color color) {
        super(point2D.getX(), point2D.getY(), radius, color);
    }

    @Override
    public final Point2D getPosition() {
        return new Point2DImpl(this.getCenterX(), this.getCenterY());
    }
}
