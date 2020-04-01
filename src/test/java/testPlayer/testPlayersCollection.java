package testPlayer;

import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class testPlayersCollection {

    PlayersCollection playersList = PlayersCollectionImpl.getLeaderboard();

    @Test
    void testInsertionsBestScore(){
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

}
