package Model.Collision;

import Model.Ball.Ball;
import Model.Block.Block;
import elements2D.Point2D;
import javafx.util.Pair;
import java.util.Map;
import java.util.Optional;

public class CollisionImpl implements Collision {
    private Map<Pair<Integer, Integer>, Block> blocks;
    private Point2D topLeftField;
    private Point2D bottomRightField;

    public CollisionImpl(Map<Pair<Integer, Integer>, Block> _blocks, Point2D _topLeftField, Point2D _bottomRightField){
        blocks = _blocks;
        topLeftField = _topLeftField;
        bottomRightField = _bottomRightField;
    }

    @Override
    public Optional<CollisionDetected> checkCollision(Ball ball) {
        return Optional.empty();
    }
}
