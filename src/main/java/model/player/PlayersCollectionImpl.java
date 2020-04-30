package model.player;
import element.Point2D;
import element.Point2DImpl;
import model.serializator.Serializator;
import model.serializator.SerializatorFactory;
import model.serializator.SerializatorFactoryImpl;
import org.json.simple.JSONObject;
import utility.BallColor;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of PlayersCollection interface
 */
public class PlayersCollectionImpl implements java.io.Serializable, PlayersCollection{

    private static final long serialVersionUID = 1L;
    private List<Player> players;
    private String currentPlayer;

    //fare un costruttore e un metodo che accettino una lista di player
    public PlayersCollectionImpl(){
        players = new ArrayList<>();
        currentPlayer = "";
    }

    /**
     * Static Factory to create the PlayersCollection object
     * @return return the PlayersCollection object serialized in File System
     * @throws IOException if any error occurred
     */
    static public PlayersCollection getLeaderboard() throws IOException {
        SerializatorFactory sf = new SerializatorFactoryImpl();
        Serializator<PlayersCollection> spc = sf.playersCollectionSerializator();

        //TODO in caso di errori tornare Optional vuoto String.valueOf(ClassLoader.getSystemResource("files/fileLeaderboard")) System.getenv("APPDATA")+"/BBTAN
        String path = getPath();

        try(final ObjectInputStream in = new ObjectInputStream(new FileInputStream(path))){
            PlayersCollection coll = (PlayersCollection)in.readObject();
            spc.serialize(System.getenv("APPDATA")+"/BBTAN/filePC.json", coll);
            return coll;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("File non trovato");
            return createNewSerialization();
        }
    }

    /**
     *Static method that create and serialize new PlayerCollection if any are serialized
     * @return return the PlayersCollection created and serialized in File System
     * @throws IOException if any error occurred
     */
    static private PlayersCollection createNewSerialization() throws IOException {
        String path = getPath();
        try(final ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))){
            PlayersCollectionImpl list = new PlayersCollectionImpl();
            out.writeObject(list);
            System.out.println("File creato");
            return list;
        }
        catch (IOException e1){
            System.out.println("ERRORE");
            e1.printStackTrace();
            return null;
        }
    }

    /**
     *
     * @return return the correct leaderboard file path if using Windows or Mac/Linux
     * where saving the Players data
     */
    static private String getPath(){
        String path;
        if(System.getProperty("os.name").contains("Windows")){
            path = System.getenv("APPDATA")+"/BBTAN/fileLeaderboard.ser";
        } else {
            path = System.getenv("HOME")+"/BBTAN/fileLeaderboard.ser";
        }
        return path;
    }

    @Override
    public void addPlayer(final Player player){
        //TODO da testare aggiunta di più player con stesso nome
        if(containsPlayer(player.getName()))
            throw new IllegalStateException();
        players.add(player);
    }

    @Override
    public void addPlayer(String name) {
        if(containsPlayer(name))
            throw new IllegalStateException();
        PlayerFactory plf = new PlayerFactoryImpl();
        this.players.add(plf.standardPlayer(name));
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
        this.currentPlayer = name;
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
    public void update() {

        //TODO serializzazione di se stesso
        String path = getPath();
        try(final ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))){
            out.writeObject(this);
        }
        catch (IOException e1){
            System.out.println("ERRORE");
        }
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
