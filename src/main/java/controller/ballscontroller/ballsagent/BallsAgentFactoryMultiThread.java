package controller.ballscontroller.ballsagent;

import controller.ballscontroller.*;
import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import element.Point2D;
import model.ball.Ball;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class BallsAgentFactoryMultiThread extends BallsAgentFactoryAbstract {

    @Override
    protected final BallsAgent ballPauseAgent(final Point2D startPosition, TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
        return new BallsAgent() {

            private Point2D startPoint = startPosition;
            private Optional<Point2D> endPoint = Optional.empty();
            private final Map<Ball, PauseThread> mapping = new HashMap<>();

            @Override
            public void restart() {
                if (!this.isOver()) {
                    for (final Pause pause : mapping.values()) {
                        pause.restart();
                    }
                }
            }

            @Override
            public void pause() {
                if (!this.isOver()) {
                    for (final Pause pause : mapping.values()) {
                        pause.pause();
                    }
                }
            }

            @Override
            public void endGame() {
                mapping.values().forEach(PauseThread::endGame);
            }

            @Override
            public boolean isPause() {
                return !mapping.isEmpty() && mapping.values().stream().allMatch(PauseThread::isPause);
            }

            @Override
            public boolean isOver() {
                return !mapping.isEmpty() && mapping.values().stream().allMatch(PauseThread::isOver);
            }

            @Override
            public boolean isEndGame() {
                return !mapping.isEmpty() && mapping.values().stream().allMatch(PauseThread::isEndGame);
            }

            @Override
            public synchronized void move(final Ball ball) {
                if (!(this.isEndGame() || this.isPause())) {
                    if (!mapping.containsKey(ball)) {
                        mapping.put(ball, new MoveThread(calculateTime, timeConverter, timeInterval) {

                            @Override
                            protected void move(final double interval) {
                                ball.moveByTime(interval);
                            }

                            @Override
                            protected boolean conditionOver() {
                                return ball.isStationary();
                            }
                        });
                    }
                    mapping.get(ball).start();
                }
            }


            @Override
            public synchronized void setEndPoint(final Point2D endPoint) {
                if (this.endPoint.isEmpty()) {
                    this.endPoint = Optional.of(endPoint);
                }
            }

            @Override
            public Point2D getStartPoint() {
                return this.startPoint;
            }

            @Override
            public Optional<Point2D> getEndPoint() {
                return this.endPoint;
            }

            @Override
            public void groupBall(final Ball ball) {
                if (this.getEndPoint().isEmpty()) {
                    throw new IllegalStateException();
                }
                if (Objects.isNull(ball)) {
                    throw new IllegalArgumentException();
                }
                if (!ball.getPosition().equals(this.getEndPoint().get())) {
                    ball.setDirection(this.getEndPoint().orElseThrow(IllegalStateException::new).subtraction(ball.getPosition()));
                    ball.setDestination(this.getEndPoint().get());
                    final PauseThread pauseThread = mapping.get(ball);
                    if (pauseThread.isOver()) {
                        pauseThread.start();
                    }
                }
                if (this.areBallsStationary()) {
                    startPoint = this.getEndPoint().get();
                    this.endPoint = Optional.empty();
                }
            }

            @Override
            public boolean areBallsStationary() {
                synchronized (mapping) {
                    return mapping.isEmpty() || mapping.keySet().stream().allMatch(Ball::isStationary);
                }
            }

            @Override
            public boolean areBallsGrouped() {
                synchronized (mapping) {
                    return mapping.isEmpty() || mapping.keySet().stream().map(Ball::getPosition).distinct().count() == 1;
                }
            }
        };
    }
}
