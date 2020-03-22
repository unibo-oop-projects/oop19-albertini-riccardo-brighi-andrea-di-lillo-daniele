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

/**
 * Class that implement the Collision
 */
public class CollisionImpl implements Collision {
    private Map<Pair<Integer, Integer>, Block> blocks;
    private double top, left, bottom, right;

    /**
     * @param _blocks all the current blocks
     * @param _topLeftField the current top left position of the field
     * @param _bottomRightField the current bottom right position of the field
     *
     * Constructor of CollisionImpl
     */
    public CollisionImpl(final Map<Pair<Integer, Integer>, Block> _blocks, final Point2D _topLeftField, final Point2D _bottomRightField){
        blocks = _blocks;
        top = _topLeftField.getY();
        left = _topLeftField.getX();
        bottom = _bottomRightField.getY();
        right = _bottomRightField.getX();
    }

    @Override
    public void updateBlocks(final Map<Pair<Integer, Integer>, Block> _blocks){
        blocks = _blocks;
    }

    @Override
    public Optional<CollisionDetected> checkCollision(final Ball ball) {
        //TODO
        /*
        COSE DA CONTROLLARE:
        1) la pallina si muove?
        2) la pallina è vicino al basso?
        3) la pallina è vicino ai bordi?
        4) la pallina è vicino ai blocchi?
         */
        if(ball.getSpeed() == 0) {
            return Optional.empty();
        }

        if(ball.getPosition().getY() - ball.getRadius() <= bottom){
            return this.collisionWithBottomBorder(ball);
        }

        if(ball.getPosition().getY() >= top || ball.getPosition().getX() <= left ||  ball.getPosition().getX() >= right){
            return this.collisionWithBorders(ball);
        }

        return Optional.empty();
    }

    private Optional<CollisionDetected> collisionWithBottomBorder(final Ball ball){
        //TODO
        //The ball needs to be repositioned!!!! in the right place
        Point2D newPosition = new Point2DImpl(ball.getPosition().getX(),bottom + ball.getRadius());
        return Optional.of(new CollisionDetected(Optional.empty(), Optional.empty(), Optional.of(newPosition)));
    }

    private Optional<CollisionDetected> collisionWithBorders(final Ball ball){
        //TODO
        //The ball needs to be repositioned!!!! in the right place
        Vector2D newDirection;
        if(ball.getPosition().getY() >= top){
            newDirection = new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);
        }
        else{
            newDirection = new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());
        }
        Point2D newPosition = new Point2DImpl(ball.getPosition().getX(), ball.getPosition().getY());

        return Optional.of(new CollisionDetected(Optional.empty(), Optional.of(newDirection), Optional.of(newPosition)));
    }

    private Optional<CollisionDetected> collisionWithBlocks(final Ball ball){
        //TODO
        return Optional.empty();
    }

    private Optional<CollisionDetected> collisionWithBlocksNormal(final Ball ball){
        //TODO
        return Optional.empty();
    }

    private Optional<CollisionDetected> collisionWithBlocksBonus(final Ball ball){
        //TODO
        return Optional.empty();
    }
}
