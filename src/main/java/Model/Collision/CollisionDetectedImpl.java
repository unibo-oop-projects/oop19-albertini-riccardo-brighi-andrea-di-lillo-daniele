package Model.Collision;

import Model.Block.Block;
import elements2D.Point2D;
import elements2D.Vector2D;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Class that permit to return multiple arguments at the same time
 *
 */
public class CollisionDetectedImpl implements CollisionDetected{
    private Triple<Optional<List<Block>>, Optional<Vector2D>, Optional<Point2D>> collisionElements;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollisionDetectedImpl that = (CollisionDetectedImpl) o;
        return Objects.equals(collisionElements, that.collisionElements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(collisionElements);
    }

    /**
     * @param blocks list of blocks that the bal hit.
     * @param newDirection new direction of the ball.
     * @param newCenterPosition new position of the ball (where was the collision).
     *
     *
     * Constructor of CollisionDetectedImpl
     */
    public CollisionDetectedImpl(final List<Block> blocks, final Vector2D newDirection, final Point2D newCenterPosition){
        collisionElements = new  ImmutableTriple<>(Optional.ofNullable(blocks), Optional.ofNullable(newDirection),
                                                    Optional.ofNullable(newCenterPosition));
    }

    public CollisionDetectedImpl(final Vector2D newDirection, final Point2D newCenterPosition){
        this(null, newDirection, newCenterPosition);
    }

    public CollisionDetectedImpl(final Point2D newCenterPosition){
        this(null, null, newCenterPosition);
    }

    @Override
    public Optional<List<Block>> getBlocks() {
        return collisionElements.getLeft();
    }

    @Override
    public Optional<Vector2D> getNewDirection() {
        return collisionElements.getMiddle();
    }

    @Override
    public Optional<Point2D> getNewCenterPosition() {
        return collisionElements.getRight();
    }
}
