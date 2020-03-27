package Model.Collision;

import Model.Ball.Ball;
import Model.Block.Block;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2D;
import elements2D.Vector2DImpl;
import javafx.util.Pair;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import static java.lang.Math.tan;

/**
 * Class that implement the Collision
 */
public class CollisionImpl implements Collision {
    private Map<Pair<Integer, Integer>, Block> blocks;
    private double top, left, bottom, right;

    /**
     *Default Constructor empty
     */
    public CollisionImpl() {
        this(null, new Point2DImpl(0,0) , new Point2DImpl(0,0) );
    }

    /**
     *
     * @param _blocks all the current blocks
     * @param _topLeftField the current top left position of the field
     * @param _bottomRightField the current bottom right position of the field
     *
     * Constructor of CollisionImpl
     */
    public CollisionImpl(final Map<Pair<Integer, Integer>, Block> _blocks,
                         final Point2D _topLeftField, final Point2D _bottomRightField){
        blocks = _blocks;
        top = _topLeftField.getY();
        left = _topLeftField.getX();
        bottom = _bottomRightField.getY();
        right = _bottomRightField.getX();
    }

    /**
     *
     * @param _blocks all the current blocks
     * @param _top the current position of top of the filed
     * @param _left the current position of left of the filed
     * @param _bottom the current position of bottom of the filed
     * @param _right the current position of right of the filed
     */
    public CollisionImpl(final Map<Pair<Integer, Integer>, Block> _blocks,
                         final double _top, final double _left, final double _bottom, final double _right){
        blocks = _blocks;
        top = _top;
        left = _left;
        bottom = _bottom;
        right = _right;
    }

    @Override
    public void updateBlocks(final Map<Pair<Integer, Integer>, Block> _blocks){
        blocks = _blocks;
    }

    @Override
    public Optional<CollisionDetectedImpl> checkCollision(final Ball ball) {

        if(ball.getSpeed() == 0) {
            return Optional.empty();
        }

        Point2D correctPosition = ball.getPosition();

        //at the moment i check only if the ball is out of field
        if(checkBallInField(ball)){
            //check collision with blocks

        }
        else{
            //reallocate the ball
            correctPosition = relocateBall(ball);
            //calculate the new direction
            return this.collisionWithBorders(ball, correctPosition);
        }

        //TODO  check block collision

        return Optional.empty();
    }

    public Optional<Triple<Optional<List<Block>>, Optional<Vector2D>, Optional<Point2D>>> checkCollision2(final Ball ball){
        Triple t = new ImmutableTriple(1, 2 , 3);

        return null;
    }

    private boolean checkBallInField(final Ball ball){
        return(!(checkBallOutYComponent(ball) || checkBallOutXComponent(ball)));
    }

    private boolean checkBallOutYComponent(final Ball ball){
        return(ball.getPosition().getY() - ball.getRadius() <= bottom ||
                ball.getPosition().getY() + ball.getRadius() >= top);
    }

    private boolean checkBallOutXComponent(final Ball ball){
        return (ball.getPosition().getX() - ball.getRadius() <= left ||
                ball.getPosition().getX() + ball.getRadius() >= right);
    }

    private Point2D relocateBall(final Ball ball){
        Point2D pos = ball.getPosition();
        //bottom top
        if(checkBallOutYComponent(ball)){
            if(ball.getPosition().getY() - ball.getRadius() < bottom){
                pos = changeXAxis(ball, bottom, bottom + ball.getRadius());
            }
            else if(ball.getPosition().getY() + ball.getRadius() > top){
                pos = changeXAxis(ball, top, top - ball.getRadius());
            }
        } else if(checkBallOutXComponent(ball)){ //sx dx
            if(ball.getPosition().getX() - ball.getRadius() < left){
                pos = changeYAxis(ball, left, left + ball.getRadius());
            }
            else if (ball.getPosition().getX() + ball.getRadius() > right){
                pos = changeYAxis(ball, right, right - ball.getRadius());
            }
        }
        return pos;
    }

