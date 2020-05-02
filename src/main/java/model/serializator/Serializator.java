package model.serializator;

import javafx.util.Pair;
import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Optional;

public interface Serializator<X> {

    JSONObject convertIntoJSONObject(X object);

    void serialize(final String path, final X object);

    X deserializeJSONObject(final JSONObject object);

    Optional<X> deserialize(final String path);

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
}
