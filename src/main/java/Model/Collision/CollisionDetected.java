package Model.Collision;

import Model.Block.Block;
import com.google.common.collect.ImmutableList;
import elements2D.Point2D;
import elements2D.Vector2D;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Class that permit to return multiple arguments at the same time
 */
public class CollisionDetected {
    private Optional<List<Block>> blocks;
    private Optional<Vector2D> newDirection;
    private Optional<Point2D> newCenterPosition;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollisionDetected that = (CollisionDetected) o;
        return Objects.equals(blocks, that.blocks) &&
                Objects.equals(newDirection, that.newDirection) &&
                Objects.equals(newCenterPosition, that.newCenterPosition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blocks, newDirection, newCenterPosition);
    }

    /**
     * @param _blocks list of blocks that the bal hit.
     * @param _newDirection new direction of the ball.
     * @param _newCenterPosition new position of the ball (where was the collision).
     *
     * Constructor of CollisionDetected
     */
    public CollisionDetected(final Optional<List<Block>> _blocks, final Optional<Vector2D> _newDirection, final Optional<Point2D> _newCenterPosition){
        blocks = _blocks;
        newDirection = _newDirection;
        newCenterPosition = _newCenterPosition;
    }

    /**
     *
     * @return a immutable list of blocks
     */
    public Optional<List<Block>> getBlocks() {
        if(blocks.isPresent()) {
            return Optional.of(Collections.unmodifiableList(blocks.get()));
        }
        else{
            return Optional.empty();
        }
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
