package testball;

import controller.ballscontroller.BallsController;
import controller.ballscontroller.BallsControllerBuilder;
import controller.ballscontroller.BallsControllerBuilderImpl;
import element.Elements;
import element.Point2D;
import element.Point2DImpl;
import model.ball.Ball;
import model.ball.BallBuilder;
import model.ball.BallBuilderImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestBallsController {

    private final Point2D start = Elements.ORIGIN;
    private final int delta = 5;


    @Test
    void testBallsController() throws InterruptedException {
        final int max = 100;
        final int interval = 20;
        final BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
        });
        final BallsController controller = new BallsControllerBuilderImpl()
                .addBallsBuilder(ballBuilder)
                .addEndLaunchObserver((source, arg) -> System.out.println("fine lancio"))
                .addStartPosition(start)
                .addType(BallsControllerBuilder.Type.SINGLE_THREAD)
                .addTime(BallsControllerBuilder.Time.ABSTRACT_TIME)
                .addPause(BallsControllerBuilder.Pause.PAUSE)
                .addTimeInterval(interval)
                .addNumberOfStepBetweenBalls(2)
                .build();
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());
        controller.addBall();
        assertEquals(2, controller.getBalls().size());

        controller.getBalls().forEach(i -> i.setDestination(new Point2DImpl(0, max)));
        controller.launchBalls(0, 1);
        Thread.sleep(2 * interval + delta);
        assertFalse(controller.areBallsStationary());
        Thread.sleep(3 * interval + delta);
        assertEquals(1, controller.getBalls().stream().filter(Ball::isStationary).count());
        assertFalse(controller.areBallsStationary());
        Thread.sleep(2 * interval + 2 * delta);
        assertTrue(controller.areBallsStationary());

    }

    @Test
    void testPause() throws InterruptedException {
        final int max = 100;
        final int interval = 20;
        final BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
        });
        final BallsController controller = new BallsControllerBuilderImpl()
                .addBallsBuilder(ballBuilder)
                .addEndLaunchObserver((source, arg) -> System.out.println("fine lancio"))
                .addStartPosition(start)
                .addType(BallsControllerBuilder.Type.SINGLE_THREAD)
                .addTime(BallsControllerBuilder.Time.ABSTRACT_TIME)
                .addPause(BallsControllerBuilder.Pause.PAUSE)
                .addTimeInterval(interval)
                .addNumberOfStepBetweenBalls(2)
                .build();
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());
        controller.addBall();
        assertEquals(2, controller.getBalls().size());

        controller.getBalls().forEach(i -> i.setDestination(new Point2DImpl(0, max)));
        controller.launchBalls(0, 1);
        Thread.sleep(2 * interval + delta);
        assertFalse(controller.areBallsStationary());

        controller.pause();
        Thread.sleep(2 * interval + delta);
        assertTrue(controller.isPause());
        controller.restart();

        Thread.sleep(3 * interval + delta);
        assertEquals(1, controller.getBalls().stream().filter(Ball::isStationary).count());
        assertFalse(controller.areBallsStationary());
        Thread.sleep(2 * interval + 2 * delta);
        assertTrue(controller.areBallsStationary());

    }

    @Test
    void testBallsControllerTwice() throws InterruptedException {
        final int max = 100;
        final int interval = 20;
        final BallBuilder ballBuilder = new BallBuilderImpl().addMovementObserver((source, arg) -> {
            System.out.println("movement");
        });
        final BallsController controller = new BallsControllerBuilderImpl()
                .addBallsBuilder(ballBuilder)
                .addEndLaunchObserver((source, arg) -> System.out.println("fine lancio"))
                .addStartPosition(start)
                .addType(BallsControllerBuilder.Type.SINGLE_THREAD)
                .addTime(BallsControllerBuilder.Time.ABSTRACT_TIME)
                .addPause(BallsControllerBuilder.Pause.PAUSE)
                .addTimeInterval(interval)
                .addNumberOfStepBetweenBalls(2)
                .build();
        assertTrue(controller.areBallsStationary());
        assertEquals(1, controller.getBalls().size());
        controller.getBalls().forEach(i -> i.setDestination(new Point2DImpl(0, max)));

        controller.launchBalls(0, 1);
        Thread.sleep(max + interval + delta);
        assertTrue(controller.areBallsStationary());
        controller.getBalls().forEach(i -> i.setDestination(new Point2DImpl(0, 2 * max)));
        controller.launchBalls(0, 2 * max);
        Thread.sleep(max + interval + 2 * delta);
        assertTrue(controller.areBallsStationary());
    }
}
