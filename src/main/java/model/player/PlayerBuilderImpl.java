package model.player;

import javafx.util.Pair;
import utility.BallColor;

import java.util.HashSet;
import java.util.Set;

public class PlayerBuilderImpl implements PlayerBuilder{

    /**
     * Initial damage of the standard ball.
     */
    private static final int INITIAL_DAMAGE = 1;
    /**
     * Initial radius of the standard ball.
     */
    private static final int INITIAL_RADIUS = 8;
    private int bestScore = 0;
    private String playerName = "";
    private int initialMoney = 0;
    private int lastScore = 0;
    private Set<BallColor> colors = new HashSet<>();
    private BallColor currentColor = BallColor.WHITE;
    private Set<Integer> unlockedRadius = new HashSet<>();
    private Set<Integer> unlockedDamage = new HashSet<>();
    private Pair<Integer, Integer> currentBall = new Pair<>(INITIAL_RADIUS, INITIAL_DAMAGE);

    @Override
    public PlayerBuilder setNamePlayer(final String name) {
        this.playerName = name.toUpperCase();
        return this;
    }

    @Override
    public PlayerBuilder setBestScore(final int bestScore) {
        this.bestScore = bestScore;
        return this;
    }

    @Override
    public PlayerBuilder setInitialMoney(final int money) {
        this.initialMoney = money;
        return this;
    }

    @Override
    public PlayerBuilder setLastScore(final int lastScore) {
        this.lastScore = lastScore;
        return this;
    }

    @Override
    public PlayerBuilder setUnlockedColors(final Set<BallColor> unlockedColors) {
        this.colors = unlockedColors;
        return this;
    }

    @Override
    public PlayerBuilder setUnlockedRadius(final Set<Integer> unlockedRadius) {
        this.unlockedRadius = unlockedRadius;
        return this;
    }

    @Override
    public PlayerBuilder setUnlockedDamage(final Set<Integer> unlockedDamage) {
        this.unlockedDamage = unlockedDamage;
        return this;
    }

    @Override
    public PlayerBuilder setCurrentBall(final Pair<Integer, Integer> currentBall) {
        this.currentBall = currentBall;
        return this;
    }

    @Override
    public PlayerBuilder setCurrentBallDamage(int damage) {
        this.currentBall = new Pair<>(this.currentBall.getKey(), damage);
        return this;
    }

    @Override
    public PlayerBuilder setCurrentBallRadius(int radius) {
        this.currentBall = new Pair<>(this.currentBall.getKey(), radius);
        return this;
    }

    @Override
    public PlayerBuilder setCurrentColor(BallColor color) {
        this.currentColor = color;
        return this;
    }

    @Override
    public Player build() {
        if(playerName.isEmpty())
            throw new IllegalStateException();
        if(!this.unlockedDamage.contains(currentBall.getKey())) {
            this.unlockedDamage.add(currentBall.getKey());
        }
        if(!this.unlockedRadius.contains((this.currentBall.getValue()))) {
            this.unlockedRadius.add(currentBall.getValue());
        }
        return new Player() {

            @Override
            public Pair<Integer, Integer> getCurrentBall() {
                return currentBall;
            }

            @Override
            public Set<BallColor> getColors() {
                return colors;
            }

            @Override
            public void setCurrentBall(final int radius, final int damage) {
                if (unlockedRadius.contains(radius) && unlockedRadius.contains(damage)) {
                    currentBall = new Pair<>(radius, damage);
                } else {
                    throw new IllegalStateException();
                }
            }

            @Override
            public void addNewColor(final BallColor newColor) {
                currentColor = newColor;
                colors.add(newColor);
            }

            @Override
            public BallColor getCurrentColor() {
                return currentColor;
            }

            @Override
            public void setCurrentColor(BallColor color) {
                if(this.getColors().contains(color)) {
                    currentColor = color;
                } else {
                    throw new IllegalStateException();
                }
            }

            @Override
            public Integer getCurrentBallRadius() {
                return currentBall.getKey();
            }

            @Override
            public Integer getCurrentBallDamage() {
                return currentBall.getValue();
            }

            @Override
            public Set<Integer> getUnlockedDamage() {
                return unlockedDamage;
            }

            @Override
            public Set<Integer> getUnlockedRadius() {
                return unlockedRadius;
            }

            @Override
            public void addUnlockedRadius(final int radius) {
                unlockedRadius.add(radius);
            }

            @Override
            public void addUnlockedDamage(final int damage) {
                unlockedRadius.add(damage);
            }

            @Override
            public int getCurrentMoney() {
                return initialMoney;
            }

            @Override
            public int getBestScore() {
                return bestScore;
            }

            @Override
            public String getName() {
                if(playerName.isEmpty()) {
                    throw new IllegalStateException();
                }
                return playerName;
            }

            @Override
            public void setName(final String name) {
                playerName = name.toUpperCase();
            }

            @Override
            public void addMoney(final int money) {
                initialMoney += money;
            }

            @Override
            public void useMoney(final int money) {
                initialMoney -= money;
            }

            @Override
            public boolean hasEnoughMoney(final int value) {
                return initialMoney >= value;
            }

            @Override
            public void modifyCurrentBallDamage(final int damage) {
                if (unlockedDamage.contains(damage)) {
                    currentBall = new Pair<>(currentBall.getKey(), damage);
                } else {
                    throw new IllegalArgumentException();
                }
            }

            @Override
            public void modifyCurrentBallRadius(final int radius) {
                if (unlockedRadius.contains(radius)) {
                    currentBall = new Pair<>(currentBall.getKey(), radius);
                } else {
                    throw new IllegalArgumentException();
                }
            }

            @Override
            public void setNewScore(final int newScore) {
                if (bestScore < newScore) {
                    bestScore = newScore;
                }
                lastScore = newScore;
            }

            @Override
            public int getLastScore() {
                return lastScore;
            }
        };
    }
}
