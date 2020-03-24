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
}
