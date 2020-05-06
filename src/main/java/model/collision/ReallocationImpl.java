package model.collision;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import model.ball.Ball;
import java.util.Optional;

/**
 * Abstract class with the implementation of Reallocation interface.
 */
abstract class ReallocationImpl implements Reallocation {

    @Override
    public final Point2D getNewPositionOfBall(final Vector2D penetration, final Ball ball) {
        Optional<Vector2D> tmpPenetration = fixPenetration(penetration, ball.getDirection());
        if (tmpPenetration.isEmpty()) {
            return ball.getPosition();
        }
        final var movement = tmpPenetration.get().getModulus() / ball.getDirection().getModulus();
        final var err = ball.getDirection().scalarMultiplication(-movement);
        return new Point2DImpl(ball.getPosition().getX() + err.getXComponent(),
                ball.getPosition().getY() + err.getYComponent());
    }

    /* If a ball have a collision with a block, not in angle,
    the penetration result is a 0 and a distance of penetration
    in x or y axis. With this method i fix the 0 value
    with the correct value with a simple proportion.*/
    private Optional<Vector2D> fixPenetration(final Vector2D penetration, final Vector2D dirBall) {
        if (penetration.getXComponent() == 0) {
            if (penetration.getYComponent() == 0) {
                return Optional.empty();
            }
            var tmpX = penetration.getYComponent() * dirBall.getXComponent() / dirBall.getYComponent();
            return Optional.of(new Vector2DImpl(tmpX, penetration.getYComponent()));
        } else if (penetration.getYComponent() == 0) {
            var tmpY = penetration.getXComponent() * dirBall.getYComponent() / dirBall.getXComponent();
            return Optional.of(new Vector2DImpl(penetration.getXComponent(), tmpY));
        }
        return Optional.of(penetration);
    }

    @Override
    public final Vector2D getNewDirectionOfBall(final Vector2D penetration, final Ball ball) {
        if (penetration.getXComponent() == penetration.getYComponent()) {
            //angle!!
            return ball.getDirection().scalarMultiplication(-1);
        }
        if (penetration.getXComponent() == 0) {
            //y
            return easyVectorMultiplication(ball.getDirection(), 1, -1);
        }
        if (penetration.getYComponent() == 0) {
            //x
            return easyVectorMultiplication(ball.getDirection(), -1, 1);
        }
        if (penetration.getXComponent() > penetration.getYComponent()) {
            //y
            return easyVectorMultiplication(ball.getDirection(), 1, -1);
        }
        if (penetration.getXComponent() < penetration.getYComponent()) {
            //x
            return easyVectorMultiplication(ball.getDirection(), -1, 1);
        }
        return null;
    }

    private Vector2D easyVectorMultiplication(final Vector2D dir, final int xComponent, final int yComponent) {
        return dir.vectorMultiplication(new Vector2DImpl(xComponent, yComponent));
    }
}
