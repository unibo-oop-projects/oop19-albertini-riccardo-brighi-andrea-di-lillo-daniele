package Model.Player;

import Model.Ball.Ball;
import Model.Ball.BallBuilder;
import javafx.util.Pair;

import java.util.List;
import java.util.Optional;

public class PlayerBuilderImpl implements PlayerBuilder{

    private String name;
    private Optional<Integer> score;
    private List<Ball> listBalls;
    private Optional<Ball> currentBall;
    private Optional<Integer> initialMoney;

    public PlayerBuilderImpl(String name){
     this.name = name;
    }

    @Override
    public Player build() {
        return new Player(){

            private static final long serialVersionUID = 2L;
            private int bestScore;
            private String name;
            private List<Pair<Integer, Integer>> unlockedBalls;
            private Pair<Integer, Integer> currentBall;
            @Override
            public Ball getCurrentBall() {
                return null;
            }

            @Override
            public void setCurrentBall(Ball ball) {

            }

            @Override
            public List<Ball> getUnlockedBalls() {
                return null;
            }

            @Override
            public void addUnlockedBall(Ball ball) {

            }

            @Override
            public int getCurrentMoney() {
                return 0;
            }

            @Override
            public int getBestScore() {
                return 0;
            }

            @Override
            public String getName() {
                return null;
            }

            @Override
            public void setName(String name) {

            }

            @Override
            public void addMoney(int money) {

            }

            @Override
            public void useMoney(int money) {

            }

            @Override
            public void setNewBestScore(int bestScore) {

            }

            @Override
            public void setNewScore(int newScore) {

            }
        };
    }

    @Override
    public PlayerBuilder setScore(int score) {
        this.score = Optional.of(score);
        return this;
    }

    @Override
    public PlayerBuilder setListBalls(List<Ball> balls) {
        this.listBalls = balls;
        return this;
    }

    @Override
    public PlayerBuilder setInitialMoney(int money) {
        this.initialMoney = Optional.of(money);
        return this;
    }

    @Override
    public PlayerBuilder setCurrentBall(Ball ball) {
        this.currentBall = Optional.of(ball);
        return null;
    }

    @Override
    public PlayerBuilder setName(String name) {
        this.name = name;
        return this;
    }


}
