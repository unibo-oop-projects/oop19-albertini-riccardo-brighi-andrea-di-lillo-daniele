package testSerialization;
import model.player.*;
import model.serializator.Serializator;
import model.serializator.SerializatorFactory;
import model.serializator.SerializatorFactoryImpl;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utility.BallColor;

import java.io.IOException;
import java.util.Optional;
//TODO da sistemare
public class testSerialization {

    String path = System.getenv("APPDATA")+"/BBTAN";
    SerializatorFactory sf = new SerializatorFactoryImpl();
    PlayersCollection collection = new PlayersCollectionImpl();

    void init() {
        collection.addPlayer(new PlayerBuilderImpl().setNamePlayer("Daniele").setBestScore(45).build());
        collection.addPlayer(new PlayerBuilderImpl().setNamePlayer("Gianluca").setBestScore(50).build());
        collection.addPlayer(new PlayerBuilderImpl().setNamePlayer("Andrea").setBestScore(60).build());
        collection.addPlayer(new PlayerBuilderImpl().setNamePlayer("Riccardo").setBestScore(40).build());
        collection.addPlayer(new PlayerBuilderImpl().setNamePlayer("Alex").setBestScore(35).build());
    }

    @Test
    void testPlayerSerialization() throws IOException, ParseException {
        Serializator<Player> spc = sf.playerSerializator();
        Player player = new PlayerBuilderImpl().setNamePlayer("Daniele").build();
        player.setNewScore(20);
        player.addMoney(20);
        player.addNewColor(BallColor.AQUA_MARINE);
        player.addUnlockedRadius(10);

        spc.serialize(path, player, "testPlayerSer.json");
        Optional<Player> playerDeserialized = spc.deserialize(path, "testPlayerSer.json");

        assertEquals(playerDeserialized.get().getBestScore(), player.getBestScore());
        assertEquals(playerDeserialized.get().getName(), player.getName());
    }

    @Test
    void testPlayersCollection() throws IOException, ParseException {
        Serializator<PlayersCollection> serializator = this.sf.playersCollectionSerializator();
        init();
        serializator.serialize(path, collection, "testPlayerSer.json");
        Optional<PlayersCollection> collDeserialized = serializator.deserialize(path, "testPlayerSer.json");
        assertEquals(collDeserialized.get().getBestPlayer().get().getName(), "Andrea");
    }

    @Test
    void testSecureSerialization() throws IOException {
        Serializator<PlayersCollection> serializator = this.sf.securePlayersCollectionSerializator();
        init();
        serializator.serialize(path, collection, "testPlayerSer.json");
    }
/*
    //da modificare con una modifica manuale del file dei player
    @Test
    void testSecureDeserialization() throws IOException, ParseException {
        //modificare a mano il valore
        Serializator<PlayersCollection> serializator = this.sf.securePlayersCollectionSerializator();
        Optional<PlayersCollection> collDeserialized = serializator.deserialize(path, "testPlayerSer.json");
        assertFalse(collDeserialized.get().containsPlayer("Alex"));
    }
*/
}
