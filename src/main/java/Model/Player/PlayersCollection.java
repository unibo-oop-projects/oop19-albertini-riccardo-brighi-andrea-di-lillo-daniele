package Model.Player;

public interface PlayersCollection {

    /**
     *
     * @return the player with the best score
     */
    Player getBestPlayer();

    /**
     *
     * @param name the name of the player to be returned
     * @return the player with that name
     */
    Player getPlayer(String name);

    void modifyPlayerBestScore(String name, int score);

    void addPlayer();

}
