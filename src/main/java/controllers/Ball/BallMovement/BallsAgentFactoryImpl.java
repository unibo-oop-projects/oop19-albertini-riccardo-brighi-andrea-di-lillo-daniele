package controllers.Ball.BallMovement;

import Model.Ball.Ball;

import java.util.Set;

public class BallsAgentFactoryImpl implements BallsAgentFactory {
    @Override
    public BallsAgent standardBallMovement(Set<Ball> balls, long timeInterval) {
        return new BallsAgent() {
            @Override
            public void move() {
                while (balls.stream().noneMatch(Ball::isStationary)) {
                    balls.stream().filter(i -> !i.isStationary()).forEach(i -> i.moveByTime(timeInterval));
                }
            }

            @Override
            public void restart() throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }

            @Override
            public void pause() throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }

            @Override
            public boolean isPause() {
                return false;
            }

            @Override
            public boolean isOver() {
                return true;
            }
        };
    }

    @Override
    public BallsAgent standardThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return new BallsAgentNoPause(this.standardThreadBallPauseMovement(balls, timeInterval, lock));
    }

    @Override
    public BallsAgent standardThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return null;
    }

    @Override
    public BallsAgent effectiveTimeThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return new BallsAgentNoPause(this.effectiveTimeThreadBallPauseMovement(balls, timeInterval, lock));
    }

    @Override
    public BallsAgent effectiveTimeThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return null;
    }
}
