package Model.Collision;

import Model.Ball.Ball;
import java.util.Optional;

public class CollisionImpl implements Collision {

    @Override
    public Optional<CollisionDetected> checkCollision(Ball ball) {
        return Optional.empty();
    }
}
