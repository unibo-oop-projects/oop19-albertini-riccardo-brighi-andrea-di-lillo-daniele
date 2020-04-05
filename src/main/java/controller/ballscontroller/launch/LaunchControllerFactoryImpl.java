package controller.ballscontroller.launch;

import controller.ballscontroller.PauseThread;
import controller.ballscontroller.ballsagent.BallsAgent;
import element.Vector2D;
import model.ball.Ball;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class LaunchControllerFactoryImpl implements LaunchControllerFactory {

    private static final class LaunchControllerThread extends PauseThread implements LaunchController {
        private Optional<Vector2D> direction = Optional.empty();
        private boolean fistGone;
        private double minAngle;
        private BallsAgent ballsAgent;
        private Set<Ball> balls;
        private long timeInterval;

        private LaunchControllerThread(final Set<Ball> balls, final BallsAgent ballsAgent, final long timeInterval, final double minAngle) {
            this.minAngle = minAngle;
            this.ballsAgent = ballsAgent;
            this.balls = balls;
            this.timeInterval = timeInterval;
        }


        @Override
        public boolean isValidVector(final Vector2D vector2D) {
            final double maxAngle = 180 - minAngle;
            return vector2D.getDegreesAngle() > minAngle && vector2D.getDegreesAngle() < maxAngle;
        }

        @Override
        public void setVector(final Vector2D direction) {
            if (direction.isNullVector() || !this.isValidVector(direction)) {
                throw new IllegalArgumentException();
            }
            this.direction = Optional.of(direction);
        }

        @Override
        public void run() {
            while (!this.isEndGame()) {
                for (final Ball ball : balls) {
                    synchronized (this) {
                        if (this.isPause()) {
                            try {
                                this.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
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

        /**
         * @return the actual vector of the launch if presents or else an optional empty
         */
        protected Optional<Vector2D> getDirection() {
            return direction;
        }

        @Override
        public void launch() {
            this.start();
        }

        /**
         * this method start the method and throw IllegalStateException if the direction is empty.
         */
        @Override
        public void start() {
            if (this.direction.isEmpty()) {
                throw new IllegalStateException();
            }
            this.fistGone = false;
            super.start();
        }

        /**
         * set the end of the launch.
         */
        protected void launchOver() {
            this.direction = Optional.empty();
            this.over();
        }
    }


    @Override
    public final LaunchController standardThreadBallLaunch(final Set<Ball> balls, final BallsAgent ballsAgent, final long timeInterval, final double minAngle) {
        final LaunchController launchController = standardThreadPauseBallLaunch(balls, ballsAgent, timeInterval, minAngle);
        return new LaunchControllerThreadNoPause(launchController);
    }

    @Override
    public final LaunchController standardThreadPauseBallLaunch(final Set<Ball> balls, final BallsAgent ballsAgent, final long timeInterval, final double minAngle) {
        if (!this.isAngleValid(minAngle) || Objects.isNull(balls) || Objects.isNull(ballsAgent)) {
            throw new IllegalArgumentException();
        }
        return new LaunchControllerThread(balls, ballsAgent, timeInterval, minAngle);

    }

    private boolean isAngleValid(final double angle) {
        final double rectAngle = 90;
        final double plateAngle = 180;
        return (0 <= angle && angle <= rectAngle) || (-plateAngle <= angle || angle <= -rectAngle);
    }
}
