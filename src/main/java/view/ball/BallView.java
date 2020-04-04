package view.ball;

import element.Point2D;
import javafx.scene.Node;

public abstract class BallView extends Node {

    /**
     * @return the radius of the ball
     */
    abstract double getRadius();

    /**
     * @return the position of hte ball
     */

    abstract Point2D getPosition();

}