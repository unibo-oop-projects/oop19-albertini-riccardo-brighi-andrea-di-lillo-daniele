package view.ball;

import element.Point2D;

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
    BallView standardBall(Point2D position, double radius);

    /**
     * @param position the position of the ball
     * @param radius   the radius of the ball
     * @param color    the color of the ball
     * @return a circle that represents a Ball
     */

    BallView standardBallsWithColor(Point2D position, double radius, Color color);

}

