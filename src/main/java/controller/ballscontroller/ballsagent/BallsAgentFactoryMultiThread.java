package controller.ballscontroller.ballsagent;

import controller.ballscontroller.*;
import controller.ballscontroller.Time.Time;
import controller.ballscontroller.Time.TimeConverter;
import model.ball.Ball;

import java.util.*;

public class BallsAgentFactoryMultiThread extends BallsAgentFactoryAbstract {

    @Override
    protected final BallsAgentMovement ballsAgentInternal(final TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
        return new BallsAgentMovement() {

            private final Map<Ball, MoveThread> mapping = new HashMap<>();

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
            public MoveThread getBallThread(final Ball ball) {
                return mapping.get(ball);
            }

            @Override
            public Set<Ball> getBalls() {
                return this.mapping.keySet();
            }
        };
    }
}
