/**
 * model.player is the Main Package of Players classes consisted with three
 * interfaces and two
 * implemented classes:
 * <ul>
 * <li>
 *  Player: is the Player interfaces, that model the Player entity
 * </li>
 * <li>
 *     PlayerFactory: is the simple factory used to create Players object
 * </li>
 * <li>
 *     PlayersCollection: is the collection class that manage all the Players
 *     created and saved
 * </li>
 * </ul>
 */
package model.player;

import javafx.util.Pair;
import utility.BallColor;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Implementation of the interface PlayerFactory that implements Serializable,
 * in order to be used inside
 * Serializable object.
 */
public class PlayerFactoryImpl implements PlayerFactory, Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * Initial damage of the standard ball.
     */
    private static final int INITIAL_DAMAGE = 1;
    /**
     * Initial radius of the standard ball.
     */
    private static final int INITIAL_RADIUS = 8;

    /**
     * @param name name of the player
     * @return the Player created
     */
    @Override
    public Player standardPlayer(final String name) {
        return completePlayer(name, 0);
    }

    /**
     * @param pName define the Player name we want to creat
     * @param score amount of initial score
     * @return the Player created
     */
    @Override
    public Player completePlayer(final String pName, final int score) {
        Pair<Integer, Integer> firstPair =
                new Pair<>(INITIAL_RADIUS, INITIAL_DAMAGE);
        Set<Integer> firstRadiusSet = new HashSet<>();
        firstRadiusSet.add(INITIAL_RADIUS);
        Set<Integer> firstDamageSet = new HashSet<>();
        firstDamageSet.add(INITIAL_DAMAGE);
        Set<BallColor> firstColorsList = new HashSet<>();
        firstColorsList.add(BallColor.WHITE);
        return new Player() {
            private static final long serialVersionUID = 2L;
            private int bestScore = score;
            private String name = pName;
            private int money = 0;
            private int lastScore = 0;
            private Set<BallColor> colors = firstColorsList;
            private BallColor currentColor = BallColor.WHITE;
            private Set<Integer> unlockedRadius = firstRadiusSet;
            private Set<Integer> unlockedDamage = firstDamageSet;
            /**
             * Pair with key equals to radius, value equals to damage
             */
            private Pair<Integer, Integer> currentBall = firstPair;

            @Override
            public Pair<Integer, Integer> getCurrentBall() {
                return this.currentBall;
            }

            @Override
            public Set<BallColor> getColors() {
                return this.colors;
            }

            @Override
            public void setCurrentBall(final int radius, final int damage) {
                if (this.unlockedRadius.contains(radius) && this.unlockedRadius.contains(damage)) {
                    this.currentBall = new Pair<>(radius, damage);
                } else {
                    throw new IllegalStateException();
                }
            }

            @Override
            public void addNewColor(final BallColor newColor) {
                this.currentColor = newColor;
                this.colors.add(newColor);
            }

            @Override
            public BallColor getCurrentColor() {
                return this.currentColor;
            }

            @Override
            public Integer getCurrentBallRadius() {
                return this.currentBall.getKey();
            }

            @Override
            public Integer getCurrentBallDamage() {
                return this.currentBall.getValue();
            }

            @Override
            public Set<Integer> getUnlockedDamage() {
                return this.unlockedDamage;
            }

            @Override
            public Set<Integer> getUnlockedRadius() {
                return this.unlockedRadius;
            }

            @Override
            public void addUnlockedRadius(final int radius) {
                this.unlockedRadius.add(radius);
            }

            @Override
            public void addUnlockedDamage(final int damage) {
                this.unlockedRadius.add(damage);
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
            public void setName(final String name) {
                this.name = name;
            }

            @Override
            public void addMoney(final int money) {
                this.money += money;
            }

            @Override
            public void useMoney(final int money) {
                this.money -= money;
            }

            @Override
            public boolean hasEnoughMoney(final int value) {
                return this.money >= value;
            }

            @Override
            public void modifyCurrentBallDamage(final int damage) {
                if (this.unlockedDamage.contains(damage)) {
                    this.currentBall = new Pair<>(this.currentBall.getKey(), damage);
                } else {
                    throw new IllegalArgumentException();
                }
            }

            @Override
            public void modifyCurrentBallRadius(final int radius) {
                if (this.unlockedRadius.contains(radius)) {
                    this.currentBall = new Pair<>(this.currentBall.getKey(), radius);
                } else {
                    throw new IllegalArgumentException();
                }
            }

            @Override
            public void setNewScore(final int newScore) {
                if (this.bestScore < newScore) {
                    this.bestScore = newScore;
                }
                this.lastScore = newScore;
            }

            @Override
            public int getLastScore() {
                return this.lastScore;
            }
        };
    }
}
