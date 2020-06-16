package controller.mouseactions;

import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;

import java.util.List;

/**
 *
 * @param <P> The type to pass in setStart
 * @param <V> The type to pass in setEnd
 */
public interface Arrow<P, V> {

    /**
     * Sets the end of the arrow.
     *
     * @param vector the direction of the arrow.
     */
    void setEnd(V vector);

    /**
     * Set the starting point of the arrow.
     *
     * @param point the starting point.
     */
    void setStart(P point);

    /**
     * Set the color of the arrow.
     *
     * @param color the color of the arrow.
     */
    void setColor(Color color);

    /**
     * Set if the arrow is visible.
     *
     * @param bool visible or not.
     */
    void setVisible(Boolean bool);

    /**
     * @return all the components of the arrow.
     */
    List<Shape> getChildren();
}
