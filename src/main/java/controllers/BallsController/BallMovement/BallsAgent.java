package controllers.BallsController.BallMovement;

import elements2D.Point2D;

import java.util.Optional;

public interface BallsAgent {

    /**
     * move all the ball
     */
    void move();

    /**
     * @param endPoint the point to set like end of the movement
     */
    void setEndPoint(Point2D endPoint);

    /**
     * @return the start point
     */

    Optional<Point2D> getStartPoint();

    /**
     * @return the end point
     */

    Optional<Point2D> getEndPoint();

    /**
     * group all the ball to the end point
     */
    void groupBalls();


}
