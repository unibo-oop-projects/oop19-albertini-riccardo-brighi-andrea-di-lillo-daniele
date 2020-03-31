package controller.ballscontroller.launch;

import controller.ballscontroller.ballsagent.BallsAgent;
import model.ball.Ball;

import java.util.Set;

public class LaunchControllerFactoryImpl implements LaunchControllerFactory {

  @Override
  public LaunchController standardThreadBallLaunch(final Set<Ball> balls, final BallsAgent ballsAgent, final long timeInterval) {
    final LaunchController launchController = standardThreadPauseBallLaunch(balls, ballsAgent, timeInterval);
    return new LaunchControllerThreadNoPause(launchController);
  }

  @Override
  public LaunchController standardThreadPauseBallLaunch(final Set<Ball> balls, final BallsAgent ballsAgent, final long timeInterval) {
    return new LaunchControllerThread() {

      private boolean fistGone;

      @Override
      public void start() {
        this.fistGone = false;
        super.start();
      }

      @Override
      public void run() {
        while (true) {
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
}
