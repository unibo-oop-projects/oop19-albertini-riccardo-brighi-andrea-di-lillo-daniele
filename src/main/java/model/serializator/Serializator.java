package model.serializator;

import model.player.PlayersCollection;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;

public interface Serializator<X> {
    //mettere serialize e deserialize come metodi di default
    JSONObject convertIntoJSONObject(X object);

    X deserializeJSONObject(final JSONObject object);

    static void serializeSimpleArray(final Object object, String path, String... getters) {
        if(object.getClass().isArray()) {
            System.out.println("IM AN ARRAY. LENGHT: "+Array.getLength(object));
            try {
                JSONObject obj = new JSONObject();
                for (int i = 0; i < Array.getLength(object); i++) {
                    System.out.println(Array.get(object, i));
                    Object[] attributes = new Object[2];
                    int cont = 0;
                    for (String getter : getters) {
                        Object o = Array.get(object, i);
                        Method m = Array.get(object, i).getClass().getMethod("get"+getter);
                        attributes[cont] = m.invoke(o);
                        cont++;
                    }
                    obj.put(attributes[0], attributes[1]);
                }
                FileWriter file = new FileWriter(path);
                file.write(obj.toJSONString());
                file.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static Set<Integer> deserializeSimpleJsonArray(JSONObject jsonObj, String name) {
        Set<Integer> integerSet = new HashSet<>();
        JSONArray radiusSetArray = (JSONArray) jsonObj.get(name);
        Iterator<Long> iterator = radiusSetArray.iterator();
        while (iterator.hasNext()) {
            integerSet.add((iterator.next()).intValue());
        }
        return integerSet;
    }

    default void writeJsonObject() {
    }

    default Optional<X> deserialize(String path, String fileName) {
        JSONParser parserDes = new JSONParser();
        try (Reader reader = new FileReader(path + "/" + fileName)) {
            JSONObject jsonObject = (JSONObject) parserDes.parse(reader);
            return Optional.of(this.deserializeJSONObject(jsonObject));
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    default void serialize(String path, X object, String fileName) {
        JSONObject jo = convertIntoJSONObject(object);
        try {
            FileWriter file = new FileWriter(path + "/" + fileName);
            file.write(jo.toJSONString());
            file.close();
        } catch (IOException e) {
            //TODO file non trovato
            e.printStackTrace();
        }
    }

}
