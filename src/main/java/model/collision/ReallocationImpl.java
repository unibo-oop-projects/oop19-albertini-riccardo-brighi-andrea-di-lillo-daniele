package model.collision;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import model.ball.Ball;

/**
 * Abstract class with the implementation of Reallocation interface.
 */
abstract class ReallocationImpl implements Reallocation {

    @Override
    public final Point2D getNewPositionOfBall(final Vector2D penetration, final Ball ball) {
        Vector2D tmpPenetration = penetration;
        Vector2D dirBall = ball.getDirection();
        if (tmpPenetration.getXComponent() == 0) {
            if (tmpPenetration.getYComponent() == 0) {
                return ball.getPosition();
            }
            var tmpX = tmpPenetration.getYComponent() * dirBall.getXComponent() / dirBall.getYComponent();
            tmpPenetration = new Vector2DImpl(tmpX, tmpPenetration.getYComponent());
        } else if (tmpPenetration.getYComponent() == 0) {
            var tmpY = tmpPenetration.getXComponent() * dirBall.getYComponent() / dirBall.getXComponent();
            tmpPenetration =
                    new Vector2DImpl(tmpPenetration.getXComponent(), tmpY);
        }
        final var gino = tmpPenetration.getModulus() / ball.getDirection().getModulus();
        final var err = ball.getDirection().scalarMultiplication(-gino);
        return new Point2DImpl(ball.getPosition().getX() + err.getXComponent(),
                ball.getPosition().getY() + err.getYComponent());
    }

    @Override
    public final Vector2D getNewDirectionOfBall(final Vector2D penetration, final Ball ball) {
        if (penetration.getXComponent() == 0) {
            //y
            return new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);
        }
        if (penetration.getYComponent() == 0) {
            //x
            return new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());
        }
        if (penetration.getXComponent() > penetration.getYComponent()) {
            //y
            return new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);
        }
        if (penetration.getXComponent() < penetration.getYComponent()) {
            //x
            return new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());
        }
        //angolo!!
        if (penetration.getXComponent() == penetration.getYComponent()) {
            return ball.getDirection().scalarMultiplication(-1);
        }
        return null;
    }
}
