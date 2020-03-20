package Model.Collision;

import Model.Ball.Ball;
import Model.Block.Block;
import javafx.util.Pair;

import java.util.Map;
import java.util.Optional;

public interface Collision {
    Optional<CollisionDetected> checkCollision(final Ball ball);

    void updateBlocks(final Map<Pair<Integer, Integer>, Block> _blocks);
}
