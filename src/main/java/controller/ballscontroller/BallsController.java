package controller.ballscontroller;

import controller.ballscontroller.launch.ErroneousVectorException;
import model.ball.Ball;

import java.util.Set;

public interface BallsController {

    /**
     * @param x the x of the point selected
     * @param y the y of the point selected
     * @throws IllegalStateException    if the balls are in movement
     * @throws ErroneousVectorException if the launch is in wrong direction
     */

    void launchBalls(double x, double y) throws ErroneousVectorException;

    /**
     * add a ball to the other
     */

    void addBall();

    /**
     * pause the movement of the balls
     */

    void pause();

    /**
     * restart the movement of the balls
     */

    void restart();

    /**
     * @return true if the controller is paused
     */
    boolean isPaused();

    /**
     * @return the set of the balls
     */

    Set<Ball> getBalls();

    /**
     * @return true if all the balls have direction equala to the vector arithmetic null else false
     */

    boolean areBallsStationary();
}
