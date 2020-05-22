package view.ball;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import utility.BallColor;

import java.util.Objects;

public class BallViewFactoryCircle implements BallViewFactory<BallViewFactoryCircle.BallViewCircle> {

    public static class BallViewCircle extends Circle implements BallView {

        BallViewCircle(final Point2D point2D, final double radius, final Color color) {
            super(point2D.getX(), point2D.getY(), radius, color);
        }

        @Override
        public final Point2D getPosition() {
            return new Point2DImpl(this.getCenterX(), this.getCenterY());
        }
    }
    @Override
    public BallViewCircle standardBalls(Point2D position, double radius, BallColor color) {
        if (Objects.isNull(position) || radius <= 0 || Objects.isNull(color)) {
            throw new IllegalArgumentException();
        }
        return new BallViewCircle(position, radius, color.getColor());
    }
}
