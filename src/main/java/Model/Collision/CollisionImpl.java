package Model.Collision;

import Model.Ball.Ball;
import Model.Block.Block;
import elements2D.Point2D;
import javafx.util.Pair;

import java.math.BigDecimal;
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
        return Optional.empty();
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

    private Optional<CollisionDetected> collisionWithBorders(final Ball ball){
        //TODO
        return Optional.empty();
    }

}
