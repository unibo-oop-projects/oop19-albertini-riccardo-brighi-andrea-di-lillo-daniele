package Model.Player;

import java.util.ArrayList;
import java.util.List;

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

    public List<Player> getPlayers(){
        return null;
    }

    public String toString(){
        String c = "";
        for(PlayerImpl p : players){
            c += p.getBestScore() + "-";
        }
        return c;
    }

}
