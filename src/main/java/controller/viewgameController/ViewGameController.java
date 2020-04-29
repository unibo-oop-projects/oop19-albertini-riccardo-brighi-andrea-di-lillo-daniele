package controller.viewgameController;

import element.Point2D;
import javafx.scene.shape.Shape;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public interface ViewGameController {

    /**
     * @return max number of block for each line
     */
    int getMaxBlockOnLine();

    /**
     * @return width of BorderPane called BlockPane
     */
    double getBlockPaneWidth();

    /**
     * @return list of block currently in game
     */
    List<Shape> getMyBlock();

    /**
     * @param point2DSet is set of x and y about every balls in game
     */
    void drawBalls(final Set<Point2D> point2DSet);

    /**
     * used to create a new line of blocks
     */
    void newLine() throws IOException;

    /**
     * @param block one block
     * @param amount how much decrise
     * when ball hit a normal block
     */
    void normalBlockHit(Shape block, int amount);

    /**
     * @param specialBlock one special block
     * @param type what type of special block is (+ ball, Vertical, horizontal ecc)
     * when ball hit a special block
     */
    void specialBlockHit(Shape specialBlock, String type);

}
