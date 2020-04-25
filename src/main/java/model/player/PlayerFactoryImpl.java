package model.player;

import javafx.util.Pair;
import model.ball.Ball;
import utility.BallColor;
import view.ball.BallViewFactory;

import java.awt.*;
import java.io.Serializable;
import java.util.List;

/**
 * Implementation of the interface PlayerFactory that implements Serializable, in order to be used inside
 * Serializable object.
 */
public class PlayerFactoryImpl implements PlayerFactory, Serializable {

    private static final long serialVersionUID = 1L;
    //TODO chiamarlo standardPlayer
    @Override
    public Player standardPlayer(String name) {
        return completePlayer(name, 0);
    }

    @Override
    public Player completePlayer(String pName, int score) {
        return new Player(){

            private static final long serialVersionUID = 2L;
            private int bestScore = score;
            private String name = pName;
            private int money = 0;
            private List<BallColor> colors;
            private List<Pair<Integer, Integer>> unlockedBalls;
            private Pair<Integer, Integer> currentBall;
            private int lastScore = 0;

            @Override
            public Pair<Integer, Integer> getCurrentBall() {
                return this.currentBall;
            }

            @Override
            public List<BallColor> getColors(){
                return this.colors;
            }

            @Override
            public void setCurrentBall(Pair<Integer, Integer> ball) {

            }

            @Override
            public List<Pair<Integer, Integer>> getUnlockedBalls() {
                return this.unlockedBalls;
            }

            @Override
            public void addUnlockedBall(Pair<Integer, Integer> ball) {
                this.unlockedBalls.add(ball);
            }

            @Override
            public int getCurrentMoney() {
                return this.money;
            }

            @Override
            public int getBestScore() {
                return this.bestScore;
            }

            @Override
            public String getName() {
                return this.name;
            }

            @Override
            public void setName(String name) {
                this.name = name;
            }

            @Override
            public void addMoney(int money) {
                this.money += money;
            }

            @Override
            public void useMoney(int money) {
                this.money -= money;
            }

            @Override
            public void setNewScore(int newScore) {
                if(this.bestScore < newScore)
                    this.bestScore = newScore;
                this.lastScore = newScore;
            }

            @Override
            public int getLastScore() {
                return this.lastScore;
            }
        };
    }
}
