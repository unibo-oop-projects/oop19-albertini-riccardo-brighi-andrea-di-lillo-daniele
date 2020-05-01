package model.collision;

import javafx.scene.shape.Shape;
import model.ball.Ball;
import element.Point2D;
import element.Point2DImpl;
import java.util.List;
import java.util.Optional;

/**
 * Class that implement the Collision.
 */
public class CollisionImpl implements Collision {
    private final double top;
    private final double left;
    private final double bottom;
    private final double right;
    private final BlocksCollision blocksCollision;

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
        this(blocks, topLeft.getY(), topLeft.getX(), bottomRight.getY(), bottomRight.getX());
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
        this.top = top;
        this.left = left;
        this.bottom = bottom;
        this.right = right;
        blocksCollision = new BlocksCollision(blocks);
    }

    /**
     * Getter for top field.
     *
     * @return top field
     */
    protected final double getTop() {
        return top;
    }

    /**
     * Getter for left field.
     *
     * @return left field
     */
    protected final double getLeft() {
        return left;
    }

    /**
     * Getter for bottom field.
     *
     * @return bottom field
     */
    protected final double getBottom() {
        return bottom;
    }

    /**
     * Getter for right field.
     *
     * @return right field
     */
    protected final double getRight() {
        return right;
    }

    @Override
    public final void updateBlocks(final List<Shape> blocks) {
        this.blocksCollision.updateBlocks(blocks);
    }

    @Override
    public final Optional<CollisionDetectedImpl> checkCollision(final Ball ball) {
        if (ball.getSpeed() == 0) {
            return Optional.empty();
        }

        Point2D correctPosition = ball.getPosition();
        final BordersCollision bordersCollision = new BordersCollision(new Point2DImpl(left, top),
                new Point2DImpl(right, bottom));
        boolean outBound = false;

        if (!checkBallInField(ball)) {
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

    private boolean checkBallInField(final Ball ball) {
        return !(checkBallOutYComponent(ball) || checkBallOutXComponent(ball));
    }

    /**
     * Method to check if the ball is out of top or bottom.
     *
     * @param ball current ball
     * @return true or false
     */
    protected boolean checkBallOutYComponent(final Ball ball) {
        return ball.getPosition().getY() - ball.getRadius() <= bottom || ball.getPosition().getY() + ball.getRadius() >= top;
    }

    /**
     * Method to check if the ball is out of left or right.
     *
     * @param ball current ball
     * @return true or false
     */
    protected boolean checkBallOutXComponent(final Ball ball) {
        return left < right
                ? ball.getPosition().getX() - ball.getRadius() <= left || ball.getPosition().getX() + ball.getRadius() >= right
                : ball.getPosition().getX() - ball.getRadius() <= right || ball.getPosition().getX() + ball.getRadius() >= left;
    }
}
