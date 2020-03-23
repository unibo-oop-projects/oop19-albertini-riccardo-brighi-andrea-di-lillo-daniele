import Model.Ball.Ball;
import Model.Ball.BallBuilder;
import Model.Ball.BallBuilderImpl;
import controllers.Ball.BallsController;
import controllers.Ball.BallsControllerFactory;
import controllers.Ball.BallsControllerFactoryImpl;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2DImpl;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class TestBallsController {

    BallsControllerFactory factory = new BallsControllerFactoryImpl();
    Point2D start = new Point2DImpl(0, 0);


    @Test
    void TestFactory() throws InterruptedException {
        BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
            arg.setDestination(new Point2DImpl(0,100));
        });

        BallsController controller = factory.standardBallsController(ballBuilder, Set.of((source, arg) -> System.out.println("fine lancio")), start);
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());
        controller.addBall();
        assertEquals(2, controller.getBalls().size());
        controller.launchBalls(0, 1);
        Thread.sleep(40);
        assertFalse(controller.areBallsStationary());
        Thread.sleep(60);
        assertEquals(1,controller.getBalls().stream().filter(Ball::isStationary).count());
        assertFalse(controller.areBallsStationary());
        Thread.sleep(40);
        assertTrue(controller.areBallsStationary());

    }
}
