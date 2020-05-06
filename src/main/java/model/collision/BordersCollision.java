package model.collision;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import model.ball.Ball;
import java.util.Optional;

import static java.lang.Math.tan;

class BordersCollision extends CollisionImpl {
    /**
     * Constructor of BorderCollision.
     *
     * @param topLeft the point that represent top left angle
     * @param bottomRight the point that represent bottom right angle
     */
    protected BordersCollision(final Point2DImpl topLeft, final Point2DImpl bottomRight) {
        super(null, topLeft, bottomRight);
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
    protected Optional<CollisionDetectedImpl> collisionWithBorders(final Ball ball, final Point2D relocatedPosition) {
        Vector2D newDirection = ball.getDirection();

        if (relocatedPosition.getY() + ball.getRadius() == super.getTop()) {
            return this.collisionWithBottomBorder(relocatedPosition);
        }

        if (relocatedPosition.getY() - ball.getRadius() == super.getBottom()) {
            newDirection = new Vector2DImpl(newDirection.getXComponent(), newDirection.getYComponent() * -1);
        }

        if (relocatedPosition.getX() + ball.getRadius() == super.getLeft() || relocatedPosition.getX() - ball.getRadius() == super.getRight()) {
            newDirection = new Vector2DImpl(newDirection.getXComponent() * -1, newDirection.getYComponent());
        }

        return Optional.of(new CollisionDetectedImpl(newDirection, relocatedPosition));
    }

    private double getDistancePlusRadius(final double from, final double to, final double radius) {
        return Math.abs(from - to - radius);
    }

    /**
     * Relocate the ball if is out of bounds.
     *
     * @param ball current ball
     * @return the new position (where was the collision) or the his position
     */
    protected Point2D relocateBall(final Ball ball) {
        Point2D pos = ball.getPosition();
        Vector2D penetration = new Vector2DImpl(0, 0);
        //bottom top
        if (checkBallOutYComponent(ball)) {
            if (pos.getY() - ball.getRadius() < super.getBottom()) {
                penetration = new Vector2DImpl(0, getDistancePlusRadius(pos.getY(), super.getBottom(), ball.getRadius()));
            } else if (pos.getY() + ball.getRadius() > super.getTop()) {
                penetration = new Vector2DImpl(0, getDistancePlusRadius(pos.getY(), super.getTop(), -ball.getRadius()));
            }
        } else if (checkBallOutXComponent(ball)) { //dx sx
            if (pos.getX() - ball.getRadius() < super.getRight()) {
                penetration = new Vector2DImpl(getDistancePlusRadius(pos.getX(), super.getRight(), ball.getRadius()),
                        penetration.getYComponent());
            } else if (pos.getX() + ball.getRadius() > super.getLeft()) {
                penetration = new Vector2DImpl(getDistancePlusRadius(pos.getX(), super.getLeft(), -ball.getRadius()),
                        penetration.getYComponent());
            }
        }
        return super.getNewPositionOfBall(penetration, ball);
    }
}
