package model.serializator;

import javafx.util.Pair;
import model.jsonBuilder.JSONObjectBuilder;
import model.jsonBuilder.JSONObjectBuilderImpl;
import model.player.Player;
import model.player.PlayerFactoryImpl;
import model.player.PlayersCollection;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import utility.BallColor;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;

public class SerializatorFactoryImpl implements SerializatorFactory {

    @Override
    public Serializator<Player> playerSerializator() {
        return new Serializator<Player>() {

            @Override
            public JSONObject convertIntoJSONObject(Player player) {
                JSONArray jsonUnlockedRadius = new JSONArray();
                JSONArray jsonUnlockedDamage = new JSONArray();
                JSONArray jsonUnlockedColors = new JSONArray();
                player.getUnlockedRadius().forEach(i -> {
                    jsonUnlockedRadius.add(i);
                });
                player.getUnlockedDamage().forEach(i -> {
                    jsonUnlockedDamage.add(i);
                });
                player.getColors().forEach(i -> {
                    jsonUnlockedColors.add(i.getIndex());
                });
                JSONObjectBuilder jsonBuilder = new JSONObjectBuilderImpl();
                jsonBuilder.put("Name", player.getName())
                        .put("BestScore", player.getBestScore())
                        .put("LastScore", player.getLastScore())
                        .put("Money", player.getCurrentMoney())
                        .put("CurrentBallRadius", player.getCurrentBallRadius())
                        .put("CurrentBallDamage", player.getCurrentBallDamage())
                        .put("CurrentColor", player.getCurrentColor().getIndex())
                        .put("UnlockedRadius", jsonUnlockedRadius)
                        .put("UnlockedDamage", jsonUnlockedDamage)
                        .put("UnlockedColors", jsonUnlockedColors);
                return jsonBuilder.build();
            }

            @Override
            public void serialize(String path, Player object) {
                JSONObject jo = convertIntoJSONObject(object);

                try {
                    FileWriter file = new FileWriter(path);
                    file.write(jo.toJSONString());
                    file.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public Player deserialize(String path) {
                JSONParser parser = new JSONParser();

                try (Reader reader = new FileReader(path)) {

                    JSONObject jsonObject = (JSONObject) parser.parse(reader);

                    String name = (String) jsonObject.get("Name");
                    int score = (int) jsonObject.get("BestScore");
                    int lastScore = (int) jsonObject.get("LastScore");
                    int money = (int) jsonObject.get("Money");
                    int currentBallRadius = (int) jsonObject.get("CurrentBallRadius");
                    int currentBallDamage = (int) jsonObject.get("CurrentBallDamage");
                    BallColor currentColor = BallColor.getColorByIndex((int) jsonObject.get("CurrentColor"));
                    //TODO fare deserializzatore di array con generici
                    Set<Integer> radiusSet = new HashSet<>();
                    Set<Integer> damageSet = new HashSet<>();;
                    Set<BallColor> colorsSet = new HashSet<>();;
                    JSONArray radiusSetArray = (JSONArray) jsonObject.get("UnlockedRadius");
                    Iterator<Integer> iterator = radiusSetArray.iterator();
                    while (iterator.hasNext()) {
                        radiusSet.add(iterator.next());
                    }
                    JSONArray damageSetArray = (JSONArray) jsonObject.get("jsonUnlockedDamage");
                    Iterator<Integer> iterator1 = radiusSetArray.iterator();
                    while (iterator.hasNext()) {
                        damageSet.add(iterator1.next());
                    }
                    JSONArray colorsSetArray = (JSONArray) jsonObject.get("jsonUnlockedColors");
                    Iterator<Integer> iterator2 = radiusSetArray.iterator();
                    while (iterator.hasNext()) {
                        colorsSet.add(BallColor.getColorByIndex(iterator2.next()));
                    }

                    Player player = new PlayerFactoryImpl().completePlayer(name, score);
                    System.out.println(player.toString());

                } catch (IOException e) {
                    e.printStackTrace();
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                return null;
            }
        };
    }

    @Override
    public Serializator<PlayersCollection> playersCollectionSerializator() {
        return null;
    }

    @Override
    public Serializator<Player> securePlayerSerializator() {
        return null;
    }

    @Override
    public Serializator<PlayersCollection> securePlayersCollectionSerializator() {
        return new Serializator<PlayersCollection>() {

            @Override
            public JSONObject convertIntoJSONObject(PlayersCollection object) {
                return null;
            }

            @Override
            public void serialize(String path, PlayersCollection object) {

            }

            @Override
            public PlayersCollection deserialize(String path) {
                return null;
            }
        };
    }

    @Override
    public Serializator<Set<Pair<Integer, Integer>>> integerSetSerializator() {
        return null;
    }
}
