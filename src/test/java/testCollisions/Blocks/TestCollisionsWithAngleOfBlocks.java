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
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCollisionsWithAngleOfBlocks {
    private final BallBuilder builder = new BallBuilderImpl();
    List<Shape> blocks;
    Ball ball;
    CollisionManager collisionManagerCheck = new CollisionManagerImpl(null, 600, 350, 0, 0);

    private void setOneBlock(final int x, final int y) {
        blocks = List.of(new Rectangle(x,y,50,50));
        collisionManagerCheck.updateBlocks(blocks);
    }

    private void setBall(final int x, final int y, final int radius, final Vector2D dir) {
        ball = builder.addStartPosition(new Point2DImpl(x, y)).setRadius(radius).build();
        ball.setDirection(dir);
    }

    private void defaultTest(final Pair<Integer, Integer> blockPosition, final Pair<Integer, Integer> ballPosition,
                             final int ballRadius, final Vector2D ballDirection) {
        //default
        setOneBlock(blockPosition.getLeft(), blockPosition.getRight());
        setBall(ballPosition.getLeft(), ballPosition.getRight(), ballRadius, ballDirection);
        Optional<CollisionDetected> tmp;
        do {
            ball.moveByDistance(1);
            tmp = collisionManagerCheck.checkCollision(ball);
        } while (tmp.isEmpty());
        ball.collision(tmp.get().getNewCenterPosition().get(), tmp.get().getNewDirection().get());
        tmp = collisionManagerCheck.checkCollision(ball);
        assertTrue(tmp.isEmpty());
    }

    @Test
    void testAngleTopRightFromPreciseVector() {
        defaultTest(new ImmutablePair<>(0,50), new ImmutablePair<>(70, 30), 8, new Vector2DImpl(-1, 1));
        System.out.print("Angle Top Right From Precise Vector");
    }

    @Test
    void testAngleBottomRightFromPreciseVector() {
        defaultTest(new ImmutablePair<>(0,50), new ImmutablePair<>(70, 120), 8, new Vector2DImpl(-1, -1));
        System.out.print("Angle Bottom Right From Precise Vector");
    }

    @Test
    void testAngleTopLeftFromPreciseVector() {
        defaultTest(new ImmutablePair<>(50,50), new ImmutablePair<>(30, 30), 8, new Vector2DImpl(1, 1));
        System.out.print("Angle Top Left From Precise Vector");
    }

    @Test
    void testAngleBottomLeftFromPreciseVector() {
        defaultTest(new ImmutablePair<>(50,50), new ImmutablePair<>(30, 120), 8, new Vector2DImpl(1, -1));
        System.out.print("Angle Bottom Left From Precise Vector");
    }
}
