package testCollisions;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2DImpl;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.block.Block;
import model.block.BlockImpl;
import model.collision.Collision;
import model.collision.CollisionImpl;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class TestCollisionsWithBlocks {
    Collision collisionCheck;
    private BallBuilder builder = new BallBuilderImpl();

    @Test
    void zero() {
        List<Shape> blocks = new ArrayList<>();
        blocks.add(new Rectangle(0,50,50,50));
        collisionCheck = new CollisionImpl(blocks, 600, 0, 0, 350);

        //from top
        Point2D position = new Point2DImpl(26, 123);
        Ball ball = builder.addStartPosition(position).setRadius(25).build();
        ball.setDirection(new Vector2DImpl(0, -1));
        var tmp = collisionCheck.checkCollision(ball).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());

        //from left
        Point2D position2 = new Point2DImpl(74, 75);
        Ball ball2 = builder.addStartPosition(position2).setRadius(25).build();
        ball2.setDirection(new Vector2DImpl(-1, 0));
        tmp = collisionCheck.checkCollision(ball2).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());

        //angle
        Point2D position3 = new Point2DImpl(65, 115);
        Ball ball3 = builder.addStartPosition(position3).setRadius(25).build();
        ball3.setDirection(new Vector2DImpl(-1, -1));
        tmp = collisionCheck.checkCollision(ball3).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());

        //angle
        Point2D position4 = new Point2DImpl(65, 117);
        Ball ball4 = builder.addStartPosition(position4).setRadius(25).build();
        ball4.setDirection(new Vector2DImpl(-1, -1));
        tmp = collisionCheck.checkCollision(ball4).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());
    }
}
