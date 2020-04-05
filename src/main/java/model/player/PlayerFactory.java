package model.player;

public interface PlayerFactory {

    Player playerWithoutScore(String name);

    Player completePlayer(String name, int score);

}
