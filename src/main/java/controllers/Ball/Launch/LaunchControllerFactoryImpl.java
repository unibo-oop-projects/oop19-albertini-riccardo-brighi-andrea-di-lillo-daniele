package controllers.Ball.Launch;

import Model.Ball.Ball;
import Utility.RangeFactoryImpl;
import controllers.Ball.BallMovement.BallMovement;
import elements2D.Vector2D;

import java.util.Optional;
import java.util.Set;

public class LaunchControllerFactoryImpl implements LaunchControllerFactory {

    @Override
    public LaunchController standardBallLaunch(Set<Ball> balls, BallMovement ballMovement, int movementInterval) {
        return new LaunchController() {

            Optional<Vector2D> direction = Optional.empty();

            @Override
            public void setVector(Vector2D direction) throws IllegalArgumentException {
                if (direction.isNullVector() || direction.getYComponent() <= 0) {
                    throw new IllegalArgumentException();
                }
                this.direction = Optional.of(direction);
            }

            @Override
            public void launch() throws IllegalStateException {
                if (direction.isEmpty()) {
                    throw new IllegalStateException();
                }
                for (final Ball ball : balls) {
                    if (ball.isStationary()) {
                        ball.setDirection(direction.get());
                        for (int i : new RangeFactoryImpl().standardRange(movementInterval)) {
                            ballMovement.move();
                        }
                    }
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
    public LaunchController standardTheadBallLaunch(Set<Ball> balls, BallMovement ballMovement, long timeInterval, Object lock) {
        LaunchController launchController = standardThreadPauseBallLaunch(balls, ballMovement, timeInterval, lock);
        return new LaunchControllerNoPause(launchController);
    }

    @Override
    public LaunchController standardThreadPauseBallLaunch(Set<Ball> balls, BallMovement ballMovement, long timeInterval, Object lock) {
        return new LaunchControllerThread() {

            private boolean fistGone = false;

            @Override
            public void start() throws IllegalStateException {
                this.fistGone = false;
                super.start();
            }

            @Override
            public void run() {
                for (final Ball ball : balls) {
                    if (ball.isStationary()) {
                        if (this.isPause()) {
                            break;
                        }
                        synchronized (lock) {
                            ball.setDirection(this.getDirection().orElseThrow(IllegalStateException::new));
                        }
                        if (!this.fistGone) {
                            this.fistGone = true;
                            ballMovement.move();
                        }
                        try {
                            Thread.sleep(timeInterval);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (!this.isPause()) {
                    this.launchOver();
                }
            }
        };
    }
}
