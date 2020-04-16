package testCollisions;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2DImpl;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import model.collision.Collision;
import model.collision.CollisionDetectedImpl;
import model.collision.CollisionImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCollisionWithCornersCorrectOrigin {
    private final BallBuilder builder = new BallBuilderImpl();
    Collision collisionCheck = new CollisionImpl(null, 500, 350, 0, 0);

    private Optional<CollisionDetectedImpl> bottomCollision(final Point2D newPos) {
        return Optional.of(new CollisionDetectedImpl(newPos));
    }

    @Test
    void testCornerTopRight() {
        int x = 4, y= 496;
        Point2D position = new Point2DImpl(x, y);
        Ball ball = builder.addStartPosition(position).setRadius(1).build();
        ball.setDirection(new Vector2DImpl(-1, 1));
        //3
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //2.3
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //1.6
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //0.9
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //0.2-
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //-0.5
        assertEquals(collisionCheck.checkCollision(ball), bottomCollision(new Point2DImpl(1,499)));
        ball.collision(collisionCheck.checkCollision(ball).get().getNewCenterPosition().get(), new Vector2DImpl(0, 0));
    }

    @Test
    void testCornerTopLeft() {
        int x = 346, y= 496;
        Point2D position = new Point2DImpl(x, y);
        Ball ball = builder.addStartPosition(position).setRadius(1).build();
        ball.setDirection(new Vector2DImpl(1, 1));
        //3
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //2.3
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //1.6
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //0.9
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //0.2
        assertTrue(collisionCheck.checkCollision(ball).isEmpty());

        ball.moveByDistance(1);
        //-0.5
        assertEquals(collisionCheck.checkCollision(ball), bottomCollision(new Point2DImpl(349,499)));
        ball.collision(collisionCheck.checkCollision(ball).get().getNewCenterPosition().get(), new Vector2DImpl(0, 0));
    }

}