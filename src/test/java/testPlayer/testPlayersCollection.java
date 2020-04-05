package testPlayer;

import model.player.PlayerFactory;
import model.player.PlayerFactoryImpl;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.junit.jupiter.api.Test;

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
        PlayerFactory plFactory = new PlayerFactoryImpl();
        this.playersList.reset();
        this.playersList.addPlayer(plFactory.playerWithoutScore("Daniele"));
        this.playersList.addPlayer(plFactory.playerWithoutScore("Andrea"));
        this.playersList.addPlayer(plFactory.playerWithoutScore("Riccardo"));
        this.playersList.addPlayer(plFactory.playerWithoutScore("Gianluca"));
        this.playersList.addPlayer(plFactory.playerWithoutScore("Alex"));
        this.playersList.setCurrentPlayer("Riccardo");
        assertEquals(this.playersList.getCurrentPlayer().get().getName(), this.playersList.getPlayer("Riccardo").get().getName());
        this.playersList.logout();
        assertEquals(this.playersList.getCurrentPlayer(), Optional.empty());
    }

    @Test
    void testUpdatePlayersData() throws IOException {
        PlayerFactory plFactory = new PlayerFactoryImpl();
        this.playersList.reset();
        this.playersList.addPlayer(plFactory.completePlayer("Daniele", 50));
        this.playersList.addPlayer(plFactory.completePlayer("Andrea", 40));
        this.playersList.addPlayer(plFactory.completePlayer("Riccardo", 30));
        this.playersList.addPlayer(plFactory.completePlayer("Gianluca", 20));
        this.playersList.addPlayer(plFactory.completePlayer("Alex", 10));
        this.playersList.update();
        this.playersList = PlayersCollectionImpl.getLeaderboard();
        assertEquals(this.playersList.getPlayer("Alex").get().getBestScore(), 10);
    }

    @Test
    void testContainsPlayer() throws IOException {
        PlayerFactory plFactory = new PlayerFactoryImpl();
        this.playersList.reset();
        this.playersList.addPlayer(plFactory.completePlayer("Daniele", 50));
        this.playersList.addPlayer(plFactory.completePlayer("Andrea", 40));
        this.playersList.addPlayer(plFactory.completePlayer("Riccardo", 30));
        this.playersList.addPlayer(plFactory.completePlayer("Gianluca", 20));
        this.playersList.addPlayer(plFactory.completePlayer("Alex", 10));
        assertTrue(this.playersList.containsPlayer("Daniele"));
        assertFalse(this.playersList.containsPlayer("Gianfrancioschio"));
        assertTrue(this.playersList.containsPlayer("Riccardo"));
    }


}
