package model.serializator;

import model.player.PlayersCollection;
import org.json.simple.JSONObject;

public abstract class SerializatorDecorator implements Serializator<PlayersCollection> {

    protected Serializator<PlayersCollection> serializator;

    protected SerializatorDecorator(Serializator<PlayersCollection> serializator) {
        this.serializator = serializator;
    }

    @Override
    public JSONObject convertIntoJSONObject(PlayersCollection object) {
        return this.serializator.convertIntoJSONObject(object);
    }

    @Override
    public PlayersCollection deserializeJSONObject(JSONObject object) {
        return serializator.deserializeJSONObject(object);
    }
}
