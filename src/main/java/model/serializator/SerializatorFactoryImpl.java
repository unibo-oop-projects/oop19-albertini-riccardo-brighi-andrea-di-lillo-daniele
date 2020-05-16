package model.serializator;

import javafx.util.Pair;
import model.jsonBuilder.JSONObjectBuilder;
import model.jsonBuilder.JSONObjectBuilderImpl;
import model.player.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import utility.BallColor;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.*;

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
                        .put("BestScore", (Integer)player.getBestScore())
                        .put("LastScore", (Integer)player.getLastScore())
                        .put("Money", (Integer)player.getCurrentMoney())
                        .put("CurrentBallRadius", (Integer)player.getCurrentBallRadius())
                        .put("CurrentBallDamage", (Integer)player.getCurrentBallDamage())
                        .put("CurrentColor", (Integer)player.getCurrentColor().getIndex())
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
            public Player deserializeJSONObject(JSONObject jsonObject) {
                String name = (String) jsonObject.get("Name");
                int score = ((Long) jsonObject.get("BestScore")).intValue();
                int lastScore = ((Long) jsonObject.get("LastScore")).intValue();
                int money = ((Long) jsonObject.get("Money")).intValue();
                int currentBallRadius = ((Long) jsonObject.get("CurrentBallRadius")).intValue();
                int currentBallDamage = ((Long) jsonObject.get("CurrentBallDamage")).intValue();
                BallColor currentColor = BallColor.getColorByIndex(((Long) jsonObject.get("CurrentColor")).intValue());
                //TODO fare deserializzatore di array con generici
                Set<Integer> radiusSet = new HashSet<>();
                Set<Integer> damageSet = new HashSet<>();
                Set<BallColor> colorsSet = new HashSet<>();
                JSONArray radiusSetArray = (JSONArray) jsonObject.get("UnlockedRadius");
                Iterator<Long> iterator = radiusSetArray.iterator();
                while (iterator.hasNext()) {
                    radiusSet.add(((Long)iterator.next()).intValue());
                }
                JSONArray damageSetArray = (JSONArray) jsonObject.get("UnlockedDamage");
                Iterator<Long> iterator1 = damageSetArray.iterator();
                while (iterator1.hasNext()) {
                    damageSet.add(((Long)iterator1.next()).intValue());
                }
                JSONArray colorsSetArray = (JSONArray) jsonObject.get("UnlockedColors");
                Iterator<Long> iterator2 = colorsSetArray.iterator();
                while (iterator2.hasNext()) {
                    colorsSet.add(BallColor.getColorByIndex(((Long)iterator2.next()).intValue()));
                }

                Player player = new PlayerBuilderImpl().setNamePlayer(name)
                                                        .setBestScore(score)
                                                        .setCurrentBall(new Pair<>(currentBallRadius, currentBallDamage))
                                                        .setInitialMoney(money)
                                                        .setLastScore(lastScore)
                                                        .setUnlockedColors(colorsSet)
                                                        .setUnlockedDamage(damageSet)
                                                        .setUnlockedRadius(radiusSet)
                                                        .setCurrentColor(currentColor)
                                                        .build();
                System.out.println(player.toString());
                return player;
            }

            @Override
            public Optional<Player> deserialize(String path) {
                JSONParser parser = new JSONParser();

                try (Reader reader = new FileReader(path)) {

                    JSONObject jsonObject = (JSONObject) parser.parse(reader);

                    return Optional.of(this.deserializeJSONObject(jsonObject));

                } catch (Exception e) {
                    e.printStackTrace();
                    return Optional.empty();
                }
            }
        };
    }

    @Override
    public Serializator<PlayersCollection> playersCollectionSerializator() {
        return new Serializator<PlayersCollection>() {
            @Override
            public JSONObject convertIntoJSONObject(PlayersCollection object) {
                JSONObjectBuilder jsonObjectBuilder = new JSONObjectBuilderImpl();
                jsonObjectBuilder.put("CurrentPlayer", object.getCurrentPlayerName());
                JSONArray jsonPlayers = new JSONArray();
                object.getPlayers().get().forEach(i -> {
                    jsonPlayers.add(playerSerializator().convertIntoJSONObject(i));
                });
                jsonObjectBuilder.put("Players", jsonPlayers);
                return jsonObjectBuilder.build();
            }

            @Override
            public void serialize(String path, PlayersCollection object) {
                JSONObject jo = convertIntoJSONObject(object);
                try {
                    FileWriter file = new FileWriter(path);
                    file.write(jo.toJSONString());
                    file.close();
                } catch (IOException e) {
                    //TODO file non trovato
                    e.printStackTrace();
                }
            }

            @Override
            public PlayersCollection deserializeJSONObject(JSONObject object) {
                PlayersCollection pc = new PlayersCollectionImpl();
                Serializator<Player> playerSerializator = new SerializatorFactoryImpl().playerSerializator();
                String name = (String) object.get("CurrentPlayer");
                List<Player> playersList = new ArrayList<>();;
                JSONArray playersListArray = (JSONArray) object.get("Players");
                Iterator<JSONObject> iterator = playersListArray.iterator();
                while (iterator.hasNext()) {
                    playersList.add(playerSerializator.deserializeJSONObject(iterator.next()));
                }
                pc.setCurrentPlayer(name);
                pc.setPlayers(playersList);
                return pc;
            }

            @Override
            public Optional<PlayersCollection> deserialize(String path) {
                JSONParser parserDes = new JSONParser();
                try (Reader reader = new FileReader(path)) {
                    JSONObject jsonObject = (JSONObject) parserDes.parse(reader);
                    return Optional.of(this.deserializeJSONObject(jsonObject));
                } catch (Exception e) {
                    e.printStackTrace();
                    return Optional.empty();
                }
            }
        };
    }

    @Override
    public Serializator<Player> securePlayerSerializator() {
        return null;
    }

    @Override
    public Serializator<PlayersCollection> securePlayersCollectionSerializator() {
        return new SecurePlayersSerializator(this.playersCollectionSerializator());
    }

}
