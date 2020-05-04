package testCollisions.Blocks;

import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.collision.Collision;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCollisionsWithBlocks {
    private final BallBuilder builder = new BallBuilderImpl();
    List<Shape> blocks;
    Ball ball;
    Collision collisionCheck = new CollisionImpl(null, 600, 0, 0, 350);

    private void setOneBlock(final int x, final int y) {
        blocks = List.of(new Rectangle(x,y,50,50));
        collisionCheck.updateBlocks(blocks);
    }

    private void setBall(final int x, final int y, final int radius, final Vector2D dir) {
        ball = builder.addStartPosition(new Point2DImpl(x, y)).setRadius(radius).build();
        ball.setDirection(dir);
    }

    //------------------ BOTTOM COLLISION -------------------------------------

    @Test
    void testVerticalCollisionFromBottom() {
        //from bottom
        setOneBlock(0, 50);
        setBall(25, 110, 8, new Vector2DImpl(0, -1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Vertical Collision From Bottom");
    }

    @Test
    void testNotVerticalCollisionFromBottomLeft() {
        //from bottom
        setOneBlock(0, 50);
        setBall(15, 110, 8, new Vector2DImpl(1, -1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Bottom Left");
    }

    @Test
    void testNotVerticalCollisionFromBottomRight() {
        //from bottom
        setOneBlock(0, 50);
        setBall(40, 110, 8, new Vector2DImpl(-1, -1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Bottom Left");
    }

    //------------------ TOP COLLISION -------------------------------------

    @Test
    void testVerticalCollisionFromTop() {
        //from top
        setOneBlock(0, 50);
        setBall(25, 30, 8, new Vector2DImpl(0, 1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Vertical Collision From Top");
    }

    @Test
    void testNotVerticalCollisionFromTopLeft() {
        //from top
        setOneBlock(0, 50);
        setBall(15, 30, 8, new Vector2DImpl(1, 1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Top Left");
    }

    @Test
    void testNotVerticalCollisionFromTopRight() {
        //from top
        setOneBlock(0, 50);
        setBall(40, 30, 8, new Vector2DImpl(-1, 1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Top Right");
    }

    //------------------ RIGHT COLLISION -------------------------------------

    @Test
    void testHorizontalCollisionFromRight() {
        //from right
        setOneBlock(0, 50);
        setBall(70, 75, 8, new Vector2DImpl(-1, 0));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Vertical Collision From Right");
    }

    @Test
    void testNotHorizontalCollisionFromRightTop() {
        //from right
        setOneBlock(0, 50);
        setBall(60, 75, 8, new Vector2DImpl(-0.3, 1.5).getNormalizedVector());
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Right Top");
    }

    @Test
    void testNotHorizontalCollisionFromRightBottom() {
        //from right
        setOneBlock(0, 50);
        setBall(70, 75, 8, new Vector2DImpl(-1, -1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Right Bottom");
    }

    //------------------ LEFT COLLISION -------------------------------------

    @Test
    void testHorizontalCollisionFromLeft() {
        //from left
        setOneBlock(50, 50);
        setBall(20, 75, 8, new Vector2DImpl(1, 0));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Vertical Collision From Left");
    }

    @Test
    void testNotHorizontalCollisionFromLeftTop() {
        //from left
        setOneBlock(50, 50);
        setBall(20, 75, 8, new Vector2DImpl(1, 1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Left Top");
    }

    @Test
    void testNotHorizontalCollisionFromLeftBottom() {
        //from right
        setOneBlock(50, 50);
        setBall(20, 75, 8, new Vector2DImpl(1, -1));
        Optional<CollisionDetectedImpl> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
        System.out.print("Not Vertical Collision From Left Bottom");
    }

}
