package controllers.BallsController.Launch;

import Model.Ball.Ball;
import controllers.BallsController.BallMovement.BallsAgent;
import elements2D.Vector2D;

import java.util.Optional;
import java.util.Set;

public class LaunchControllerFactoryImpl implements LaunchControllerFactory {

    @Override
    public LaunchController standardBallLaunch(Set<Ball> balls, double movementInterval) {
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
                        balls.stream().filter(i -> !i.isStationary()).forEach(i -> i.moveByDistance(movementInterval));
                    }
                }
            }
        };
    }

    @Override
    public LaunchControllerThread standardTheadBallLaunch(Set<Ball> balls, BallsAgent ballsAgent, long timeInterval) {
        LaunchControllerThread launchController = standardThreadPauseBallLaunch(balls, ballsAgent, timeInterval);
        return new LaunchControllerThreadNoPause(launchController);
    }

    @Override
    public LaunchControllerThread standardThreadPauseBallLaunch(Set<Ball> balls, BallsAgent ballsAgent, long timeInterval) {
        return new LaunchControllerThread() {

            private boolean fistGone = false;

            @Override
            public void start() throws IllegalStateException {
                this.fistGone = false;
                super.start();
            }

            @Override
            synchronized public void run() {
                while (true) {
                    for (final Ball ball : balls) {
                        if (this.isPause()) {
                            try {
                                this.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        if (ball.isStationary()) {
                            ball.setDirection(this.getDirection().orElseThrow(IllegalStateException::new));
                            if (!this.fistGone) {
                                this.fistGone = true;
                                ballsAgent.move();
                            }
                            try {
                                Thread.sleep(timeInterval);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    this.launchOver();
                }
            }
        };
    }
}
