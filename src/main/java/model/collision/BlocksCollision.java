package model.collision;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;
import javafx.util.Pair;
import model.ball.Ball;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class BlocksCollision {
    private static final double THRESHOLD = .0001;

    private List<Shape> nodes;
    private Circle currBall;

    /**
     * Constructor of Blocks collision.
     *
     * @param blocks all current blocks
     */
    protected BlocksCollision(final List<Shape> blocks) {
        this.updateBlocks(blocks);
    }

    /**
     * Method to update all current Blocks.
     *
     * @param blocks all new current blocks
     */
    protected void updateBlocks(final List<Shape> blocks) {
        if (blocks != null) {
            nodes = new ArrayList<>(blocks);
        }
    }

    private void setCurrBall(final Ball ball, final Point2D correctPosition) {
        currBall = new Circle(correctPosition.getX(), correctPosition.getY(), ball.getRadius());
    }

    /**
     * Method to check more shape intersection.
     *
     * @return an optional pair of the block hit and the intersection with the ball
     */
    private Optional<Pair<Shape, Shape>> checkShapeIntersection() {
        if (nodes == null || nodes.isEmpty()) {
            return Optional.empty();
        }
        for (final Shape staticBloc : nodes) {
            if (staticBloc != null) {
                final Shape intersect = Shape.intersect(currBall, staticBloc);
                if (intersect.getBoundsInLocal().getWidth() != -1) {
                    return Optional.of(new Pair<>(staticBloc, intersect));
                    //return only one block, change if are more than one at the same time
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Method to check if there is any collision with block.
     *
     * @param ball current ball
     * @param correctPosition correct position of ball
     * @return empty if there isn't any collision or Optional<CollisionDetectedImpl> if there is one
     */
    protected Optional<CollisionDetectedImpl> checkCollisionWithBlocks(final Ball ball, final Point2D correctPosition) {
        this.setCurrBall(ball, correctPosition);
        final var blockWithCollision = checkShapeIntersection();
        if (blockWithCollision.isPresent()) {
            System.out.println("Collision!!!");
            //check from were
            var penetration = getPenetration(blockWithCollision.get().getValue());
            List<Shape> tmpBlockList = new ArrayList<>();
            tmpBlockList.add(blockWithCollision.get().getKey());
            return Optional.of(new CollisionDetectedImpl(tmpBlockList, getNewDirectionOfBall(penetration, ball),
                    getNewPositionOfBall(penetration, ball)));
        } else {
            System.out.println("No Collisions");
            return Optional.empty();
        }
    }

    //the first is the block, the second is th intersection
    private Point2D getPenetration(final Shape intersection) {
        final var gino = intersection.getBoundsInLocal();
        if (Math.abs(gino.getCenterX() - currBall.getCenterX()) < THRESHOLD) {
            System.out.println("Collisione asse Y");
            System.out.println("eiiiiiiiiii sono dentro di " + gino.getHeight() + " rispetto Y");
            return new Point2DImpl(0, gino.getHeight());
        } else if (Math.abs(gino.getCenterY() - currBall.getCenterY()) < THRESHOLD) {
            System.out.println("Collisione asse X");
            System.out.println("eiiiiiiiiii sono dentro di " + gino.getWidth() + " rispetto X");
            return new Point2DImpl(gino.getWidth(), 0);
        }
        //TODO doesn't work!!
        System.out.println("Collisione angolo");
        return new Point2DImpl(-1, -1);
    }

    //problem if the ball current position is change from correct position!! not at the moment
    //TODO doesn't work!!
    private Point2D getNewPositionOfBall(final Point2D penetration, final Ball ball) {
        var tmp = new Point2DImpl(ball.getDirection().getXComponent() >= 0
                ? ball.getDirection().getXComponent() - penetration.getX()
                : ball.getDirection().getXComponent() + penetration.getX(), ball.getDirection().getYComponent() >= 0
                ? ball.getDirection().getYComponent() - penetration.getY()
                : ball.getDirection().getYComponent() + penetration.getY());
        return new Point2DImpl(ball.getPosition().getX() + tmp.getX(), ball.getPosition().getY() + tmp.getY());
    }

    private Vector2D getNewDirectionOfBall(final Point2D penetration, final Ball ball) {
        if (penetration.getX() == 0) {
            //y
            return new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);
        } else if (penetration.getY() == 0) {
            //x
            return new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());
        }
        //angolo!!
        //TODO doesn't work!!
        return new Vector2DImpl(0, 0);
    }

    protected Optional<CollisionDetectedImpl> collisionWithBlocks(final Ball ball) {
        //TODO collisionWithBlocks

        //blocks.get(new Pair<>(0,0)).
        return Optional.empty();
    }

    protected Optional<CollisionDetectedImpl> collisionWithBlocksNormal(final Ball ball) {
        //TODO collisionWithBlocksNormal
        return Optional.empty();
    }

    protected Optional<CollisionDetectedImpl> collisionWithBlocksBonus(final Ball ball) {
        //TODO collisionWithBlocksBonus
        return Optional.empty();
    }
}
