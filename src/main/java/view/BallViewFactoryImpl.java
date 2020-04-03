package view;

import element.Point2D;
import javafx.scene.shape.Circle;

public class BallViewFactoryImpl implements BallViewFactory {
    @Override
    public Circle standardBall(final Point2D position, final double radius) {
        return this.standardBallsWithColor(position, radius, Color.WHITE);
    }

    @Override
    public Circle standardBallsWithColor(final Point2D position, final double radius, final Color color) {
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
        return new Circle(position.getX(), position.getY(), radius, paint);
    }
}
