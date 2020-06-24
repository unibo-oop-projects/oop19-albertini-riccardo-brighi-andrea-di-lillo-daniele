package testserialization;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import model.player.Player;
import model.player.PlayerBuilderImpl;
import model.serializator.Serializator;
import model.serializator.SerializatorFactory;
import model.serializator.SerializatorFactoryImpl;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utility.BallColor;

import java.io.IOException;
import java.util.Optional;

public final class TestSerialization {

    private static final String PATH = System.getenv("APPDATA")+"/BBTAN";
    private static final String FILENAME = "testPlayerSer.json";
    private final SerializatorFactory sf = new SerializatorFactoryImpl();
    private final PlayersCollection collection = new PlayersCollectionImpl();

    private void init() {
        collection.addPlayer(new PlayerBuilderImpl().addNamePlayer("Daniele").addBestScore(45).build());
        collection.addPlayer(new PlayerBuilderImpl().addNamePlayer("Gianluca").addBestScore(50).build());
        collection.addPlayer(new PlayerBuilderImpl().addNamePlayer("Andrea").addBestScore(60).build());
        collection.addPlayer(new PlayerBuilderImpl().addNamePlayer("Riccardo").addBestScore(40).build());
        collection.addPlayer(new PlayerBuilderImpl().addNamePlayer("Alex").addBestScore(35).build());
    }

    @Test
    private void testPlayerSerialization() throws IOException, ParseException {
        final Serializator<Player> spc = sf.playerSerializator();
        final Player player = new PlayerBuilderImpl().addNamePlayer("Daniele").build();
        player.setNewScore(20);
        player.addMoney(20);
        player.addNewColor(BallColor.AQUA_MARINE);
        player.addUnlockedRadius(10);

        spc.serialize(PATH, player, FILENAME);
        final Optional<Player> playerDeserialized = spc.deserialize(PATH, FILENAME);
        if (playerDeserialized.isEmpty()) {
            throw new IllegalStateException();
        }
        assertEquals(playerDeserialized.get().getBestScore(), player.getBestScore());
        assertEquals(playerDeserialized.get().getName(), player.getName());
    }

    @Test
    private void testPlayersCollection() throws IOException, ParseException {
        final Serializator<PlayersCollection> serializator = this.sf.playersCollectionSerializator();
        init();
        serializator.serialize(PATH, collection, FILENAME);
        final Optional<PlayersCollection> collDeserialized = serializator.deserialize(PATH, FILENAME);
        if (collDeserialized.isEmpty()) {
           throw new IllegalStateException();
        }
        assertEquals(collDeserialized.get().getBestPlayer().get().getName(), "ANDREA");
    }

    @Test
    private void testSecureSerialization() throws IOException, ParseException {
        final Serializator<PlayersCollection> serializator = this.sf.securePlayersCollectionSerializator();
        init();
        serializator.serialize(PATH, collection, FILENAME);
        final Optional<PlayersCollection> optAlteredColl = this.sf.playersCollectionSerializator().deserialize(PATH, FILENAME);
        if(optAlteredColl.isEmpty()) {
            return;
        }
        final PlayersCollection alteredColl = optAlteredColl.get();
        alteredColl.getPlayer("DANIELE").get().addMoney(500);
        final Serializator<PlayersCollection> insecureSerializator = this.sf.playersCollectionSerializator();
        insecureSerializator.serialize(PATH, alteredColl, FILENAME);
        final Optional<PlayersCollection> optSecureColl = serializator.deserialize(PATH, FILENAME);
        if(optSecureColl.isEmpty()) {
            return;
        }
        final PlayersCollection secureColl = optSecureColl.get();
        assertFalse(secureColl.containsPlayer("DANIELE"));

    }
}
