package controllers.Ball.BallMovement;

import Model.Ball.Ball;

import java.util.Set;

public class BallsAgentFactoryImpl implements BallsAgentFactory {
    @Override
    public BallsAgent standardBallMovement(Set<Ball> balls, long timeInterval) {
        return () -> {
            while (balls.stream().noneMatch(Ball::isStationary)) {
                balls.stream().filter(i -> !i.isStationary()).forEach(i -> i.moveByTime(timeInterval));
            }
        };
    }

    @Override
    public BallsAgentThread standardThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return new BallsAgentThreadNoPause(this.standardThreadBallPauseMovement(balls, timeInterval, lock));
    }

    @Override
    public BallsAgentThread standardThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return null;
    }

    @Override
    public BallsAgentThread effectiveTimeThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return new BallsAgentThreadNoPause(this.effectiveTimeThreadBallPauseMovement(balls, timeInterval, lock));
    }

    @Override
    public BallsAgentThread effectiveTimeThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return null;
    }
}
