package controller.ballscontroller.ballsagent;

import controller.ballscontroller.MoveThread;
import controller.ballscontroller.Pause;
import controller.ballscontroller.PauseThread;
import controller.ballscontroller.time.Time;
import controller.ballscontroller.time.TimeConverter;
import model.ball.Ball;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BallsAgentFactoryMultiThread extends BallsAgentFactoryAbstract {

    /**
     *
     * @param timeConverter the unit to converter
     * @param timeInterval  the interval between the ball
     * @param calculateTime the function to calculate the time
     * @return a BallsAgentMovement with multi-thread
     */
    @Override
    protected BallsAgentMovement ballsAgentMovement(final TimeConverter timeConverter, final long timeInterval, final Time calculateTime) {
        return new BallsAgentMovement() {

            private final Map<Ball, MoveThread> mapping = new HashMap<>();

            @Override
            public synchronized void restart() {
                if (!this.isOver()) {
                    for (final Pause pause : mapping.values()) {
                        pause.restart();
                    }
                }
            }

            @Override
            public synchronized void pause() {
                if (!this.isOver()) {
                    for (final Pause pause : mapping.values()) {
                        pause.pause();
                    }
                }
            }

            @Override
            public synchronized void endGame() {
                mapping.values().forEach(PauseThread::endGame);
            }

            @Override
            public synchronized boolean isPause() {
                return !mapping.isEmpty() && mapping.values().stream().allMatch(PauseThread::isPause);
            }

            @Override
            public synchronized boolean isOver() {
                return !mapping.isEmpty() && mapping.values().stream().allMatch(PauseThread::isOver);
            }

            @Override
            public synchronized boolean isEndGame() {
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
