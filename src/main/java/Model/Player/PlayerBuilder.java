package Model.Player;

import Model.Ball.Ball;

import java.util.List;

public interface PlayerBuilder {
    /**
     *
     * @return the player built with defined parameter
     */
    PlayerImpl build();

    /**
     *
     * @param score the score to be added in the build process
     * @return the new PlayerBuilder object
     */
    PlayerBuilder addScore(int score);

    /**
     *
     * @param balls set the list of unlocked balls (for testing only)
     * @return the new PlayerBuilder object
     */
    PlayerBuilder addListBalls(List<Ball> balls);

    /**
     *
     * @param money initial amount of money (for testing only)
     * @return the new PlayerBuilder object
     */
    PlayerBuilder addInitialMoney(int money);

    /**
     *
     * @param ball current ball of the user
     * @return the new PlayerBuilder object
     */
    PlayerBuilder addCurrentBall(Ball ball);

    /**
     *
     * @param name set the name of the user
     * @return the new PlayerBuilder object
     */
    PlayerBuilder addName(String name);

}
