package testSerialization;
import model.player.*;
import model.serializator.Serializator;
import model.serializator.SerializatorFactory;
import model.serializator.SerializatorFactoryImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utility.BallColor;

import java.util.Optional;

public class testSerialization {

    String path = System.getenv("APPDATA")+"/BBTAN/testPlayerSer.json";
    SerializatorFactory sf = new SerializatorFactoryImpl();
    PlayerFactory pf = new PlayerFactoryImpl();
    PlayersCollection collection = new PlayersCollectionImpl();

    void init() {
        collection.addPlayer(pf.completePlayer("Daniele",45));
        collection.addPlayer(pf.completePlayer("Gianluca",50));
        collection.addPlayer(pf.completePlayer("Andrea", 60));
        collection.addPlayer(pf.completePlayer("Riccardo", 40));
        collection.addPlayer(pf.completePlayer("Alex", 35));
    }

    @Test
    void testPlayerSerialization() {
        Serializator<Player> spc = sf.playerSerializator();
        Player player = pf.standardPlayer("Daniele");
        player.setNewScore(20);
        player.addMoney(20);
        player.addNewColor(BallColor.AQUA_MARINE);
        player.addUnlockedDamage(2);
        player.addUnlockedRadius(10);

        spc.serialize(path, player);
        Optional<Player> playerDeserialized = spc.deserialize(path);

        assertEquals(playerDeserialized.get().getBestScore(), player.getBestScore());
        assertEquals(playerDeserialized.get().getName(), player.getName());
    }

    @Test
    void testPlayersCollection() {
        Serializator<PlayersCollection> serializator = this.sf.playersCollectionSerializator();
        init();
        serializator.serialize(path, collection);
        Optional<PlayersCollection> collDeserialized = serializator.deserialize(path);
        assertEquals(collDeserialized.get().getBestPlayer().get().getName(), "Andrea");
    }

    @Test
    void testSecureSerialization() {
        Serializator<PlayersCollection> serializator = this.sf.securePlayersCollectionSerializator();
        init();
        serializator.serialize(path, collection);
    }

    @Test
    void testSecureDeserialization() {
        Serializator<PlayersCollection> serializator = this.sf.securePlayersCollectionSerializator();
        Optional<PlayersCollection> collDeserialized = serializator.deserialize(path);
        assertFalse(collDeserialized.get().containsPlayer("Alex"));
    }

}
