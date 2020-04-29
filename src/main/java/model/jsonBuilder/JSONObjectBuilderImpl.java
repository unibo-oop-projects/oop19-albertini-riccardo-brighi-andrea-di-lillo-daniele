package model.jsonBuilder;

import org.json.simple.JSONObject;

public class JSONObjectBuilderImpl implements JSONObjectBuilder {

    JSONObject jsonObject = new JSONObject();

    @Override
    public JSONObjectBuilder put(String name, Object o) {
        jsonObject.put(name, o);
        return this;
    }

    @Override
    public JSONObject build() {
        return this.jsonObject;
    }
}
