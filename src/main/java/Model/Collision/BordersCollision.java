package Model.Collision;
import Model.Block.Block;
import elements2D.Point2DImpl;
import javafx.util.Pair;

import java.util.Map;

public class BordersCollision extends CollisionImpl{

    public BordersCollision(Map<Pair<Integer, Integer>, Block> blocks, Point2DImpl topLeft, Point2DImpl topRight) {
        super(blocks, topLeft, topRight);
    }
}
