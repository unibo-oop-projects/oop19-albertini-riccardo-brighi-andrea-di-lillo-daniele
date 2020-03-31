package controller.ballscontroller;

import controller.ballscontroller.ballsagent.BallsAgentFactory;
import controller.ballscontroller.ballsagent.BallsAgentFactoryImpl;
import controller.ballscontroller.ballsagent.BallsAgentPause;
import controller.ballscontroller.launch.LaunchControllerFactory;
import controller.ballscontroller.launch.LaunchControllerFactoryImpl;
import controller.ballscontroller.launch.LaunchControllerPause;
import element.Point2D;
import model.ball.Ball;
import model.ball.BallBuilder;
import utility.Observer;
import utility.Source;
import utility.SourceImpl;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class BallsControllerBuilderImpl implements BallsControllerBuilder {

    private Type type;
    private Pause pause;
    private Time time;
    private int initialBalls = 1;
    private long timeInterval = 1;
    private int stepBetweenBalls = 2;
    private BallBuilder ballsBuilder;
    private Point2D startPoint;
    private final Source<Set<? extends Ball>> ballsStop = new SourceImpl<>();
    private final LaunchControllerFactory launchControllerFactory = new LaunchControllerFactoryImpl();
    private final BallsAgentFactory ballsAgentFactory = new BallsAgentFactoryImpl();

    @Override
    public BallsControllerBuilder addType(final Type type) {
        this.type = type;
        return this;
    }

    @Override
    public BallsControllerBuilder addPause(final Pause pause) {
        if (Objects.isNull(this.type) || this.type.equals(Type.SEQUENTIAL)) {
            throw new IllegalStateException();
        }
        this.pause = pause;
        return this;
    }

    @Override
    public BallsControllerBuilder addTime(final Time time) {
        if (Objects.isNull(this.type) || this.type.equals(Type.SEQUENTIAL)) {
            throw new IllegalStateException();
        }
        this.time = time;
        return this;
    }

    @Override
    public BallsControllerBuilder addInitialBalls(final int initialBalls) {
        if (initialBalls <= 0) {
            throw new IllegalArgumentException();
        }
        this.initialBalls = initialBalls;
        return this;
    }

    @Override
    public BallsControllerBuilder addBallsBuilder(final BallBuilder ballsBuilder) {
        if (Objects.isNull(ballsBuilder)) {
            throw new IllegalStateException();
        }
        this.ballsBuilder = ballsBuilder;
        return this;
    }

    @Override
    public BallsControllerBuilder addStartPosition(final Point2D startPoint) {
        if (Objects.isNull(startPoint)) {
            throw new IllegalStateException();
        }
        this.startPoint = startPoint;
        return this;
    }

    @Override
    public BallsControllerBuilder addTimeInterval(final long timeInterval) {
        if (timeInterval <= 0) {
            throw new IllegalArgumentException();
        }
        this.timeInterval = timeInterval;
        return this;
    }

    @Override
    public BallsControllerBuilder addNumberOfStepBetweenBalls(final int stepBetweenBalls) {
        if (stepBetweenBalls < 0) {
            throw new IllegalArgumentException();
        }
        this.stepBetweenBalls = stepBetweenBalls;
        return this;
    }

    @Override
    public BallsControllerBuilder addEndLaunchObserver(final Observer<Set<? extends Ball>> endLaunch) {
        if (Objects.isNull(endLaunch)) {
            throw new IllegalArgumentException();
        }
        this.ballsStop.addObserver(endLaunch);
        return this;
    }

    @Override
    public BallsController build() {
        final Set<Ball> balls = new HashSet<>();
        if (this.type.equals(Type.SEQUENTIAL)) {
            return this.sequential(balls);
        } else {
            BallsAgentPause ballsAgent = null;
            LaunchControllerPause launchController = null;
            switch (type) {
                case SINGLE_THREAD:
                    switch (time) {
                        case ABSTRACT_TIME:
                            switch (pause) {
                                case PAUSE:
                                    ballsAgent = ballsAgentFactory.standardThreadBallPauseMovement(balls, startPoint, timeInterval);
                                    launchController = launchControllerFactory.standardThreadPauseBallLaunch(balls, ballsAgent, timeInterval * stepBetweenBalls);
                                    break;
                                case UNPAUSE:
                                    ballsAgent = ballsAgentFactory.standardThreadBallMovement(balls, startPoint, timeInterval);
                                    launchController = launchControllerFactory.standardThreadBallLaunch(balls, ballsAgent, timeInterval * stepBetweenBalls);
                                    break;
                                default:
                                    throw new IllegalStateException("Unexpected value: " + this.pause);
                            }
                            break;
                        case EFFECTIVE_TIME:
                            switch (pause) {
                                case PAUSE:
                                    ballsAgent = ballsAgentFactory.effectiveTimeThreadBallPauseMovement(balls, startPoint, timeInterval);
                                    launchController = launchControllerFactory.standardThreadPauseBallLaunch(balls, ballsAgent, timeInterval * stepBetweenBalls);
                                    break;
                                case UNPAUSE:
                                    ballsAgent = ballsAgentFactory.effectiveTimeThreadBallMovement(balls, startPoint, timeInterval);
                                    launchController = launchControllerFactory.standardThreadBallLaunch(balls, ballsAgent, timeInterval * stepBetweenBalls);
                                    break;
                                default:
                                    throw new IllegalStateException("Unexpected value: " + this.pause);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unexpected value: " + this.time);
                    }
                    break;
                case MULTI_THREAD:
                    throw new UnsupportedOperationException();
                default:
                    throw new IllegalStateException("Unexpected value: " + this.type);
            }
            return this.thread(balls, ballsAgent, launchController);
        }
    }

    private BallsController sequential(final Set<Ball> balls) {
        return new BallsControllerAbstract<>(this.ballsBuilder, this.ballsStop,
                balls, this.launchControllerFactory.standardBallLaunch(balls, this.stepBetweenBalls),
                this.ballsAgentFactory.standardBallMovement(balls, this.startPoint, timeInterval), this.initialBalls) {

            @Override
            public void pause() {
                throw new UnsupportedOperationException();
            }

            @Override
            public void restart() {
                throw new UnsupportedOperationException();
            }

            @Override
            public boolean isPaused() {
                return false;
            }
        };
    }

    private BallsController thread(final Set<Ball> balls, final BallsAgentPause ballsAgentPause, final LaunchControllerPause launchControllerPause) {
        return new BallsControllerAbstract<>(this.ballsBuilder, this.ballsStop,
                balls, launchControllerPause, ballsAgentPause, this.initialBalls) {

            @Override
            public void pause() {
                ballsAgentPause.pause();
                launchControllerPause.pause();
            }

            @Override
            public void restart() {
                ballsAgentPause.restart();
                launchControllerPause.restart();
            }

            @Override
            public boolean isPaused() {
                return ballsAgentPause.isPause() || launchControllerPause.isPause();
            }
        };
    }
}
