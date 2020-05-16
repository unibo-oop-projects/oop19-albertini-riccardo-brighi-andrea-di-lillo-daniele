package model.player;
import javafx.util.Pair;
import model.ball.Ball;
import utility.BallColor;
import view.ball.BallViewFactory;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

public interface Player extends Serializable{

    /**
     *
     * @return the current ball selected by the user
     */
    Pair<Integer, Integer> getCurrentBall();

    /**
     *
     * @return return the list of the unlocked colors
     */
    Set<BallColor> getColors();

    /**
     *
     * @param radius the radius ball to be set as current radius
     * @param damage the damage ball to be set as current damage
     */
    void setCurrentBall(final int radius, final int damage);

    /**
     *
     * @return the current amount of money hold by the user
     */
    int getCurrentMoney();

    /**
     *
     * @return the best score of the user
     */
    int getBestScore();

    /**
     *
     * @return the name of the user
     */
    String getName();

    /**
     *
     * @param name the name of the user
     */
    void setName(String name);

    /**
     *
     * @param money money to be added to the users wallet
     */
    void addMoney(int money);

    /**
     *
     * @param money money to be taken to the users wallet for some shop
     */
    void useMoney(int money);

    /**
     *
     * @param newScore the new score to be saved/overwritten if > of current best score
     */
    void setNewScore(int newScore);

    /**
     *
     * @return return the last score performed by the user
     */
    int getLastScore();

    boolean hasEnoughMoney(int value);

    void modifyCurrentBallDamage(int damage);

    void modifyCurrentBallRadius(int radius);

    void addNewColor(BallColor newColor);

    BallColor getCurrentColor();

    void setCurrentColor(BallColor color);

    Integer getCurrentBallRadius();

    Integer getCurrentBallDamage();

    Set<Integer> getUnlockedDamage();

    Set<Integer> getUnlockedRadius();

    void addUnlockedRadius(final int radius);

    void addUnlockedDamage(final int damage);
}
