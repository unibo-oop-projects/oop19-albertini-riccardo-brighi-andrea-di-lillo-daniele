package testPlayer;

import model.player.*;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public final class testPlayersCollection {

    private PlayersCollection playersList;
    private String path;

    public testPlayersCollection() {
    }

    void init() throws IOException {
        playersList = new PlayersCollectionImpl();
        playersList.update();
    }

    @Test
    void testInsertionsBestScore() throws IOException {
        init();
        this.playersList.addPlayer("Daniele");
        this.playersList.addPlayer("Andrea");
        this.playersList.addPlayer("Riccardo");
        this.playersList.addPlayer("Gianluca");
        this.playersList.addPlayer("Alex");

        this.playersList.getPlayer("Daniele").get().setNewScore(50);
        this.playersList.getPlayer("Andrea").get().setNewScore(40);
        this.playersList.getPlayer("Riccardo").get().setNewScore(15);
        this.playersList.getPlayer("Gianluca").get().setNewScore(30);
        this.playersList.getPlayer("Alex").get().setNewScore(25);

        assertEquals(this.playersList.getPlayer("Daniele").get().getBestScore(), 50);
        assertEquals(this.playersList.getPlayer("Andrea").get().getBestScore(), 40);
        assertEquals(this.playersList.getPlayer("Riccardo").get().getBestScore(), 15);
        assertEquals(this.playersList.getPlayer("Gianluca").get().getBestScore(), 30);
        assertEquals(this.playersList.getPlayer("Alex").get().getBestScore(), 25);

        assertEquals(this.playersList.getBestPlayer().get().getName(), this.playersList.getPlayer("Daniele").get().getName());
    }

    @Test
    void testMultiplePlayerWithSameName() throws IOException {
        init();
        assertThrows(IllegalStateException.class, () -> {
            this.playersList.addPlayer("Daniele");
            this.playersList.addPlayer("Daniele");
        });
    }

    @Test
    void testCurrentPlayer() throws IOException {
        init();
        this.playersList.reset();
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Daniele").build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Andrea").build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Riccardo").build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Gianluca").build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Alex").build());
        this.playersList.setCurrentPlayer("Riccardo");
        assertEquals(this.playersList.getCurrentPlayer().get().getName(), this.playersList.getPlayer("Riccardo").get().getName());
        this.playersList.logout();
        assertEquals(this.playersList.getCurrentPlayer(), Optional.empty());
    }

    @Test
    void testUpdatePlayersData() throws IOException, ParseException {
        init();
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Daniele").setBestScore(50).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Andrea").setBestScore(40).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Riccardo").setBestScore(30).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Gianluca").setBestScore(20).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Alex").setBestScore(10).build());
        this.playersList.update();
        this.playersList = PlayersCollectionImpl.getCollectionFromDisk();
        assertEquals(this.playersList.getPlayer("Alex").get().getBestScore(), 10);
    }

    @Test
    void testContainsPlayer() throws IOException {
        init();
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Daniele").setBestScore(50).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Andrea").setBestScore(40).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Riccardo").setBestScore(30).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Gianluca").setBestScore(20).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Alex").setBestScore(10).build());
        assertTrue(this.playersList.containsPlayer("DANIELE"));
        assertFalse(this.playersList.containsPlayer("Gianfrancioschio"));
        assertTrue(this.playersList.containsPlayer("RICCARDO"));
    }

    @Test
    void testLogout() throws IOException, ParseException {
        init();
        this.playersList.addPlayer("Daniele");
        this.playersList.setCurrentPlayer("Daniele");
        assertEquals(playersList.getCurrentPlayerName(), "DANIELE");
        this.playersList.logout();
        this.playersList = PlayersCollectionImpl.getCollectionFromDisk();
        assertEquals(playersList.getCurrentPlayerName(), "");
    }

    @Test
    void testGetPlayersInOrder() throws IOException {
        init();
        Player p1 = new PlayerBuilderImpl().setNamePlayer("Daniele").setBestScore(50).build();
        Player p2 = new PlayerBuilderImpl().setNamePlayer("Marco").setBestScore(40).build();
        Player p3 = new PlayerBuilderImpl().setNamePlayer("Jack").setBestScore(80).build();
        this.playersList.addPlayer(p1);
        this.playersList.addPlayer(p2);
        this.playersList.addPlayer(p3);
        Optional<List<Player>> list = this.playersList.getPlayersInOrder();
        if (list.isEmpty())
            return;
        List<Player> orderedList = new ArrayList<Player>();
        orderedList.add(p3);
        orderedList.add(p1);
        orderedList.add(p2);
        assertEquals(list.get(), orderedList);
    }

}
