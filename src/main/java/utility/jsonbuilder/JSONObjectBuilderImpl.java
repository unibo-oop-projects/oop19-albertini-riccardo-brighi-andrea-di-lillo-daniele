package model.jsonBuilder;

import org.json.simple.JSONObject;

public final class JSONObjectBuilderImpl implements JSONObjectBuilder {

    private JSONObject jsonObject = new JSONObject();

    @Override
    public JSONObjectBuilder put(final String name, final Object o) {
        jsonObject.put(name, o);
        return this;
    }

    @Override
    public JSONObject build() {
        return this.jsonObject;
    }
}
