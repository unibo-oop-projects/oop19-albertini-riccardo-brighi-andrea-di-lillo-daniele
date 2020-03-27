package controllers.Ball.BallMovement;

import Model.Ball.Ball;

import java.util.Set;

public interface BallsAgentFactory {

    BallsAgent standardBallMovement(Set<Ball> balls, long timeInterval);

    BallsAgent standardThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallsAgent standardThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallsAgent effectiveTimeThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallsAgent effectiveTimeThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock);
}
