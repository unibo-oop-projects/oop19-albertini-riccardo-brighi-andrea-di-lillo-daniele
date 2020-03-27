package Model.Player;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PlayersCollectionImpl implements java.io.Serializable{

    private static final long serialVersionUID = 1L;
    private List<PlayerImpl> players;

    //fare un costruttore e un metodo che accettino una lista di player
    public PlayersCollectionImpl(){
        players = new ArrayList<>();
    }

    public void modifyPlayersBestScore(final String namePlayer, final int bestScore){

    }

    public void addPlayer(final PlayerImpl player){
        players.add(player);
    }

    public List<PlayerImpl> getPlayers(){
        return this.players;
    }

    public String toString(){
        String c = "";
        for(PlayerImpl p : players){
            c += p.getName() + "-";
        }
        return c;
    }

    static Optional<PlayersCollectionImpl> getLeaderboardInformation(){

        try(final ObjectInputStream in = new ObjectInputStream(new FileInputStream("./fileLeaderboard.ser"))){

            Optional<PlayersCollectionImpl> coll = Optional.of((PlayersCollectionImpl)in.readObject());
            System.out.println(coll);
            return coll;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

}
