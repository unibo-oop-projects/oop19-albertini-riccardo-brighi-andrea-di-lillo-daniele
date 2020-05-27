package model.serializator;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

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

    /**
     *
     * @param object The object of generic type X to be converted into json object
     * @return Return the json object that correspond to the object converted
     */
    JSONObject convertIntoJSONObject(X object);

    /**
     *
     * @param object The json object that you want to deserialize, converting it into its generic type X
     * @return
     */
    X deserializeJSONObject(final JSONObject object);

    /**
     * This method serialize a simple generic array of object using reflections
     * @param object Is the array you want to serialize into json
     * @param path Is the path you want to save the json file created
     * @param getters The getters are the name of the getter methods of that values you want to convert into json
     */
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

    /**
     * This method deserialize a simple json array into a Set of Integer
     * @param jsonObj Is the json object to be deserialized into a Set of Integer
     * @param name Is the name of the json array saved into the file
     * @return Return the set of Integer already created
     */
    static Set<Integer> deserializeSimpleJsonArray(JSONObject jsonObj, String name) {
        Set<Integer> integerSet = new HashSet<>();
        JSONArray radiusSetArray = (JSONArray) jsonObj.get(name);
        Iterator<Long> iterator = radiusSetArray.iterator();
        while (iterator.hasNext()) {
            integerSet.add((iterator.next()).intValue());
        }
        return integerSet;
    }

    /**
     * This method deserialize a generic object from disk into Optional of the same object
     * @param path Is the path where is stored the json file
     * @param fileName Is the name of the stored file
     * @return Return the object deserialized succesfully from the json file
     * @throws IOException Throws an IOException if reading error occurs, like file don't found
     * @throws ParseException Throws a ParseException if any parsing error occurs while converting json object
     */
    default Optional<X> deserialize(String path, String fileName) throws IOException, ParseException {
        JSONParser parserDes = new JSONParser();
        try (Reader reader = new FileReader(path + "/" + fileName)) {
            JSONObject jsonObject = (JSONObject) parserDes.parse(reader);
            return Optional.of(this.deserializeJSONObject(jsonObject));
        } catch (IOException | ParseException e) {
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * This method serialize a generic object into a json file saved into disk
     * @param path Is the path where is stored the json file
     * @param object Is the X object to be serialized into a json file
     * @param fileName Is the name of the stored file
     * @throws Exception Throws an Exception if any parsing or writing error occurs
     */
    default void serialize(String path, X object, String fileName) throws IOException{
        JSONObject jo = convertIntoJSONObject(object);
        try {
            FileWriter file = new FileWriter(path + "/" + fileName);
            file.write(jo.toJSONString());
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

}
