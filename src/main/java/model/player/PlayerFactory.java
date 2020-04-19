package model.player;

/**
 * Factory method used to create Players in different ways.
 */
public interface PlayerFactory {

    /**
     *
     * @param name name of the player
     * @return the Player created
     */
    Player playerWithoutScore(String name);

    /**
     *
     * @param name name of the player
     * @param score amount of initial score
     * @return the Player created
     */
    Player completePlayer(String name, int score);
}
