package model.player;

import java.util.List;
import java.util.Optional;

public interface PlayersCollection {

    /**
     *
     * @return the player with the best score
     */
    Optional<Player> getBestPlayer();

    /**
     *
     * @param name the name of the player to be returned
     * @return the player with that name
     */
    Optional<Player> getPlayer(String name);

    Optional<List<Player>> getPlayers();

    void addPlayer(Player player);

    void addPlayer(String name);

    Optional<Player> getCurrentPlayer();

    void setCurrentPlayer(String name);

    boolean containsPlayer(String name);

    void update();

    Optional<List<Player>> getPlayersInOrder();

    void logout();

    String getCurrentPlayerName();

    void reset();
}
