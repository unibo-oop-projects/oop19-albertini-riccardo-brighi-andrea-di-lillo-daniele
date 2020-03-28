package Model.Collision;
import Model.Ball.Ball;
import Model.Block.Block;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2D;
import elements2D.Vector2DImpl;
import javafx.util.Pair;

import java.util.Map;
import java.util.Optional;

class BordersCollision extends CollisionImpl{

    protected BordersCollision(Map<Pair<Integer, Integer>, Block> blocks, Point2DImpl topLeft, Point2DImpl topRight) {
        super(blocks, topLeft, topRight);
    }

    protected Optional<CollisionDetectedImpl> collisionWithBottomBorder(final Point2D newPosition){
        return Optional.of(new CollisionDetectedImpl(newPosition));
    }

    protected Optional<CollisionDetectedImpl> collisionWithBorders(final Ball ball, final Point2D relocatedPosition){
        Vector2D newDirection = ball.getDirection();

        if(relocatedPosition.getY() - ball.getRadius() == bottom){
            return this.collisionWithBottomBorder(relocatedPosition);
        }

        if(relocatedPosition.getY() + ball.getRadius() == top){
            newDirection = new Vector2DImpl(newDirection.getXComponent(),
                    newDirection.getYComponent() * -1);
        }

        if(relocatedPosition.getX() - ball.getRadius() == left ||
                relocatedPosition.getX() + ball.getRadius() == right){
            newDirection = new Vector2DImpl(newDirection.getXComponent() * -1,
                    newDirection.getYComponent());
        }
        return Optional.of(new CollisionDetectedImpl(newDirection, relocatedPosition));
    }
}
