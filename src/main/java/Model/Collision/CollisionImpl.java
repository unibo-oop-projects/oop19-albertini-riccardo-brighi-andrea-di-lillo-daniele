package Model.Collision;

import Model.Ball.Ball;
import Model.Block.Block;
import elements2D.Point2D;
import elements2D.Point2DImpl;
import elements2D.Vector2D;
import elements2D.Vector2DImpl;
import javafx.util.Pair;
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
    public Optional<CollisionDetected> checkCollision(final Ball ball) {

        if(ball.getSpeed() == 0) {
            return Optional.empty();
        }

        //attualmente controllo solo se fuori dai bordi
        if(checkBallInField(ball)){
            return Optional.empty();
        }

        //riposiziona pallina
        Point2D correctPosition = relocateBall(ball);

        if(ball.getPosition().getY() - ball.getRadius() <= bottom){
            return this.collisionWithBottomBorder(ball);
        }

        if(ball.getPosition().getY() >= top || ball.getPosition().getX() <= left ||  ball.getPosition().getX() >= right){
            return this.collisionWithBorders(ball);
        }

        //TODO

        return Optional.empty();
    }

    private boolean checkBallInField(final Ball ball){
        double radius = ball.getRadius();
        if(ball.getPosition().getY() - radius > bottom && ball.getPosition().getY() + radius < top &&
                ball.getPosition().getX() - radius > left && ball.getPosition().getX() + radius > right){
            return true;
        }
        else{
            return false;
        }
    }

    private Point2D relocateBall(final Ball ball){
        return null;
    }

    private Optional<CollisionDetected> collisionWithBottomBorder(final Ball ball){
        double newX = getCorrectPosition(bottom ,ball.getPosition().getY() , ball.getRadius(),
                ball.getDirection().getRadiansAngle(), ball.getPosition().getX(), ball.getDirection().getXComponent());
        Point2D newPosition = new Point2DImpl(newX,bottom + ball.getRadius());
        return Optional.of(new CollisionDetected(Optional.empty(), Optional.empty(), Optional.of(newPosition)));
    }

    private Optional<CollisionDetected> collisionWithBorders(final Ball ball){
        Vector2D newDirection;
        Point2D newPosition;
        if(ball.getPosition().getY() >= top){
            newDirection = new Vector2DImpl(ball.getDirection().getXComponent(), ball.getDirection().getYComponent() * -1);

            double newX = getCorrectPosition(top ,ball.getPosition().getY() , ball.getRadius(),
                    ball.getDirection().getRadiansAngle(), ball.getPosition().getX(), ball.getDirection().getXComponent());
            newPosition = new Point2DImpl(newX, top - ball.getRadius());
        }
        else{
            newDirection = new Vector2DImpl(ball.getDirection().getXComponent() * -1, ball.getDirection().getYComponent());

            if(ball.getPosition().getX() <= left) {
                //sx
                double newY = getCorrectPosition(left ,ball.getPosition().getX() , ball.getRadius(),
                        ball.getDirection().getRadiansAngle(), ball.getPosition().getY(), ball.getDirection().getYComponent());
                newPosition = new Point2DImpl(left + ball.getRadius(), newY);
            }
            else{
                //dx
                double newY = getCorrectPosition(right ,ball.getPosition().getX() , ball.getRadius(),
                        ball.getDirection().getRadiansAngle(), ball.getPosition().getY(), ball.getDirection().getYComponent());
                newPosition = new Point2DImpl(right - ball.getRadius(), newY);
            }
        }
        return Optional.of(new CollisionDetected(Optional.empty(), Optional.of(newDirection), Optional.of(newPosition)));
    }

    private double getCorrectPosition(final double from, final double to, final double radius, final double radiansAngle,
                                      final double currentPosition,  final double currentDirection){
        double x = getBadMovement(from, to, radius, radiansAngle);
        return (currentDirection >= 0) ? currentPosition - x : currentPosition + x;
    }

    private double getBadMovement(final double from, final double to, final double radius, final double radiansAngle){
        return getDistancePlusRadius(from, to, radius) * tan(Math.PI/2 - Math.abs(radiansAngle));
    }

    private double getDistancePlusRadius(final double from, final double to, final double radius){
        return (Math.abs(from - to) + radius);
    }

    private Optional<CollisionDetected> collisionWithBlocks(final Ball ball){
        //TODO
        return Optional.empty();
    }

    private Optional<CollisionDetected> collisionWithBlocksNormal(final Ball ball){
        //TODO
        return Optional.empty();
    }

    private Optional<CollisionDetected> collisionWithBlocksBonus(final Ball ball){
        //TODO
        return Optional.empty();
    }
}
