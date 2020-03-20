package Model.Collision;

import Model.Block.Block;
import elements2D.Point2D;
import elements2D.Vector2D;
import java.util.List;
import java.util.Optional;

public class CollisionDetected {
    public Optional<List<Block>> blocks;
    public Optional<Vector2D> newDirection;
    public Optional<Point2D> newCenterPosition;

    public CollisionDetected(final Optional<List<Block>> _blocks, final Optional<Vector2D> _newDirection, final Optional<Point2D> _newCenterPosition){
        blocks = _blocks;
        newDirection = _newDirection;
        newCenterPosition = _newCenterPosition;
    }
}
