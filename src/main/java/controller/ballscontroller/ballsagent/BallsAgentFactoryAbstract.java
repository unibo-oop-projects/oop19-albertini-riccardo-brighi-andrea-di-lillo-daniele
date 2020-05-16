package controller.ballscontroller.ballsagent;

import controller.ballscontroller.MoveThread;
import controller.ballscontroller.Pause;
import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import element.Point2D;
import model.ball.Ball;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public abstract class BallsAgentFactoryAbstract implements BallsAgentFactory {

    protected interface BallsAgentMovement extends Pause {

        /**
         * method to move
         *
         * @param ball the ball to move
         */
        void move(Ball ball);

        /**
         * @param ball the ball selected
         * @return the Thread that move the ball
         */

        MoveThread getBallThread(Ball ball);

        /**
         * @return the set of balls
         */
        Set<Ball> getBalls();

    }

    @Override
    public final BallsAgent unPauseBallsAgent(final Point2D startPoint, final TimeConverter timeConverter, final long timeInterval, final Time time) {
        return new BallsAgentThreadNoPause(this.pauseBallsAgent(startPoint, timeConverter, timeInterval, time));
    }

    @Override
    public final BallsAgent pauseBallsAgent(final Point2D startPoint, final TimeConverter timeConverter, final long timeInterval, final Time time) {
        return new BallsAgent() {

            private Point2D startPosition = startPoint;
            private Optional<Point2D> endPoint = Optional.empty();
            private final BallsAgentMovement ballsAgentInternal = ballsAgentInternal(timeConverter, timeInterval, time);

            @Override

            public void move(Ball ball) {
                ballsAgentInternal.move(ball);
            }

            @Override
            public synchronized void setEndPoint(final Point2D endPoint) {
                if (this.endPoint.isEmpty()) {
                    this.endPoint = Optional.of(endPoint);
                }
            }

            @Override
            public Point2D getStartPoint() {
                return this.startPosition;
            }

            @Override
            public Optional<Point2D> getEndPoint() {
                return this.endPoint;
            }

            @Override
            public void groupBall(final Ball ball) {
                synchronized (this) {
                    if (this.getEndPoint().isEmpty()) {
                        throw new IllegalStateException();
                    }
                }
                if (Objects.isNull(ball)) {
                    throw new IllegalArgumentException();
                }
                if (!ball.getPosition().equals(this.getEndPoint().get())) {
                    ball.setDirection(this.getEndPoint().orElseThrow(IllegalStateException::new).subtraction(ball.getPosition()));
                    ball.setDestination(this.getEndPoint().get());
                    final MoveThread thread = this.ballsAgentInternal.getBallThread(ball);
                    if (thread.isOver()) {
                        ball.notAbleToCollide();
                        thread.start();
                    }
                }
                if (this.areBallsStationary()) {
                    synchronized (this) {
                        this.startPosition = this.getEndPoint().get();
                        this.endPoint = Optional.empty();
                    }
                }
            }

            @Override
            public boolean areBallsStationary() {
                synchronized (ballsAgentInternal) {
                    return this.ballsAgentInternal.getBalls().isEmpty() || this.ballsAgentInternal.getBalls().stream().allMatch(Ball::isStationary);
                }
            }

            @Override
            public boolean areBallsGrouped() {
                synchronized (ballsAgentInternal) {
                    return this.ballsAgentInternal.getBalls().isEmpty() || this.ballsAgentInternal.getBalls().stream().map(Ball::getPosition).distinct().count() == 1;
                }
            }

            @Override
            public void restart() {
                this.ballsAgentInternal.restart();
            }

            @Override
            public void pause() {
                this.ballsAgentInternal.pause();
            }

            @Override
            public void endGame() {
                this.ballsAgentInternal.endGame();
            }

            @Override
            public boolean isPause() {
                return this.ballsAgentInternal.isPause();
            }

            @Override
            public boolean isOver() {
                return this.ballsAgentInternal.isOver();
            }

            @Override
            public boolean isEndGame() {
                return this.ballsAgentInternal.isEndGame();
            }
        };
    }


    /**
     * @param timeConverter the unit to converter
     * @param timeInterval  the interval between the ball
     * @param calculateTime the function to calculate the time
     * @return a BallsAgentInternal
     */
    protected abstract BallsAgentMovement ballsAgentInternal(TimeConverter timeConverter, long timeInterval, Time calculateTime);
}

