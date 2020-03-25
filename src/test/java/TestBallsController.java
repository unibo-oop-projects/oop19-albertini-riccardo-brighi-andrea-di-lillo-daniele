import Model.Ball.*;
import controllers.Ball.*;
import elements2D.Elements2D;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class TestBallsController {

    private BallsControllerFactory factory = new BallsControllerFactoryImpl();
    private Point2D start = Elements2D.ORIGIN;
    private final Integer lock = 0;


    @Test
    void TestFactory() throws InterruptedException {
        BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
            arg.setDestination(new Point2DImpl(0, 100));
        });
        BallsController controller = factory.standardBallsController(ballBuilder, Set.of((source, arg) -> System.out.println("fine lancio")), start, lock);
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());
        controller.addBall();
        assertEquals(2, controller.getBalls().size());
        controller.launchBalls(0, 1);
        Thread.sleep(40);
        assertFalse(controller.areBallsStationary());
        Thread.sleep(60);
        synchronized (lock) {
            assertEquals(1, controller.getBalls().stream().filter(Ball::isStationary).count());
        }
        assertFalse(controller.areBallsStationary());
        Thread.sleep(40);
        assertTrue(controller.areBallsStationary());

    }
}
