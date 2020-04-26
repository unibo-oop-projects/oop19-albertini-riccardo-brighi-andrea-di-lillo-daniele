package controller.mainController;

import element.Point2D;
import element.Vector2D;
import javafx.scene.shape.Shape;
import model.ball.Ball;
import model.block.*;
import utility.BallColor;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface MainController {
    /**
     *
     * @return true if its time to launch
     */
    boolean isLaunchPossible(); //metodo privato

    /**
     *
     * @param blocks hitted blocks to be notified
     */
    void notifyHittedBlocks(List<Shape> blocks);

    /**
     *
     * @return boolean value true if game is finisched, false on the other way
     */
    boolean isGameFinished();

    /**
     *
     * @return the current score
     */
    int getScore();

    /**
     * add one score unity to the current score
     */
    void incrementScore();

    /**
     *
     * @param money money to be added
     */
    void addMoney(int money) throws IOException;
    /**
     * add one score unity to the current score
     */
    void addBall();

    /**
     *
     * @param x x component of the launch position
     * @param y y component of the launch position
     */
    void setPositionLaunch(Vector2D vector);

    /**
     *
     * @param colIndex column index
     * @return the column with index specified
     */
    List<Block> getColumnOfBlocks(int colIndex);

    /**
     *
     * @param rowIndex row index
     * @return the row with index specified
     */
    List<Block> getRowOfBlocks(int rowIndex);

    /**
     *
     * @return the balls list
     */
    Set<Ball> getBalls();

    /**
     *
     * @return the blocks list
     */
    List<Shape> getBlocks();

    /**
     *
     * @return Point2D that represent the start point of the launch
     * to draw trajectory and perform launch calculating launch vector
     */
    Optional<Point2D> getStartPosition();

    void gameOver();

    void allBallsBackToHome() throws IOException;

    void pauseGame();

    void restartGame();

    int getPlayerBestScore() throws IOException;

    boolean isPaused();

    BallColor getColor();

    int getRadius();

    Optional<Point2D> getBallsStartPosition();

}
