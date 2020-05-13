package model.player;

import javafx.util.Pair;
import utility.BallColor;
import java.util.Set;

public interface PlayerBuilder {

    /**
     *
     * @param name Name of the player you want to build
     * @return Return the PlayerBuilder with name set
     */
    PlayerBuilder setNamePlayer(final String name);

    /**
     *
     * @param bestScore The best score to be added for the new Player
     * @return Return the PlayerBuilder with best score set
     */
    PlayerBuilder setBestScore(final int bestScore);

    /**
     *
     * @param money Initial amount of money of the player
     * @return Return the PlayerBuilder with best score set
     */
    PlayerBuilder setInitialMoney(final int money);

    /**
     *
     * @param lastScore The last score done by the user
     * @return Return the PlayerBuilder with last score set
     */
    PlayerBuilder setLastScore(final int lastScore);

    /**
     *
     * @param unlockedColors The unlocked ball colors set winned by the user
     * @return Return the PlayerBuilder with unlocked colors set
     */
    PlayerBuilder setUnlockedColors(final Set<BallColor> unlockedColors);

    /**
     *
     * @param unlockedRadius The unlocked ball radius set unlocked by the user
     * @return Return the PlayerBuilder with unlocked radius set
     */
    PlayerBuilder setUnlockedRadius(final Set<Integer> unlockedRadius);

    /**
     *
     * @param unlockedDamage The unlocked ball damage set unlocked by the user
     * @return Return the PlayerBuilder with unlocked damage set
     */
    PlayerBuilder setUnlockedDamage(final Set<Integer> unlockedDamage);

    /**
     *
     * @param currentBall The current ball of the user
     * @return Return the PlayerBuilder with current ball set
     */
    PlayerBuilder setCurrentBall(final Pair<Integer, Integer> currentBall);

    /**
     *
     * @return Return if all ok the Player built, making this object useless
     */
    Player build();

}
