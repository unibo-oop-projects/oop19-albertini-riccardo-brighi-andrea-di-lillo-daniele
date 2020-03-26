package controllers.Ball;

import Model.Ball.Ball;

import java.util.Set;

public class LaunchControllerFactoryImpl implements LaunchControllerFactory {
    @Override
    public LaunchController singleThreadBallLaunch(Set<Ball> balls, Thread thread, Object lock) {
        final long timeInterval = 0;
        return this.singleThreadBallLaunchWithInterval(balls, thread, timeInterval, lock);
    }

    @Override
    public LaunchController singleThreadBallLaunchWithInterval(Set<Ball> balls, Thread thread, long timeInterval, Object lock) {
        return new LaunchControllerAbstract() {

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
                            thread.start();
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
