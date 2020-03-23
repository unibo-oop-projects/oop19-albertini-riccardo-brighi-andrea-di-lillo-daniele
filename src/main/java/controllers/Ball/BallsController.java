package controllers.Ball;

import Model.Ball.Ball;

import java.util.Set;

public interface BallsController {

    void launchBalls(double x, double y);

    void addBall();

    void pause();

    void restart();

    Set<Ball> getBalls();

    boolean areBallsStationary();
}
