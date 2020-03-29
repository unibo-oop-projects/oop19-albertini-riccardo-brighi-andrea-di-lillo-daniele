package model.Collision;

import model.Block.Block;
import element2D.Point2D;
import element2D.Vector2D;
import java.util.List;
import java.util.Optional;

public interface CollisionDetected {

    /**
     *
     * @return an Optional immutableList of blocks
     */
    Optional<List<Block>> getBlocks();

    /**
     *
     * @return an Optional for new direction
     */
    Optional<Vector2D> getNewDirection();

    /**
     *
     * @return an Optional for new center position
     */
    Optional<Point2D> getNewCenterPosition();
}
