package model.serializator;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Method;

public interface Serializator<X> {

    //TODO aggiungere metodo deserializeFromFile
    //TODO cambiare deserialize con input un JSONObject

    JSONObject convertIntoJSONObject(X object);

    void serialize(final String path, final X object);

    X deserialize(String path);

    //TODO potrebbe tornare valore di ritorno booleano
    static void serializeSimpleObject(final Object object, String path, String... getters) {

        try {
            for(String getter : getters) {
                String out = object.getClass().getSimpleName();
                Method meth = object.getClass().getMethod("get"+getter);
                Object res = meth.invoke(object);
                String output = new StringBuilder().append(out+"-").append(meth.getName()+"-").append(res).toString();
                System.out.println(output);

                JSONObject obj = new JSONObject();
                obj.put(meth.getName(), res);

                FileWriter file = new FileWriter(path);
                file.write(obj.toJSONString());
                file.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



/*
    static String simpleObjectToJson(Object object, String... getters) throws ParseException {
        StringBuilder output = new StringBuilder();
        output.append("{");
        try {
            String out = object.getClass().getSimpleName();

            for(String getter : getters) {
                Method meth = object.getClass().getMethod("get"+getter);
                Object res = meth.invoke(object);
                output.append("\""+getter+"\":"+res);
                System.out.println(output);

                JSONObject obj = new JSONObject();
                obj.put(meth.getName(), res);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        output.append("}");
        JSONParser jp = new JSONParser();
        JSONObject jo = (JSONObject)jp.parse(jp.toString());
        System.out.println(jo.toString());
        return null;
    }
*/
}
