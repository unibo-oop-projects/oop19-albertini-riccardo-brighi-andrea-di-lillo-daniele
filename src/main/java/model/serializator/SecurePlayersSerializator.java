package model.serializator;

import javafx.util.Pair;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.*;
import java.util.Optional;

/**
 * This class uses Decorator Pattern: it imlements Serializator<PlayersCollection> interface and encapsulate a
 * Serializator<PlayersCollection> object. In this way is created a decorator of Serializator<PlayersCollection>
 * that uses some of its functions and overrides two important functionality: the serialization and deserialization,
 * in order to implements a player-corrupted control, discarding those players which data are manually modified.
 */
public class SecurePlayersSerializator implements Serializator<PlayersCollection> {

    private Serializator<PlayersCollection> serializator;

    public SecurePlayersSerializator(final Serializator<PlayersCollection> serializator) {
        this.serializator = serializator;
    }

    @Override
    public JSONObject convertIntoJSONObject(PlayersCollection object) {
        return this.serializator.convertIntoJSONObject(object);
    }

    @Override
    public void serialize(String path, PlayersCollection object, String fileName) throws IOException{
        Serializator.serializeSimpleArray(object.getPlayers().get().stream().
                map(i -> new Pair<>(i.getName(), getSecureValue(i)))
                .toArray(), path+"/secureCodes.json", "Key", "Value");

        JSONObject obj = this.convertIntoJSONObject(object);

        try {
            FileWriter file = new FileWriter(path + "/" + fileName);
            file.write(obj.toJSONString());
            file.close();
        } catch (IOException e) {
            throw e;
        }
    }

    @Override
    public PlayersCollection deserializeJSONObject(JSONObject object) {
        return serializator.deserializeJSONObject(object);
    }

    @Override
    public Optional<PlayersCollection> deserialize(String path, String fileName) throws IOException, ParseException {
        Optional<PlayersCollection> optOc = serializator.deserialize(path, fileName);
        if(optOc.isEmpty()) {
            return Optional.empty();
        }
        PlayersCollection pc = optOc.get();
        PlayersCollection secureCollection = new PlayersCollectionImpl();

        JSONParser parser = new JSONParser();

        try (Reader reader = new FileReader(path + System.getProperty("file.separator") + "secureCodes.json")) {
            JSONObject jsonObject = (JSONObject) parser.parse(reader);

            for(Player player : pc.getPlayers().get()) {
                int secureValue = ((Long)jsonObject.get(player.getName())).intValue();
                if (secureValue == getSecureValue(player)) {
                    secureCollection.addPlayer(player);
                } else {
                    System.out.println("Errore, utente corrotto");
                }
            }

            if (secureCollection.containsPlayer(pc.getCurrentPlayerName())) {
                secureCollection.setCurrentPlayer(pc.getCurrentPlayerName());
            }
            return Optional.of(secureCollection);
        } catch (IOException | ParseException e) {
            if(e instanceof FileNotFoundException) {
                return Optional.empty();
            }
            throw e;
        }
    }

    private int getSecureValue(final Player player) {
        return player.getBestScore() + player.getName().length() + player.getCurrentMoney();
    }
}
