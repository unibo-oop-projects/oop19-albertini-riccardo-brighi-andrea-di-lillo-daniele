package model.player;
import model.serializator.Serializator;
import model.serializator.SerializatorFactoryImpl;
import org.json.simple.parser.ParseException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of PlayersCollection interface that manage a players collection
 * and serializing/deserializing it from disk. It implements all function basically used in
 * a list of player, like adding new player, setting up the current player or getting some info about the collection
 */
public class PlayersCollectionImpl implements PlayersCollection{

    private List<Player> players;
    private String currentPlayer;

    public PlayersCollectionImpl(){
        players = new ArrayList<>();
        currentPlayer = "";
    }

    /**
     * Static Factory to create the PlayersCollection object
     * @return return the PlayersCollection object serialized in File System
     * @throws IOException if any error occurred
     */
    static public PlayersCollection getLeaderboard() throws IOException, ParseException {
        String path = getPath();

        Serializator<PlayersCollection> ser = new SerializatorFactoryImpl().securePlayersCollectionSerializator();
        Optional<PlayersCollection> optCollection = ser.deserialize(path, "testPlayerSer.json");
        if(optCollection.isPresent()) {
            return optCollection.get();
        } else {
            return createNewSerialization();
        }
    }

    /**
     *Static method that create and serialize new PlayerCollection if any are serialized
     * @return Return the PlayersCollection created and serialized in File System
     * @throws IOException if any error occurred
     */
    static private PlayersCollection createNewSerialization() throws IOException {
        String path = getPath();
        Serializator<PlayersCollection> ser = new SerializatorFactoryImpl().securePlayersCollectionSerializator();
        PlayersCollection newCollection = new PlayersCollectionImpl();
        ser.serialize(path, newCollection, "testPlayerSer.json");
        return newCollection;
    }

    /**
     *
     * @return Return the correct leaderboard file path if using Windows or Mac/Linux
     * where saving the Players data
     */
    static private String getPath(){
        String path;
        if(System.getProperty("os.name").contains("Windows")){
            path = System.getenv("APPDATA") + "/BBTAN";
        } else {
            path = System.getenv("HOME") + "/BBTAN";
        }
        return path;
    }

    @Override
    public void addPlayer(final Player player){
        if(containsPlayer(player.getName().toUpperCase()))
            throw new IllegalStateException();
        players.add(player);
    }

    @Override
    public void addPlayer(String name) {
        if(containsPlayer(name.toUpperCase()))
            throw new IllegalStateException();
        PlayerBuilder builder = new PlayerBuilderImpl().setNamePlayer(name.toUpperCase());
        this.players.add(builder.build());
    }

    @Override
    public Optional<List<Player>> getPlayers(){
        return Optional.of(this.players);
    }

    @Override
    public Optional<Player> getBestPlayer() {
        if(this.players.isEmpty())
            return Optional.empty();
        return Optional.of(this.players.stream().max((o1, o2) -> o1.getBestScore() - o2.getBestScore()).get());
    }

    @Override
    public Optional<Player> getPlayer(String name) {
        if(this.containsPlayer(name))
            return Optional.of(this.players.stream().filter(i -> i.getName().equals(name)).findAny().get());
        return Optional.empty();
    }

    @Override
    public Optional<Player> getCurrentPlayer() {
        if(this.currentPlayer.isEmpty())
            return Optional.empty();
        else {
            return getPlayer(currentPlayer);
        }
    }

    @Override
    public void setCurrentPlayer(String name) {
        this.currentPlayer = name.toUpperCase();
    }

    @Override
    public boolean containsPlayer(String name) {
        if(this.players.isEmpty())
            return false;
        if(players.stream().map(i -> i.getName()).filter(i -> i.equals(name)).count() > 0)
            return true;
        else
            return false;
    }

    public void logout(){
        this.currentPlayer = "";
    }

    @Override
    public String getCurrentPlayerName() {
        if(this.currentPlayer.isEmpty())
            return "";
        return currentPlayer;
    }

    @Override
    public void reset() {
        this.players = new ArrayList<>();
    }

    @Override
    public void setPlayers(List<Player> list) {
        this.players = list;
    }

    @Override
    public void update() throws IOException {
        String path = getPath();
        Serializator<PlayersCollection> ser = new SerializatorFactoryImpl().securePlayersCollectionSerializator();
        ser.serialize(path, this, "testPlayerSer.json");
    }

    @Override
    public Optional<List<Player>> getPlayersInOrder() {
        if(this.players.isEmpty())
            return Optional.empty();
        return Optional.of(this.players.stream().sorted((o1, o2) -> o2.getBestScore() - o1.getBestScore()).collect(Collectors.toList()));
    }

    public String toString(){
        //TODO toString migliore
        String c = "";
        for(Player p : players){
            c += p.getName() + "-";
        }
        return c;
    }
}
