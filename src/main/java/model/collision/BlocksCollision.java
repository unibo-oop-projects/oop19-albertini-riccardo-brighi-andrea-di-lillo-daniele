package model.collision;

import element.Point2D;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Shape;
import javafx.util.Pair;
import model.ball.Ball;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class BlocksCollision {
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
                    System.out.println("eiiiiiiiiiiiiiiiiiii" + intersect.getBoundsInLocal().getHeight());
                    System.out.println(intersect.getBoundsInLocal());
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
            checkSpecificCollision(blockWithCollision.get());
            List<Shape> tmpBlockList = new ArrayList<>();
            tmpBlockList.add(blockWithCollision.get().getKey());
            return Optional.of(new CollisionDetectedImpl(tmpBlockList, ball.getDirection(), correctPosition));
        } else {
            System.out.println("No Collisions");
            return Optional.empty();
        }
    }

    //the first is the block, the second is th intersection
    private void checkSpecificCollision(final Pair<Shape, Shape> coll) {
        final var gino = coll.getValue().getBoundsInLocal();
        final double THRESHOLD = .0001;
        if (Math.abs(gino.getCenterX() - currBall.getCenterX()) < THRESHOLD) {
            //collisione su asse y
            System.out.println("Collisione asse Y");
        } else if (Math.abs(gino.getCenterY() - currBall.getCenterY()) < THRESHOLD) {
            //collisione sull'asse x
            System.out.println("Collisione asse X");
        } else {
            System.out.println("Collisione angolo");
        }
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
