package model.player;

import model.items.UnlockedItems;
import model.items.UnlockedItemsImpl;
import utility.BallColor;
import utility.Counter;
import utility.CounterFactoryInteger;

import java.util.Optional;
import java.util.Set;

public class PlayerBuilderImpl implements PlayerBuilder{

    /**
     * Initial radius of the standard ball.
     */
    private static final int INITIAL_RADIUS = 8;
    /**
     * Initial color of the standard ball.
     */
    private static final BallColor INITIAL_COLOR = BallColor.WHITE;

    private int bestScore = 0;
    private String playerName = "";
    private int initialMoney = 0;
    private int lastScore = 0;
    private Optional<Counter<Integer>> damage = Optional.empty();
    private Optional<UnlockedItems<BallColor>> unlockedColors = Optional.empty();
    private Optional<UnlockedItems<Integer>> unlockedRadius = Optional.empty();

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
    public PlayerBuilder setUnlockedColors(final BallColor color, final Set<BallColor> unlockedColors) {
        this.unlockedColors = Optional.of(new UnlockedItemsImpl<>(color, unlockedColors));
        return this;
    }

    @Override
    public PlayerBuilder setUnlockedRadius(final Integer radius, final Set<Integer> unlockedRadius) {
        this.unlockedRadius = Optional.of(new UnlockedItemsImpl<>(radius, unlockedRadius));
        return this;
    }

    @Override
    public PlayerBuilder setDamage(int damage) {
        this.damage = Optional.of(new CounterFactoryInteger().standardCounterFromValue(damage));
        return this;
    }

    @Override
    public Player build() {
        if(this.playerName.isEmpty())
            throw new IllegalStateException();

        if(this.unlockedColors.isEmpty()) {
            this.unlockedColors = Optional.of(new UnlockedItemsImpl<>(BallColor.WHITE));
        }
        if(this.unlockedRadius.isEmpty()) {
            this.unlockedRadius = Optional.of(new UnlockedItemsImpl<>(INITIAL_RADIUS));
        }
        if(damage.isEmpty()) {
            this.damage = Optional.of(new CounterFactoryInteger().standardCounter());
        }

        return new Player() {

            @Override
            public Set<BallColor> getColors() {
                return unlockedColors.get().getItems();
            }

            @Override
            public void addNewColor(final BallColor newColor) {
                unlockedColors.get().addItem(newColor);
            }

            @Override
            public BallColor getCurrentColor() {
                return unlockedColors.get().getCurrentItem();
            }

            @Override
            public void setCurrentColor(BallColor color) {
                unlockedColors.get().setCurrentItem(color);
            }

            @Override
            public Integer getCurrentBallRadius() {
                return unlockedRadius.get().getCurrentItem();
            }

            @Override
            public Integer getCurrentBallDamage() {
                return damage.get().getValue();
            }

            @Override
            public Set<Integer> getUnlockedRadius() {
                return unlockedRadius.get().getItems();
            }

            @Override
            public void addUnlockedRadius(final int radius) {
                unlockedRadius.get().addItem(radius);
            }

            @Override
            public void incrementDamage() {
                damage.get().increment();
            }

            @Override
            public boolean hasEnoughMoney(int price) {
                return initialMoney >= price;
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
            public void addMoney(final int money) {
                initialMoney += money;
            }

            @Override
            public void useMoney(final int money) {
                initialMoney -= money;
            }

            @Override
            public void modifyCurrentBallRadius(final int radius) {
                unlockedRadius.get().setCurrentItem(radius);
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
