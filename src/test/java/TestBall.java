import Model.Ball.*;
import Utility.*;
import elements2D.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestBall {

    private static final double DOUBLE_PRECISION = 0.1;
    private BallBuilder builder = new BallBuilderImpl();
    private RangeFactory rangeFactory = new RangeFactoryImpl();

    @Test
    void testBuilder() {

        assertThrows(IllegalStateException.class, builder::build);

        assertThrows(IllegalArgumentException.class, () -> builder.setRadius(-2));

        assertThrows(IllegalArgumentException.class, () -> builder.setDamage(-2));

        assertThrows(IllegalArgumentException.class, () -> builder.addMovementObserver(null));

        assertThrows(IllegalArgumentException.class, () -> builder.addStopObserver(null));

        assertThrows(IllegalArgumentException.class, () -> builder.setStartPosition(null));
    }


    @Test
    void testBallMovementByTime() {

        final Vector2D direction = new Vector2DImpl(1, 1);
        Point2D position = new Point2DImpl(0, 0);

        Ball ball = builder.setStartPosition(position).build();
        ball.setDirection(direction);

        final long timeInterval = 20;
        for (int i : rangeFactory.standardRange(4)) {
            ball.moveByTime(timeInterval);
            assertEquals(position.sum(ball.getDirection().scalarMultiplication(timeInterval * ball.getSpeed())), ball.getPosition());
            position = ball.getPosition();
        }
    }

    @Test
    void testBallMovementByDistance() {

        final Vector2D direction = new Vector2DImpl(1, 1);
        Point2D position = new Point2DImpl(0, 0);

        Ball ball = builder.setStartPosition(position)
                .addMovementObserver((source, arg) -> System.out.println("test"))
                .addStopObserver((source, arg) -> System.out.println("stop"))
                .build();
        ball.setDirection(direction);

        final double distance = 40;
        for (int i : rangeFactory.standardRange(6)) {
            ball.moveByDistance(distance);
            assertEquals(position.sum(ball.getDirection().scalarMultiplication(distance)), ball.getPosition());
            position = ball.getPosition();
        }
        ball.setDirection(new Vector2DImpl(0, 0));
    }

    @Test
    void testBallCollision() {
        final Vector2D direction = new Vector2DImpl(1, 0);
        final Vector2D newDirection = new Vector2DImpl(0, 1);
        Point2D position = new Point2DImpl(0, 0);

        Ball ball = builder.setStartPosition(position).build();
        ball.setDirection(direction);
        ball.moveByDistance(2);

        ball.collision(position.sum(direction), newDirection);

        assertEquals(position.sum(direction).sum(newDirection), ball.getPosition());

        assertThrows(IllegalArgumentException.class, () -> ball.collision(position, newDirection));
    }
}
