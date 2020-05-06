package model.collision;

import javafx.scene.shape.Shape;
import model.ball.Ball;
import element.Point2D;
import element.Point2DImpl;
import java.util.List;
import java.util.Optional;

/**
 * Class that implement the Collision and manage all type of collision.
 */
public final class CollisionImpl implements Collision {
    private final BlocksCollision blocksCollision;
    private final BordersCollision bordersCollision;

    /**
     *Default empty Constructor.
     */
    public CollisionImpl() {
        this(null, 0, 0, 0, 0);
    }

    /**
     * Constructor of CollisionImpl with List of Shape and 2 opposite corner.
     *
     * @param blocks all the current blocks
     * @param topLeft position of top left corner
     * @param bottomRight position of bottom right corner
     */
    public CollisionImpl(final List<Shape> blocks, final Point2D topLeft, final Point2D bottomRight) {
        bordersCollision = new BordersCollision(topLeft, bottomRight);
        blocksCollision = new BlocksCollision(blocks);

    }

    /**
     * Constructor of CollisionImpl with List of Shape and the 4 different location (top, left, bottom, right).
     *
     * @param blocks all the current blocks
     * @param top the current position of top of the filed
     * @param left the current position of left of the filed
     * @param bottom the current position of bottom of the filed
     * @param right the current position of right of the filed
     */
    public CollisionImpl(final List<Shape> blocks, final double top, final double left, final double bottom,
                         final double right) {
        this(blocks, new Point2DImpl(top, left), new Point2DImpl(bottom, right));
    }

    @Override
    public void updateBlocks(final List<Shape> blocks) {
        this.blocksCollision.updateBlocks(blocks);
    }

    @Override
    public Optional<CollisionDetectedImpl> checkCollision(final Ball ball) {
        if (ball.getSpeed() == 0) {
            return Optional.empty();
        }

        Point2D correctPosition = ball.getPosition();
        boolean outBound = false;

        if (!bordersCollision.checkBallInField(ball)) {
            //reallocate the ball that is out of bound
            correctPosition = bordersCollision.relocateBall(ball);
            outBound = true;
        }

        //error case change correct position!! thing how to do!! FIXED!!!
        var collision = this.blocksCollision.checkCollisionWithBlocks(ball, correctPosition);
        if (collision.isEmpty()) {
            if (outBound) {
                return bordersCollision.collisionWithBorders(ball, correctPosition);
            }
            return Optional.empty();
        }
        return collision;
    }
}
