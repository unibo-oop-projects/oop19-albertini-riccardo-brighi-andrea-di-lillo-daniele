package controllers.Ball.BallMovement;

import Model.Ball.Ball;
import elements2D.Point2D;

import java.util.Set;

public interface BallsAgentFactory {

    BallsAgent standardBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    BallsAgentThread standardThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    BallsAgentThread standardThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    BallsAgentThread effectiveTimeThreadBallMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);

    BallsAgentThread effectiveTimeThreadBallPauseMovement(Set<Ball> balls, Point2D startPoint, long timeInterval);
}
