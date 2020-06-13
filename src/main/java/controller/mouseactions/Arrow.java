package controller.mouseactions;

import element.Point2D;
import element.Vector2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

import java.util.List;

/**
 * Create an arrow like the on in the game.
 */
public interface Arrow {

    /**
     * Sets the end of the arrow.
     *
     * @param vector the direction of the arrow.
     */
    void setEnd(Vector2D vector);

    /**
     * Set the starting point of the arrow.
     *
     * @param point the starting point.
     */
    void setStart(Point2D point);

    /**
     * Set the color of the arrow.
     *
     * @param color the color of the arrow.
     */
    void setColor(Color color);

    /**
     * Set if the arrow is visible
     *
     * @param bool visible or not
     */
    void setVisible(Boolean bool);

    /**
     *
     * @return all the components of the arrow
     */
    List<Shape> getChildren();
}
