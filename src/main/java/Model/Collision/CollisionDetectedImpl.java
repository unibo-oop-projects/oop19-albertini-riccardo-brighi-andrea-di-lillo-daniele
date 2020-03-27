package Model.Collision;

import Model.Block.Block;
import elements2D.Point2D;
import elements2D.Vector2D;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Class that permit to return multiple arguments at the same time
 *
 * @deprecated use triple of apache commons instead.
 */
@Deprecated
public class CollisionDetectedImpl {
    private Optional<List<Block>> blocks;
    private Optional<Vector2D> newDirection;
    private Optional<Point2D> newCenterPosition;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollisionDetectedImpl that = (CollisionDetectedImpl) o;
        return Objects.equals(blocks, that.blocks) &&
                Objects.equals(newDirection, that.newDirection) &&
                Objects.equals(newCenterPosition, that.newCenterPosition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blocks, newDirection, newCenterPosition);
    }

    /**
     * @param blocks list of blocks that the bal hit.
     * @param newDirection new direction of the ball.
     * @param newCenterPosition new position of the ball (where was the collision).
     *
     * Constructor of CollisionDetectedImpl
     */
    public CollisionDetectedImpl(final Optional<List<Block>> blocks, final Optional<Vector2D> newDirection, final Optional<Point2D> newCenterPosition){
        this.blocks = blocks;
        this.newDirection = newDirection;
        this.newCenterPosition = newCenterPosition;
    }

    /**
     *
     * @return a immutable list of blocks
     */
    public Optional<List<Block>> getBlocks() {
        return blocks.map(Collections::unmodifiableList);
    }

    /**
     *
     * @return the new direction
     */
    public Optional<Vector2D> getNewDirection() {
        return newDirection;
    }

    /**
     *
     * @return the new center position
     */
    public Optional<Point2D> getNewCenterPosition() {
        return newCenterPosition;
    }
}
