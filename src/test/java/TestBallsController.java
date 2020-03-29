import controller.ballscontroller.BallsController;
import controller.ballscontroller.BallsControllerFactory;
import controller.ballscontroller.BallsControllerFactoryImpl;
import element2d.Elements;
import element2d.Point2D;
import element2d.Point2DImpl;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class TestBallsController {

    private BallsControllerFactory factory = new BallsControllerFactoryImpl();
    private Point2D start = Elements.ORIGIN;


    @Test
    void TestFactory() throws InterruptedException {
        BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
            arg.setDestination(new Point2DImpl(0, 100));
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
        assertEquals(1, controller.getBalls().stream().filter(Ball::isStationary).count());
        assertFalse(controller.areBallsStationary());
        Thread.sleep(40);
        assertTrue(controller.areBallsStationary());

    }

    @Test
    void TestPause() throws InterruptedException {
        BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
            arg.setDestination(new Point2DImpl(0, 100));
        });
        BallsController controller = factory.standardBallsController(ballBuilder, Set.of((source, arg) -> System.out.println("fine lancio")), start);
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());
        controller.addBall();
        assertEquals(2, controller.getBalls().size());

        controller.launchBalls(0, 1);
        Thread.sleep(40);
        assertFalse(controller.areBallsStationary());

        controller.pause();
        Thread.sleep(40);
        assertTrue(controller.isPaused());
        controller.restart();

        Thread.sleep(60);
        assertEquals(1, controller.getBalls().stream().filter(Ball::isStationary).count());
        assertFalse(controller.areBallsStationary());
        Thread.sleep(40);
        assertTrue(controller.areBallsStationary());

    }

    @Test
    void TestBallsControllerTwice() throws InterruptedException {
        BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
            arg.setDestination(new Point2DImpl(0, 100));
        });
        BallsController controller = factory.standardBallsController(ballBuilder, Set.of((source, arg) -> System.out.println("fine lancio")), start);
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());

        controller.launchBalls(0, 1);
        Thread.sleep(110);
        assertTrue(controller.areBallsStationary());
        controller.getBalls().forEach(i->i.setDestination(new Point2DImpl(0, 200)));
        controller.launchBalls(0, 200);
        Thread.sleep(110);
        assertTrue(controller.areBallsStationary());

    }
}
