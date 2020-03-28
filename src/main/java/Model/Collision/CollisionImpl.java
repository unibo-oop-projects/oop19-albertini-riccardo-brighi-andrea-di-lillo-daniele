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
    protected Map<Pair<Integer, Integer>, Block> blocks;
    protected double top, left, bottom, right;
    BordersCollision bordersCollision;

    /**
     *Default Constructor empty
     */
    public CollisionImpl() {
        this(null, new Point2DImpl(0,0) , new Point2DImpl(0,0) );
    }

    /**
     *
     * @param blocks all the current blocks
     * @param topLeftField the current top left position of the field
     * @param bottomRightField the current bottom right position of the field
     *
     * Constructor of CollisionImpl
     */
    public CollisionImpl(final Map<Pair<Integer, Integer>, Block> blocks,
                         final Point2D topLeftField, final Point2D bottomRightField){
        this(blocks, topLeftField.getY(), topLeftField.getX(), bottomRightField.getY(), bottomRightField.getX());
    }

    /**
     *
     * @param blocks all the current blocks
     * @param top the current position of top of the filed
     * @param left the current position of left of the filed
     * @param bottom the current position of bottom of the filed
     * @param right the current position of right of the filed
     */
    public CollisionImpl(final Map<Pair<Integer, Integer>, Block> blocks,
                         final double top, final double left, final double bottom, final double right){
        this.blocks = blocks;
        this.top = top;
        this.left = left;
        this.bottom = bottom;
        this.right = right;
    }

    @Override
    public void updateBlocks(final Map<Pair<Integer, Integer>, Block> blocks){
        this.blocks = blocks;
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
            bordersCollision = new BordersCollision(new Point2DImpl(left,top) , new Point2DImpl(right,bottom));
            //reallocate the ball
            correctPosition = bordersCollision.relocateBall(ball);
            //calculate the new direction
            return bordersCollision.collisionWithBorders(ball, correctPosition);
        }

        //TODO  check block collision

        return Optional.empty();
    }

    private boolean checkBallInField(final Ball ball){
        return(!(checkBallOutYComponent(ball) || checkBallOutXComponent(ball)));
    }

    protected boolean checkBallOutYComponent(final Ball ball){
        return(ball.getPosition().getY() - ball.getRadius() <= bottom ||
                ball.getPosition().getY() + ball.getRadius() >= top);
    }

    protected boolean checkBallOutXComponent(final Ball ball){
        return (ball.getPosition().getX() - ball.getRadius() <= left ||
                ball.getPosition().getX() + ball.getRadius() >= right);
    }

    //calculate X axis and fix y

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
