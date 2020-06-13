package testCollisions.Blocks;

import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import model.collision.CollisionDetected;
import model.collision.CollisionManager;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionManagerImpl;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCollisionWith2Blocks {
    private final BallBuilder builder = new BallBuilderImpl();
    List<Shape> blocks;
    Ball ball;
    CollisionManager collisionManagerCheck = new CollisionManagerImpl(null, 600, 350, 0, 0);

    private void setTwoBlocks(final int x1, final int y1, final int x2, final int y2) {
        blocks = List.of(new Rectangle(x1,y1,50,50), new Rectangle(x2, y2, 50, 50));
        collisionManagerCheck.updateBlocks(blocks);
    }

    private void setBall(final int x, final int y, final int radius, final Vector2D dir) {
        ball = builder.addStartPosition(new Point2DImpl(x, y)).setRadius(radius).build();
        ball.setDirection(dir);
    }

    @Test
    void testCollisionWith2BlocksFromBottom() {
        //from bottom
        setTwoBlocks(0, 50, 50, 50);
        setBall(50, 115, 8, new Vector2DImpl(0, -1));
        Optional<CollisionDetected> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionManagerCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        assertEquals(tmp.get().getBlocks().get().size(), 2);
        //TODO replace in y wrong!!!
        tmp = collisionManagerCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Vertical CollisionManager From Bottom");
    }

    @Test
    void testCollisionWith2BlocksFromTop() {
        //from top
        setTwoBlocks(0, 50, 50, 50);
        setBall(50, 30, 8, new Vector2DImpl(0, 1));
        Optional<CollisionDetected> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionManagerCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        assertEquals(tmp.get().getBlocks().get().size(), 2);
        //TODO replace in y wrong!!!
        tmp = collisionManagerCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Vertical CollisionManager From Top");
    }

    @Test
    void testCollisionWith2BlocksFromLeft() {
        //from left
        setTwoBlocks(50, 50, 50, 100);
        setBall(30, 100, 8, new Vector2DImpl(1, 0));
        Optional<CollisionDetected> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionManagerCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        assertEquals(tmp.get().getBlocks().get().size(), 2);
        //TODO replace in x wrong!!!
        tmp = collisionManagerCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Horizontal CollisionManager From Left");
    }

    @Test
    void testCollisionWith2BlocksFromRight() {
        //from right
        setTwoBlocks(50, 50, 50, 100);
        setBall(130, 100, 8, new Vector2DImpl(-1, 0));
        Optional<CollisionDetected> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionManagerCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        assertEquals(tmp.get().getBlocks().get().size(), 2);
        //TODO replace in x wrong!!!
        tmp = collisionManagerCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Horizontal CollisionManager From Right");
    }
}
