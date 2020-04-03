package view;

import element.Point2D;
import javafx.scene.shape.Circle;

public interface BallViewFactory {

    enum Color {
        WHITE,
        RED,
        YELLOW,
        BLUE
    }

    /**
     * @param position the position of the ball
     * @param radius   the radius of the ball
     * @return a set of circle that represents a Ball
     */
    Circle standardBall(Point2D position, double radius);

    /**
     * @param position the position of the ball
     * @param radius   the radius of the ball
     * @param color    the color of the ball
     * @return a circle that represents a Ball
     */

    Circle standardBallsWithColor(Point2D position, double radius, Color color);

}

