package controllers.Ball.BallMovement;

import Model.Ball.Ball;

import java.util.Set;
import java.util.function.UnaryOperator;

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
        return threadBallPauseMovement(balls, timeInterval, lock, i -> timeInterval);
    }

    @Override
    public BallsAgentThread effectiveTimeThreadBallMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return new BallsAgentThreadNoPause(this.effectiveTimeThreadBallPauseMovement(balls, timeInterval, lock));
    }

    @Override
    public BallsAgentThread effectiveTimeThreadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock) {
        return threadBallPauseMovement(balls, timeInterval, lock, UnaryOperator.identity());
    }

    private BallsAgentThread threadBallPauseMovement(Set<Ball> balls, long timeInterval, Object lock, UnaryOperator<Long> calculateTime) {
        return new BallsAgentThread() {
            @Override
            public void run() {
                long lastUpdate = System.currentTimeMillis();
                while (!(this.isPause() || areBallsStationary())) {
                    synchronized (lock) {
                        final long time = System.currentTimeMillis();
                        final long interval = (time - lastUpdate);
                        balls.stream()
                                .filter(i -> !i.isStationary())
                                .forEach(i -> i.moveByTime(calculateTime.apply(interval)));
                        lastUpdate = time;
                    }
                    try {
                        Thread.sleep(timeInterval);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }

            private boolean areBallsStationary() {
                synchronized (lock) {
                    return balls.stream().allMatch(Ball::isStationary);
                }
            }

        };
    }


}
