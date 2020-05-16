package testPlayer;

import javafx.util.Pair;
import model.player.*;
import org.junit.jupiter.api.Test;
import utility.BallColor;

import java.io.IOException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class testPlayersCollection {

    PlayersCollection playersList = PlayersCollectionImpl.getLeaderboard();

    public testPlayersCollection() throws IOException {
    }

    @Test
    void testInsertionsBestScore(){
        this.playersList.reset();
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
    void testMultiplePlayerWithSameName(){
        assertThrows(IllegalStateException.class, () -> {
            this.playersList.addPlayer("Daniele");
            this.playersList.addPlayer("Daniele");
        });
    }

    @Test
    void testCurrentPlayer(){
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
    void testUpdatePlayersData() throws IOException {
        this.playersList.reset();
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Daniele").setBestScore(50).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Andrea").setBestScore(40).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Riccardo").setBestScore(30).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Gianluca").setBestScore(20).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Alex").setBestScore(10).build());
        this.playersList.update();
        this.playersList = PlayersCollectionImpl.getLeaderboard();
        assertEquals(this.playersList.getPlayer("Alex").get().getBestScore(), 10);
    }

    @Test
    void testContainsPlayer() {
        this.playersList.reset();
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Daniele").setBestScore(50).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Andrea").setBestScore(40).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Riccardo").setBestScore(30).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Gianluca").setBestScore(20).build());
        this.playersList.addPlayer(new PlayerBuilderImpl().setNamePlayer("Alex").setBestScore(10).build());
        assertTrue(this.playersList.containsPlayer("Daniele"));
        assertFalse(this.playersList.containsPlayer("Gianfrancioschio"));
        assertTrue(this.playersList.containsPlayer("Riccardo"));
    }

    @Test
    void testPlayerBuilder() {
        PlayerBuilder builder = new PlayerBuilderImpl();
        Player p = builder.setNamePlayer("Daniele").build();
        p.setName("Alex");
        p.addNewColor(BallColor.AQUA_MARINE);
        p.addMoney(59);
        p.addUnlockedRadius(5);
        p.addUnlockedDamage(2);
        p.setCurrentBall(5, 2);
        assertTrue(p.getName().equals("Alex"));
        assertEquals(p.getCurrentBall(), new Pair<>(5, 2));
        assertEquals(p.getCurrentMoney(), 59);
    }

}
