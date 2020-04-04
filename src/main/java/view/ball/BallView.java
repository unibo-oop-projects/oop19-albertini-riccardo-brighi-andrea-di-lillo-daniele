package view.ball;

import element.Point2D;

public interface BallView {

    /**
     * @return the radius of the ball
     */
    double getRadius();

    /**
     * @return the position of hte ball
     */

    Point2D getPosition();

}