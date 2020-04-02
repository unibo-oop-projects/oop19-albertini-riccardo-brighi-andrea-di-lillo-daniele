package controller.ballscontroller.launch;

import controller.ballscontroller.ballsagent.BallsAgent;
import element.Vector2D;
import model.ball.Ball;

import java.util.Objects;
import java.util.Set;

public class LaunchControllerFactoryImpl implements LaunchControllerFactory {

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
        return new LaunchControllerThread() {

            private boolean fistGone;

            @Override
            public void start() {
                this.fistGone = false;
                super.start();
            }

            @Override
            public boolean isValidVector(final Vector2D vector2D) {
                final double maxAngle = 180 - minAngle;
                return vector2D.getDegreesAngle() > minAngle && vector2D.getDegreesAngle() < maxAngle;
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
        };
    }

    private boolean isAngleValid(final double angle) {
        final double rectAngle = 90;
        final double plateAngle = 180;
        return (0 <= angle && angle <= rectAngle) || (-plateAngle <= angle || angle <= -rectAngle);
    }
}