    //calculate X axis and fix y
    private Point2D changeXAxis(final Ball ball, final double pos, final double newY){
        double newX = getCorrectPosition(pos ,ball.getPosition().getY() , ball.getRadius(), true,
                ball.getPosition().getX(), ball.getDirection());
        return new Point2DImpl(newX, newY);
    }

    //calculate y axis and fix x
    private Point2D changeYAxis(final Ball ball, final double pos, final double newX){
        double newY = getCorrectPosition(pos ,ball.getPosition().getX() , ball.getRadius(), false,
                ball.getPosition().getY(), ball.getDirection());
        return new Point2DImpl(newX, newY);
    }

    private double getCorrectPosition(final double from, final double to,
                                      final double radius, boolean xAxis,
                                      final double currentPosition,  final Vector2D currentDirection){
        double x = fixNanOrInfinityValue(getBadMovementWithoutAngle(from, to, radius, xAxis, currentDirection));
        //double x1 = getBadMovementWithAngle(from, to, radius, radiansAngle);
        return currentDirection.getYComponent() >= 0 ? currentPosition + x : currentPosition - x;
    }

    /**
     * calculate the distance with trigonometric, not good idea!!
     *
     * @deprecated use {@link #getDistancePlusRadius(double, double, double)} instead.
     */
    @Deprecated
    private double getBadMovementWithAngle(final double from, final double to, final double radius, final double radiansAngle){
        return getDistancePlusRadius(from, to, radius) * tan(Math.PI/2 - Math.abs(radiansAngle));
    }

    private double fixNanOrInfinityValue(final Double distance){
        if(distance.isNaN() || distance.isInfinite()){
            return 0;
        }
        return distance;
    }

    private double getBadMovementWithoutAngle(final double from, final double to, final double radius,
                                              final boolean x, final Vector2D direction){
        if(x){
            return getDistancePlusRadius(from, to, radius) * direction.getNormalizedVector().getYComponent() /
                    direction.getNormalizedVector().getXComponent();
        }
        else{
            return getDistancePlusRadius(from, to, radius) * direction.getNormalizedVector().getXComponent() /
                    direction.getNormalizedVector().getYComponent();
        }
    }

    private double getDistancePlusRadius(final double from, final double to, final double radius){
        return (Math.abs(from - to) - radius);
    }

    private Optional<CollisionDetectedImpl> collisionWithBorders(final Ball ball, final Point2D relocatedPosition){
        Vector2D newDirection = ball.getDirection();

        if(relocatedPosition.getY() - ball.getRadius() == bottom){
            return this.collisionWithBottomBorder(relocatedPosition);
        }

        if(relocatedPosition.getY() + ball.getRadius() == top){
            newDirection = new Vector2DImpl(newDirection.getXComponent(),
                                newDirection.getYComponent() * -1);
        }

        if(relocatedPosition.getX() - ball.getRadius() == left ||
                relocatedPosition.getX() + ball.getRadius() == right){
            newDirection = new Vector2DImpl(newDirection.getXComponent() * -1,
                                                        newDirection.getYComponent());
        }
        return Optional.of(new CollisionDetectedImpl(Optional.empty(), Optional.of(newDirection), Optional.of(relocatedPosition)));
    }

    private Optional<CollisionDetectedImpl> collisionWithBottomBorder(final Point2D newPosition){
        return Optional.of(new CollisionDetectedImpl(Optional.empty(), Optional.empty(), Optional.of(newPosition)));
    }

    private Optional<CollisionDetectedImpl> collisionWithBlocks(final Ball ball){
        //TODO collisionWithBlocks

        //blocks.get(new Pair<>(0,0)).
        return Optional.empty();
    }

    private Optional<CollisionDetectedImpl> collisionWithBlocksNormal(final Ball ball){
        //TODO collisionWithBlocksNormal
        return Optional.empty();
    }

    private Optional<CollisionDetectedImpl> collisionWithBlocksBonus(final Ball ball){
        //TODO collisionWithBlocksBonus
        return Optional.empty();
    }
}
