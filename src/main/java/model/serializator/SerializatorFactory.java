package model.serializator;

import javafx.util.Pair;
import model.player.Player;
import model.player.PlayersCollection;

import java.util.Set;

public interface SerializatorFactory {

    Serializator<Player> playerSerializator();

    Serializator<PlayersCollection> playersCollectionSerializator();

    Serializator<Player> securePlayerSerializator();

    Serializator<PlayersCollection> securePlayersCollectionSerializator();

    Serializator<Set<Pair<Integer, Integer>>> integerSetSerializator();

}
