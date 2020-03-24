import Model.Ball.Ball;
import Model.Ball.BallBuilder;
import Model.Ball.BallBuilderImpl;
import Model.Collision.*;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2DImpl;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TestCollisions {
    private BallBuilder builder = new BallBuilderImpl();
    private static Optional NO_COLLISION = Optional.empty();

    @Test
    void testWithNoSpeedBall() {
        Collision collisionCheck = new CollisionImpl(null, 486, 0, 61, 350);
        Point2D position = new Point2DImpl(1, 1);
        Ball ball = builder.setStartPosition(position).setRadius(1).build();
        ball.setDirection(new Vector2DImpl(0, 0));

        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);
    }

    @Test
    void testBottomCollision() {
        Collision collisionCheck = new CollisionImpl(null, 500, 0, 0, 350);
        int x = 5;
        Point2D position = new Point2DImpl(x, 5);
        Ball ball = builder.setStartPosition(position).setRadius(1).build();
        ball.setDirection(new Vector2DImpl(0, -1));
        //4
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByDistance(1);
        //3
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByDistance(1);
        //2
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByDistance(1);
        //1
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByDistance(1);
        //0
        assertEquals(collisionCheck.checkCollision(ball), bottomCollision(new Point2DImpl(x,1)));
        ball.collision(collisionCheck.checkCollision(ball).get().newCenterPosition.get(), ball.getDirection());

        ball.moveByDistance(2);
        //-1
        assertEquals(collisionCheck.checkCollision(ball), bottomCollision(new Point2DImpl(x,1)));
        ball.collision(collisionCheck.checkCollision(ball).get().newCenterPosition.get(), ball.getDirection());

        ball.moveByDistance(3);
        //-2
        assertEquals(collisionCheck.checkCollision(ball), bottomCollision(new Point2DImpl(x,1)));
        ball.collision(collisionCheck.checkCollision(ball).get().newCenterPosition.get(), ball.getDirection());
    }

    private Optional<CollisionDetected> bottomCollision(final Point2D newPos){
        return Optional.of(new CollisionDetected(Optional.empty(), Optional.empty(), Optional.of(newPos)));
    }

    @Test
    void testBottomCollisionNotVerticalDirection() {
        Collision collisionCheck = new CollisionImpl(null, 500, 0, 0, 350);
        int x = 5;
        Point2D position = new Point2DImpl(x, 5);
        Ball ball = builder.setStartPosition(position).setRadius(1).build();
        ball.setDirection(new Vector2DImpl(1, -1));
        //4
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByTime(1);
        //3.7
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByTime(1);
        //2.6
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByTime(1);
        //1.9
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByTime(1);
        //1.2
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByTime(1);
        //0.5
        assertEquals(collisionCheck.checkCollision(ball), NO_COLLISION);

        ball.moveByTime(1);
        //-0.2
        assertEquals(collisionCheck.checkCollision(ball), bottomCollision(new Point2DImpl(9,1)));
        //this is correct and Brighi method take error!!!!
        ball.collision(collisionCheck.checkCollision(ball).get().newCenterPosition.get(), ball.getDirection());
    }

}
