package model.jsonBuilder;

import org.json.simple.JSONObject;

public interface JSONObjectBuilder {

    JSONObjectBuilder put(String name, Object o);

    JSONObject build();
}
