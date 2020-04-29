package model.serializator;

import model.player.PlayersCollection;
import org.json.simple.JSONObject;

public class SecurePlayersSerializator implements Serializator<PlayersCollection> {

    private int secureValue;
    private Serializator<PlayersCollection> serializator;


    @Override
    public JSONObject convertIntoJSONObject(PlayersCollection object) {
        return null;
    }

    @Override
    public void serialize(String path, PlayersCollection object) {
        //usare this.convertIntoJSONObject aggiungendo il valore di sicurezza e serializzando
    }

    @Override
    public PlayersCollection deserialize(String path) {
        return null;
    }
}
