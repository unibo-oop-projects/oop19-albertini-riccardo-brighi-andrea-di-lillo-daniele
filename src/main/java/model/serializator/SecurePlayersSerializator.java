package model.serializator;

import javafx.util.Pair;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.Optional;

/**
 *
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
    public void serialize(String path, PlayersCollection object) {
        //TODO mettere getSecureValue(i)
        Serializator.serializeSimpleArray(object.getPlayers().get().stream().
                map(i -> new Pair<>(i.getName(), i.getName().length()+i.getBestScore()+i.getCurrentMoney()))
                .toArray(), path+"secureCodes.json", "Key", "Value");

        JSONObject ooo = this.convertIntoJSONObject(object);

        try {
            FileWriter file = new FileWriter(path);
            file.write(ooo.toJSONString());
            file.close();
        } catch (IOException e) {
            //TODO file non trovato
            e.printStackTrace();
        }
    }

    @Override
    public PlayersCollection deserializeJSONObject(JSONObject object) {
        return serializator.deserializeJSONObject(object);
    }

    @Override
    public Optional<PlayersCollection> deserialize(String path) {
        //TODO deserializzo ogni singolo player, se il valore di sicurezza corrisponde lo aggiungo, altrimenti
        //TODO non lo aggiungo alla collezione
        Optional<PlayersCollection> optOc = serializator.deserialize(path);
        if(optOc.isEmpty()) {
            return Optional.empty();
        }
        PlayersCollection pc = optOc.get();
        PlayersCollection secureCollection = new PlayersCollectionImpl();

        JSONParser parser = new JSONParser();
        try (Reader reader = new FileReader(path+"secureCodes.json")) {
            //json object dei codici di sicurezza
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
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    private int getSecureValue(final Player player) {
        System.out.println(player.getCurrentMoney());
        return player.getBestScore() + player.getName().length() + player.getCurrentMoney();
    }
}
