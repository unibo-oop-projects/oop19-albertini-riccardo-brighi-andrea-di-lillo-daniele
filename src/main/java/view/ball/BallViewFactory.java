package view.ball;

import element.Point2D;
import javafx.scene.Node;
import utility.BallColor;

public interface BallViewFactory {

    /**
     * @param position the position of the ball
     * @param radius   the radius of the ball
     * @param color    the color of the ball
     * @return a Node that represents a Ball
     */

    Node standardBalls(Point2D position, double radius, BallColor color);

}

