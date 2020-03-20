package Model.Collision;

import Model.Ball.Ball;
import java.util.Optional;

public interface Collision {
    Optional<CollisionDetected> checkCollision(Ball ball);
}
