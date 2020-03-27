package controllers.Ball.BallMovement;

import Model.Ball.Ball;

import java.util.Set;

public interface BallMovementFactory {

    BallMovement standardBallMovement(Set<Ball> balls, long timeInterval);

    BallMovement standardThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallMovement standardThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallMovement effectiveTimeThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallMovement effectiveTimeThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock);
}
