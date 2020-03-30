package controller.ballscontroller;

import model.ball.Ball;
import model.ball.BallBuilder;
import utility.Observer;
import element2d.Point2D;

import java.util.Set;

@Deprecated
public interface BallsControllerFactory {

    /**
     * @param builder    the builder of the balls
     * @param endLaunch  the observers that had to notify if the launch ends
     * @param startPoint the start of the fist ball
     * @return a BallsController
     */

    BallsController standardBallsController(final BallBuilder builder, final Set<Observer<Set<? extends Ball>>> endLaunch, final Point2D startPoint);
}
