package testball;

import controller.ballscontroller.BallsControllerBuilder;
import controller.ballscontroller.BallsControllerBuilderImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestBallsControllerBuilder {

    @Test
    void testError() {
        BallsControllerBuilder builder = new BallsControllerBuilderImpl();
        assertThrows(IllegalArgumentException.class, () -> builder.addPause(null));
        assertThrows(IllegalArgumentException.class, () -> builder.addEndLaunchObserver(null));
        assertThrows(IllegalStateException.class, builder::build);
        assertThrows(IllegalArgumentException.class, () -> builder.addBallsBuilder(null));
        assertThrows(IllegalArgumentException.class, () -> builder.addInitialBalls(-1));
        assertThrows(IllegalArgumentException.class, () -> builder.addNumberOfStepBetweenBalls(-1));
        assertThrows(IllegalArgumentException.class, () -> builder.addStartPosition(null));
        assertThrows(IllegalArgumentException.class, () -> builder.addType(null));
        assertThrows(IllegalArgumentException.class, () -> builder.addTime(null));
    }

    @Test
    void testErrorAfterType() {
        BallsControllerBuilder builder = new BallsControllerBuilderImpl()
                .addType(BallsControllerBuilder.Type.SINGLE_THREAD);
        assertThrows(IllegalArgumentException.class, () -> builder.addPause(null));
        assertThrows(IllegalArgumentException.class, () -> builder.addTime(null));
    }
}
