package model.collision;

import javafx.scene.shape.Shape;
import model.ball.Ball;
import model.block.Block;
import element2d.Point2D;
import element2d.Point2DImpl;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.util.Pair;
import model.block.BlockImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Class that implement the Collision
 */
public class CollisionImpl implements Collision {
    protected Map<Pair<Integer, Integer>, Block> blocks;
    protected double top, left, bottom, right;

    //TODO Fix variable
    protected ArrayList<Rectangle> nodes;
    protected Circle currBall;
    protected List<Block> blocksList;

    /**
     *Default empty Constructor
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
     * Constructor of CollisionImpl with 2 point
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
     *
     *  Constructor of CollisionImpl with the 4 different location (top, left, bottom, right)
     */
    public CollisionImpl(final Map<Pair<Integer, Integer>, Block> blocks,
                         final double top, final double left, final double bottom, final double right){
        this.blocks = blocks;
        this.top = top;
        this.left = left;
        this.bottom = bottom;
        this.right = right;
    }

    /**
     *
     * @param blocksList all the current blocks
     * @param top the current position of top of the filed
     * @param left the current position of left of the filed
     * @param bottom the current position of bottom of the filed
     * @param right the current position of right of the filed
     *
     * Constructor of CollisionImpl with List<Block> and the 4 different location (top, left, bottom, right)
     */
    public CollisionImpl(final List<Block> blocksList,
                         final double top, final double left, final double bottom, final double right){
        this.blocksList = blocksList;
        this.top = top;
        this.left = left;
        this.bottom = bottom;
        this.right = right;
        convertBlockToJavaFXRectangle(blocksList);
    }

    //Method to help me to Convert List of Block into List of Rectangle with lambda
    private void convertBlockToJavaFXRectangle(List<Block> blocks){
        nodes = new ArrayList<>();
        blocks.forEach(a->nodes.add(new Rectangle(a.getPosx()*a.getBlockSize(),
                this.top - a.getPosy()*a.getBlockSize(),
                a.getBlockSize(), a.getBlockSize())));
    }

    @Override
    public void updateBlocks(final Map<Pair<Integer, Integer>, Block> blocks){
        this.blocks = blocks;
    }

    @Override
    public void updateBlocks(List<Block> blocks) {
        this.blocksList = blocks;
        convertBlockToJavaFXRectangle(blocks);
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
            //TODO remove comment but fix tests
            currBall = new Circle(ball.getPosition().getX(), ball.getPosition().getY(), ball.getRadius());
            var tmp = checkShapeIntersection();
            if(tmp.isPresent()){
                System.out.println("Collision");
                var tmpBlockList = new ArrayList<Block>();
                tmpBlockList.add(new BlockImpl(((int) tmp.get().getX()), (int) tmp.get().getY()));
                return Optional.of(new CollisionDetectedImpl(tmpBlockList, ball.getDirection(), correctPosition));
            }
            else{
                System.out.println("No Collisions");
                return Optional.empty();
            }
        }
        else{
            BordersCollision bordersCollision = new BordersCollision(new Point2DImpl(left, top), new Point2DImpl(right, bottom));
            //reallocate the ball
            correctPosition = bordersCollision.relocateBall(ball);
            //calculate the new direction
            return bordersCollision.collisionWithBorders(ball, correctPosition);
        }
    }

    //temporary method to check in a ball intersect with a Rectangle
    private Optional<Rectangle> checkShapeIntersection() {
        if(nodes == null || nodes.isEmpty()){
            return Optional.empty();
        }
        for (Rectangle static_bloc : nodes) {
            if (static_bloc != null) {
                Shape intersect = Shape.intersect(currBall, static_bloc);
                if (intersect.getBoundsInLocal().getWidth() != -1) {
                    System.out.println("eiiiiiiiiiiiiiiiiiii" + intersect.getBoundsInLocal().getHeight());
                    return Optional.of(static_bloc);
                }
            }
        }
        System.out.println("No collisioni");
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
}
