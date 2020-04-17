package testCollisions;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2DImpl;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.collision.Collision;
import model.collision.CollisionImpl;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import org.junit.jupiter.api.Test;
import java.util.List;

public class TestCollisionsWithBlocks {
    private final BallBuilder builder = new BallBuilderImpl();
    List<Shape> blocks = List.of(new Rectangle(0,50,50,50));
    Collision collisionCheck = new CollisionImpl(blocks, 600, 0, 0, 350);

    @Test
    void testVerticalCollisionWithBlockFromTop(){
        //from top
        Point2D position = new Point2DImpl(26, 123);
        Ball ball = builder.addStartPosition(position).setRadius(25).build();
        ball.setDirection(new Vector2DImpl(0, -1));
        var tmp = collisionCheck.checkCollision(ball).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());
        ball.collision(tmp.getNewCenterPosition().get(), tmp.getNewDirection().get());
    }

    @Test
    void testNotVerticalCollisionWithBlockFromTop(){
        //from top different angle
        Point2D position = new Point2DImpl(26, 123);
        Ball ball = builder.addStartPosition(position).setRadius(25).build();
        ball.setDirection(new Vector2DImpl(-1, -1));
        var tmp = collisionCheck.checkCollision(ball).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());
        ball.collision(tmp.getNewCenterPosition().get(), tmp.getNewDirection().get());
    }

    @Test
    void testHorizontalCollisionWithBlockFromLeft(){
        //from left
        Point2D position = new Point2DImpl(74, 75);
        Ball ball = builder.addStartPosition(position).setRadius(25).build();
        ball.setDirection(new Vector2DImpl(-1, 0));
        var tmp = collisionCheck.checkCollision(ball).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());
        ball.collision(tmp.getNewCenterPosition().get(), tmp.getNewDirection().get());
    }

    @Test
    void testAngleTopLeftWithPrecisionDirection(){
        //bad
        //angle
        Point2D position = new Point2DImpl(65, 115);
        Ball ball = builder.addStartPosition(position).setRadius(25).build();
        ball.setDirection(new Vector2DImpl(-1, -1));
        var tmp = collisionCheck.checkCollision(ball).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());
        ball.collision(tmp.getNewCenterPosition().get(), tmp.getNewDirection().get());
    }

    @Test
    void testAngleTopLeft(){
        //angle
        Point2D position = new Point2DImpl(65, 117);
        Ball ball = builder.addStartPosition(position).setRadius(25).build();
        ball.setDirection(new Vector2DImpl(-1, -1));
        var tmp = collisionCheck.checkCollision(ball).get();
        System.out.println(tmp.getNewCenterPosition());
        System.out.println(tmp.getNewDirection());
        ball.collision(tmp.getNewCenterPosition().get(), tmp.getNewDirection().get());
    }
}
