package view.ball;

import element.Point2D;
import element.Point2DImpl;
import javafx.scene.shape.Circle;

public class BallViewFactoryImpl implements BallViewFactory {

    private static class BallViewCircle extends Circle implements BallView {

        BallViewCircle(final Point2D point2D, final double radius, final javafx.scene.paint.Color color) {
            super(point2D.getX(), point2D.getY(), radius, color);
        }

        @Override
        public Point2D getPosition() {
            return new Point2DImpl(this.getCenterX(), this.getCenterY());
        }
    }

    @Override
    public final BallView standardBall(final Point2D position, final double radius) {
        return this.standardBallsWithColor(position, radius, Color.WHITE);
    }

    @Override
    public final BallView standardBallsWithColor(final Point2D position, final double radius, final Color color) {
        javafx.scene.paint.Color paint;
        switch (color) {
            case WHITE:
                paint = javafx.scene.paint.Color.WHITE;
                break;
            case RED:
                paint = javafx.scene.paint.Color.RED;
                break;
            case BLUE:
                paint = javafx.scene.paint.Color.BLUE;
                break;
            case YELLOW:
                paint = javafx.scene.paint.Color.YELLOW;
                break;
            default:
                throw new IllegalArgumentException();
        }
        return new BallViewCircle(position, radius, paint);
    }
}
