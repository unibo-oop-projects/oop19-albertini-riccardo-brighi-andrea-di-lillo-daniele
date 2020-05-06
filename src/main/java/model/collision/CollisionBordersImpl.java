package model.collision;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import model.ball.Ball;
import java.util.Optional;

final class CollisionBordersImpl extends ReallocationImpl implements CollisionBorders {
    private final double top;
    private final double left;
    private final double bottom;
    private final double right;

    /**
     * Constructor of BorderCollision.
     *
     * @param topLeft the point that represent top left angle
     * @param bottomRight the point that represent bottom right angle
     */
    protected CollisionBordersImpl(final Point2D topLeft, final Point2D bottomRight) {
        this.top = topLeft.getX();
        this.left = topLeft.getY();
        this.bottom = bottomRight.getX();
        this.right = bottomRight.getY();
    }

    private Optional<CollisionDetectedImpl> collisionWithBottomBorder(final Point2D newPosition) {
        return Optional.of(new CollisionDetectedImpl(newPosition));
    }

    /**
     * Method to return the collision.
     *
     * @param ball current ball
     * @param relocatedPosition new position of ball (where was the collision)
     * @return the collision if is present or empty
     */
    @Override
    public Optional<CollisionDetectedImpl> collisionWithBorders(final Ball ball, final Point2D relocatedPosition) {
        Vector2D newDirection = ball.getDirection();

        if (relocatedPosition.getY() + ball.getRadius() == top) {
            return this.collisionWithBottomBorder(relocatedPosition);
        }

        if (relocatedPosition.getY() - ball.getRadius() == bottom) {
            newDirection = new Vector2DImpl(newDirection.getXComponent(), newDirection.getYComponent() * -1);
        }

        if (relocatedPosition.getX() + ball.getRadius() == left || relocatedPosition.getX() - ball.getRadius() == right) {
            newDirection = new Vector2DImpl(newDirection.getXComponent() * -1, newDirection.getYComponent());
        }

        return Optional.of(new CollisionDetectedImpl(newDirection, relocatedPosition));
    }

    private double getDistancePlusRadius(final double from, final double to, final double radius) {
        return Math.abs(from - to - radius);
    }

    @Override
    public boolean checkBallInField(final Ball ball) {
        return !(checkBallOutYComponent(ball) || checkBallOutXComponent(ball));
    }

    /**
     * Method to check if the ball is out of top or bottom.
     *
     * @param ball current ball
     * @return true or false
     */
    private boolean checkBallOutYComponent(final Ball ball) {
        return ball.getPosition().getY() - ball.getRadius() <= bottom || ball.getPosition().getY() + ball.getRadius() >= top;
    }

    /**
     * Method to check if the ball is out of left or right.
     *
     * @param ball current ball
     * @return true or false
     */
    private boolean checkBallOutXComponent(final Ball ball) {
        return left < right
                ? ball.getPosition().getX() - ball.getRadius() <= left || ball.getPosition().getX() + ball.getRadius() >= right
                : ball.getPosition().getX() - ball.getRadius() <= right || ball.getPosition().getX() + ball.getRadius() >= left;
    }

    /**
     * Relocate the ball if is out of bounds.
     *
     * @param ball current ball
     * @return the new position (where was the collision) or the his position
     */
    @Override
    public Point2D relocateBall(final Ball ball) {
        Point2D pos = ball.getPosition();
        Vector2D penetration = new Vector2DImpl(0, 0);
        //bottom top
        if (checkBallOutYComponent(ball)) {
            if (pos.getY() - ball.getRadius() < bottom) {
                penetration = new Vector2DImpl(0, getDistancePlusRadius(pos.getY(), bottom, ball.getRadius()));
            } else if (pos.getY() + ball.getRadius() > top) {
                penetration = new Vector2DImpl(0, getDistancePlusRadius(pos.getY(), top, -ball.getRadius()));
            }
        } else if (checkBallOutXComponent(ball)) { //dx sx
            if (pos.getX() - ball.getRadius() < right) {
                penetration = new Vector2DImpl(getDistancePlusRadius(pos.getX(), right, ball.getRadius()),
                        penetration.getYComponent());
            } else if (pos.getX() + ball.getRadius() > left) {
                penetration = new Vector2DImpl(getDistancePlusRadius(pos.getX(), left, -ball.getRadius()),
                        penetration.getYComponent());
            }
        }
        return super.getNewPositionOfBall(penetration, ball);
    }
}
