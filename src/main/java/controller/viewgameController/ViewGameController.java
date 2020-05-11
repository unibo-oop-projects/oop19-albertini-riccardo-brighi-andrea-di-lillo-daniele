package controller.viewgameController;

import element.Point2D;
import javafx.scene.shape.Shape;
import javafx.util.Pair;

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
     * @param blockList all block hitted (normal and bonus)
     * @param amount amount of hit
     * when ball hit a normal block
     */
    void blockHit(List<Shape> blockList, int amount);

}
