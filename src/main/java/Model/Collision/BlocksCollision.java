package Model.Collision;

import Model.Ball.Ball;
import Model.Block.Block;
import elements2D.Point2DImpl;
import javafx.util.Pair;

import java.util.Map;
import java.util.Optional;

class BlocksCollision extends CollisionImpl {

    protected BlocksCollision(final Map<Pair<Integer, Integer>, Block> blocks,
                                    Point2DImpl topLeft, Point2DImpl topRight) {
        super(blocks, topLeft, topRight);
    }

    protected Optional<CollisionDetectedImpl> collisionWithBlocks(final Ball ball){
        //TODO collisionWithBlocks

        //blocks.get(new Pair<>(0,0)).
        return Optional.empty();
    }

    protected Optional<CollisionDetectedImpl> collisionWithBlocksNormal(final Ball ball){
        //TODO collisionWithBlocksNormal
        return Optional.empty();
    }

    protected Optional<CollisionDetectedImpl> collisionWithBlocksBonus(final Ball ball){
        //TODO collisionWithBlocksBonus
        return Optional.empty();
    }
}
