package testCollisions.Blocks;

import element.Point2DImpl;
import element.Vector2D;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import model.collision.Collision;
import model.collision.CollisionImpl;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestCollisionWith2Blocks {
    private final BallBuilder builder = new BallBuilderImpl();
    List<Shape> blocks;
    Ball ball;
    Collision collisionCheck = new CollisionImpl(blocks, 600, 0, 0, 350);

    private void setTwoBlocks(final int x1, final int y1, final int x2, final int y2) {
        blocks = List.of(new Rectangle(x1,y1,50,50), new Rectangle(x2, y2, 50, 50));
        collisionCheck.updateBlocks(blocks);
    }

    private void setBall(final int x, final int y, final int radius, final Vector2D dir) {
        ball = builder.addStartPosition(new Point2DImpl(x, y)).setRadius(radius).build();
        ball.setDirection(dir);
    }

    @Test
    void testCollisionWithBlocks() {

    }
}
