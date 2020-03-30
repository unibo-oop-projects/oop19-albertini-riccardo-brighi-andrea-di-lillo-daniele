package controller.ballscontroller;

import element2d.Point2D;
import model.ball.Ball;
import model.ball.BallBuilder;
import utility.Observer;

import java.util.Set;

public interface BallsControllerBuilder {

    enum Type {
        SEQUENTIAL,
        SINGLE_THREAD,
        MULTI_THREAD
    }

    enum Pause {
        PAUSE,
        UNPAUSE
    }

    enum Time {
        EFFECTIVE_TIME,
        ABSTRACT_TIME
    }

    /**
     * @return a BallsController
     * @throws IllegalStateException if the parameter are incompatible
     */
    BallsController build() throws IllegalStateException;

    /**
     * @param type the type of the BallsController
     * @return the BallsControllerBuilder
     */

    BallsControllerBuilder setType(final Type type);

    /**
     * @param pause the type of pause
     * @return the BallsControllerBuilder
     * @throws IllegalStateException if the @param pause is incompatible
     */

    BallsControllerBuilder setPause(final Pause pause) throws IllegalStateException;

    /**
     * @param time the type of time
     * @return the BallsControllerBuilder
     * @throws IllegalStateException if the @param time is incompatible
     */

    BallsControllerBuilder setTime(final Time time) throws IllegalStateException;

    /**
     * @param initialBalls the initial balls
     * @return the BallsControllerBuilder
     * @throws IllegalArgumentException if the @param initialBalls is minus of 1
     */

    BallsControllerBuilder setInitialBalls(final int initialBalls) throws IllegalArgumentException;

    /**
     * @param ballsBuilder the builder of the balls
     * @return the BallsControllerBuilder
     * @throws IllegalArgumentException if the @param ballsBuilder is null
     */

    BallsControllerBuilder setBallsBuilder(final BallBuilder ballsBuilder) throws IllegalArgumentException;

    /**
     * @param startPoint the point of start
     * @return the BallsControllerBuilder
     * @throws IllegalArgumentException if the @param startPoint is null
     */

    BallsControllerBuilder setStartPosition(final Point2D startPoint) throws IllegalArgumentException;

    /**
     * @param timeInterval the time interval
     * @return the BallsControllerBuilder
     * @throws IllegalArgumentException if the @param timeInterval is minus of 1
     */

    BallsControllerBuilder setTimeInterval(final long timeInterval) throws IllegalArgumentException;

    /**
     * @param stepBetweenBalls the step between the balls
     * @return the BallsControllerBuilder
     * @throws IllegalArgumentException if the @param timeInterval is minus of 0
     */

    BallsControllerBuilder setNumberOfStepBetweenBalls(final int stepBetweenBalls) throws IllegalArgumentException;

    /**
     * @param endLaunch the observer of the end launch
     * @return the BallsControllerBuilder
     * @throws IllegalArgumentException if the @param endLaunch is null
     */

    BallsControllerBuilder addEndLaunchObserver(final Observer<Set<? extends Ball>> endLaunch) throws IllegalArgumentException;


}
