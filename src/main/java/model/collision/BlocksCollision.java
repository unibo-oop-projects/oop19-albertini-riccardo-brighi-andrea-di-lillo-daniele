package model.collision;

import element.Point2D;
import element.Point2DImpl;
import element.Vector2D;
import element.Vector2DImpl;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.util.Pair;
import model.ball.Ball;
import java.util.ArrayList;
import java.util.Collections;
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
        } else {
            nodes = Collections.emptyList();
        }
    }

    private void setCurrBall(final Ball ball, final Point2D correctPosition) {
        currBall = new Circle(correctPosition.getX(), correctPosition.getY(), ball.getRadius());
    }

    /**
     * Method to check more shape intersection.
     *
     * @return an optional pair of the block hit and the intersection with the ball and all list of hit blocks
     */
    private Optional<Pair<Optional<Pair<Shape, Shape>>, List<Shape>>> checkShapeIntersection() {
        if (nodes == null || nodes.isEmpty()) {
            return Optional.empty();
        }
        Pair<Optional<Pair<Shape, Shape>>, List<Shape>> allCollisionWithExplicitFirst = new Pair<>(Optional.empty(),
                new ArrayList<>());
        boolean isFirst = true;
        for (final Shape staticBloc : nodes) {
            if (staticBloc != null) {
                final Shape intersect = Shape.intersect(currBall, staticBloc);
                if (intersect.getBoundsInLocal().getWidth() != -1) {
                    if (isFirst && staticBloc instanceof Rectangle) {
                        isFirst = false;
                        allCollisionWithExplicitFirst = new Pair<>(Optional.of(new Pair<>(staticBloc, intersect)),
                                allCollisionWithExplicitFirst.getValue());
                    }
                    allCollisionWithExplicitFirst.getValue().add(staticBloc);
                }
            }
        }
        if (isFirst) {
            return Optional.empty();
        } else {
            return Optional.of(allCollisionWithExplicitFirst);
        }
    }

    /**
     * Method to check if there is any collision with block.
     *
     * @param ball current ball
     * @param correctPosition correct position of ball
     * @return empty if there isn't any collision or Optional<CollisionDetectedImpl> if there is one
     */
    protected synchronized Optional<CollisionDetectedImpl> checkCollisionWithBlocks(final Ball ball,
                                                                        final Point2D correctPosition) {
        this.setCurrBall(ball, correctPosition);
        if (checkPresentNearShapes()) {
            final var blockWithCollision = checkShapeIntersection();
            if (blockWithCollision.isPresent()) {
                //checkShapeIntersection();
                System.out.println("Collision!!!");
                if (blockWithCollision.get().getKey().isPresent()) {
                    var penetration = getPenetration(blockWithCollision.get().getKey().get().getValue());
                    return Optional.of(new CollisionDetectedImpl(blockWithCollision.get().getValue(),
                            getNewDirectionOfBall(penetration, ball), getNewPositionOfBall(penetration, ball)));
                } else {
                    return Optional.of(new CollisionDetectedImpl(blockWithCollision.get().getValue()));
                }
            } else {
                return Optional.empty();
            }
        } else {
            return Optional.empty();
        }
    }

    //method to boost performance
    private boolean checkPresentNearShapes() {
        return true;
    }

    //the first is the block, the second is th intersection
    private Vector2D getPenetration(final Shape intersection) {
        final var gino = intersection.getBoundsInLocal();
        if (Math.abs(gino.getCenterX() - currBall.getCenterX()) < THRESHOLD) {
            System.out.println("Collisione asse Y");
            System.out.println("eiiiiiiiiii sono dentro di " + gino.getHeight() + " rispetto Y");
            return new Vector2DImpl(0, gino.getHeight());
        } else if (Math.abs(gino.getCenterY() - currBall.getCenterY()) < THRESHOLD) {
            System.out.println("Collisione asse X");
            System.out.println("eiiiiiiiiii sono dentro di " + gino.getWidth() + " rispetto X");
            return new Vector2DImpl(gino.getWidth(), 0);
        }
        System.out.println("Collisione angolo");
        System.out.println("eiiiiiiiiii sono dentro di " + gino.getWidth() + " rispetto X e "  + gino.getHeight()
                + " rispetto Y");
        return new Vector2DImpl(gino.getWidth(), gino.getHeight());
    }

    //problem if the ball current position is change from correct position!! not at the moment
    private Point2D getNewPositionOfBall(final Vector2D penetration, final Ball ball) {
        Vector2D tmpPenetration = penetration;
        Vector2D dirBall = ball.getDirection();
        if (tmpPenetration.getXComponent() == 0) {
            if (tmpPenetration.getYComponent() == 0) {
                return ball.getPosition();
            }
            var tmpX = tmpPenetration.getYComponent() * dirBall.getXComponent() / dirBall.getYComponent();
            tmpPenetration = new Vector2DImpl(tmpX, tmpPenetration.getYComponent());
        } else if (tmpPenetration.getYComponent() == 0) {
            var tmpY = tmpPenetration.getXComponent() * dirBall.getYComponent() / dirBall.getXComponent();
            tmpPenetration =
                    new Vector2DImpl(tmpPenetration.getXComponent(), tmpY);
        }

        final var gino = tmpPenetration.getModulus() / ball.getDirection().getModulus();
        final var err = ball.getDirection().scalarMultiplication(-gino);
        return new Point2DImpl(currBall.getCenterX() + err.getXComponent(),
                currBall.getCenterY() + err.getYComponent());
    }

    @Deprecated
    //problem if the ball current position is change from correct position!! not at the moment
    private Point2D oldGetNewPositionOfBall(final Vector2D penetration, final Ball ball) {
        Vector2D tmpPenetration = penetration;
        /*if (ball.getDirection().getXComponent() == 0) {
            if (ball.getDirection().getYComponent() == 0) {
                return null;
            } else {
                tmpPenetration = new Vector2DImpl(penetration.getYComponent(), penetration.getYComponent());
            }
        } else if (ball.getDirection().getYComponent() == 0) {
            tmpPenetration = new Vector2DImpl(penetration.getXComponent(), penetration.getXComponent());
        }*/
        //TODO insert 1.2 temporary fix
        final var gino = tmpPenetration.scalarMultiplication(1.2).getModulus() / ball.getDirection().getModulus();
        final var err = ball.getDirection().scalarMultiplication(-gino);
        return new Point2DImpl(currBall.getCenterX() + err.getXComponent(),
                currBall.getCenterY() + err.getYComponent());
    }

    private Vector2D getNewDirectionOfBall(final Vector2D penetration, final Ball ball) {
        if (penetration.getXComponent() == 0) {
            //y
            return new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);
        }
        if (penetration.getYComponent() == 0) {
            //x
            return new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());
        }
        if (penetration.getXComponent() > penetration.getYComponent()) {
            //y
            return new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);
        }
        if (penetration.getXComponent() < penetration.getYComponent()) {
            //x
            return new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());
        }
        //angolo!!
        if (penetration.getXComponent() == penetration.getYComponent()) {
            return ball.getDirection().scalarMultiplication(-1);
        }
        return null;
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
