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
     * @return the current score
     */
    int getScore();

    /**
     * add one score unity to the current score
     */
    void incrementScore();

    /**
     *
     * money money to be added
     */
    void incrementMoney();

    /**
     * add one score unity to the current score
     */
    void addBall();

    /**
     *
     * @param vector vector of the launch position
     */
    void setPositionLaunch(Vector2D vector);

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

    int getEarnedMoney();

    void gameOver();

    void allBallsBackToHome() throws IOException;

    void pauseGame();

    void restartGame();

    int getPlayerBestScore() throws IOException;

    boolean isPaused();

    BallColor getColor();

    int getRadius();

    Optional<Point2D> getBallsStartPosition() throws IOException;

    double getMinusAngleDegrees();

}
