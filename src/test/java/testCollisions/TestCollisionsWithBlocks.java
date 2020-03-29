package testCollisions;

import Model.Block.Block;
import Model.Collision.Collision;
import Model.Collision.CollisionImpl;
import controllers.BLKController;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class TestCollisionsWithBlocks {
    Collision collisionCheck;
    BLKController blocksController = new BLKController();

    @Test
    void zero(){
        List<Block> blocks = new ArrayList<>();
        //Block b = new Block();
        //b.inizializeBlock(0,1,0);
        blocks.add(blocksController.newBlock(1,1,1));
        collisionCheck = new CollisionImpl(blocks, 500, 0, 0, 350);
    }
}
