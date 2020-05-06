package model.collision;

import element.Point2D;
import javafx.scene.shape.Shape;
import model.ball.Ball;
import java.util.List;
import java.util.Optional;

/**
 * Interface to manage the collisions with blocks.
 */
interface CollisionBlocks extends Reallocation {

    /**
     * Method to update all current Blocks.
     *
     * @param blocks all new current blocks
     */
    void updateBlocks(List<Shape> blocks);

    /**
     * Method to check if there is any collision with block.
     *
     * @param ball current ball
     * @param correctPosition correct position of ball
     * @return empty if there isn't any collision or Optional<CollisionDetectedImpl> if there is one
     */
    Optional<CollisionDetectedImpl> checkCollisionWithBlocks(Ball ball, Point2D correctPosition);
}
