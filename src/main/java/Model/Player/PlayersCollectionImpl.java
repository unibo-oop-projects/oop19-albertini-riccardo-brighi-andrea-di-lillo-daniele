package Model.Player;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PlayersCollectionImpl implements java.io.Serializable, PlayersCollection{

    private static final long serialVersionUID = 1L;
    private List<Player> players;
    private Optional<Player> currentPlayer;

    //fare un costruttore e un metodo che accettino una lista di player
    public PlayersCollectionImpl(){
        players = new ArrayList<>();
        currentPlayer = Optional.empty();
    }

    public void modifyPlayersBestScore(final String namePlayer, final int bestScore){
        this.players.stream().filter(i -> i.getName().equals(namePlayer)).findAny().get().setNewBestScore(bestScore);
    }

    @Override
    public void addPlayer(final Player player){
        if(containsPlayer(player.getName()))
            throw new IllegalStateException();
        players.add(player);
    }

    @Override
    public void addPlayer(String name) {
        //TODO with Builder
    }

    @Override
    public List<Player> getPlayers(){
        return this.players;
    }

    static public Optional<PlayersCollectionImpl> getLeaderboardInformation(){

        try(final ObjectInputStream in = new ObjectInputStream(new FileInputStream("./fileLeaderboard.ser"))){

            Optional<PlayersCollectionImpl> coll = Optional.of((PlayersCollectionImpl)in.readObject());
            System.out.println(coll);
            return coll;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public Player getBestPlayer() {
        return this.players.stream().max((o1, o2) -> o2.getBestScore() - o1.getBestScore()).get();
    }

    @Override
    public Player getPlayer(String name) {
        if(this.containsPlayer(name))
            return this.players.stream().filter(i -> i.getName().equals(name)).findAny().get();
        throw new IllegalStateException();
    }

    @Override
    public void modifyPlayerBestScore(String name, int score) {
        //TODO
    }

    @Override
    public Player getCurrentPlayer() {
        return null;
    }

    @Override
    public void setCurrentPlayer(Player player) {

    }

    @Override
    public boolean containsPlayer(String name) {
        if(players.stream().map(i -> i.getName()).filter(i -> i.equals(name)).count() > 0)
            return true;
        else
            return false;
    }

    public String toString(){
        String c = "";
        for(Player p : players){
            c += p.getName() + "-";
        }
        return c;
    }
}
