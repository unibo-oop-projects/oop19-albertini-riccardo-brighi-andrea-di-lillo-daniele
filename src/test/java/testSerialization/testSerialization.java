package testSerialization;
import model.player.*;
import model.serializator.Serializator;
import model.serializator.SerializatorFactory;
import model.serializator.SerializatorFactoryImpl;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utility.BallColor;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class testSerialization {

    String path = System.getenv("APPDATA")+"/BBTAN/testPlayerSer.json";
    SerializatorFactory sf = new SerializatorFactoryImpl();
    PlayerFactory pf = new PlayerFactoryImpl();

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
        Player playerDeserialized = spc.deserialize(path);

        assertEquals(playerDeserialized.getBestScore(), player.getBestScore());
        assertEquals(playerDeserialized.getName(), player.getName());
    }

    @Test
    void testPlayersCollection() {
        Serializator<PlayersCollection> serializator = this.sf.playersCollectionSerializator();
        PlayersCollection collection = new PlayersCollectionImpl();
        collection.addPlayer(pf.completePlayer("Daniele",45));
        collection.addPlayer(pf.completePlayer("Gianluca",50));
        collection.addPlayer(pf.completePlayer("Andrea", 60));
        collection.addPlayer(pf.completePlayer("Riccardo", 40));
        collection.addPlayer(pf.completePlayer("Alex", 35));
        serializator.serialize(path, collection);

        PlayersCollection collDeserialized = serializator.deserialize(path);
        assertEquals(collDeserialized.getBestPlayer().get().getName(), "Andrea");

    }

}
