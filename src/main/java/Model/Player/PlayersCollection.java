package Model.Player;

import java.util.List;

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

    List<Player> getPlayers();

    void modifyPlayerBestScore(String name, int score);

    void addPlayer(Player player);

    void addPlayer(String name);

    Player getCurrentPlayer();

    void setCurrentPlayer(Player player);

    boolean containsPlayer(String name);





}
