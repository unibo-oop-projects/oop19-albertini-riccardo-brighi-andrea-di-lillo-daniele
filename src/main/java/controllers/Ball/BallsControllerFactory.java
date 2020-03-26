package controllers.Ball;

import Model.Ball.BallBuilder;
import Utility.Observer;
import elements2D.Point2D;

import java.util.Set;

public interface BallsControllerFactory {

    /**
     * @param builder    the builder of the balls
     * @param endLaunch  the observers that had to notify if the launch ends
     * @param startPoint the start of the fist ball
     * @param lock the param for the syncroni
     * @return a BallsController
     */

    BallsController standardBallsController(BallBuilder builder, Set<Observer<BallsController>> endLaunch, Point2D startPoint, final Object lock);
}
