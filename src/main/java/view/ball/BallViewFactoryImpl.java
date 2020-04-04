package view.ball;

import element.Point2D;

public class BallViewFactoryImpl implements BallViewFactory {

    @Override
    public final BallViewCircle standardBall(final Point2D position, final double radius) {
        return this.standardBallsWithColor(position, radius, Color.WHITE);
    }

    @Override
    public final BallViewCircle standardBallsWithColor(final Point2D position, final double radius, final Color color) {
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
