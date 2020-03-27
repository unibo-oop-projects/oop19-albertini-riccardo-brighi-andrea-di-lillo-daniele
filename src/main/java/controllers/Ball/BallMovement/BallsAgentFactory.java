package controllers.Ball.BallMovement;

import Model.Ball.Ball;

import java.util.Set;

public interface BallsAgentFactory {

    BallsAgent standardBallMovement(Set<Ball> balls, long timeInterval);

    BallsAgentThread standardThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallsAgentThread standardThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallsAgentThread effectiveTimeThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock);

    BallsAgentThread effectiveTimeThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock);
}
