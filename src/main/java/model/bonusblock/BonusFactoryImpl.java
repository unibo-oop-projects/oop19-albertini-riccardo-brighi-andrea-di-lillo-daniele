package model.bonusblock;

import element.Point2D;
import org.tinylog.Logger;
import utility.Observer;
import utility.Source;
import utility.SourceImpl;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

public class BonusFactoryImpl implements BonusFactory {

    private final Map<BonusType, Observer<BonusBlock>> map;

    /**
     * Bonus that can be created.
     */
    public enum BonusType implements BonusEnum {
        /**
         * Coin bonus.
         */
        COIN(15, "coin", true),

        /**
         * Add an additional ball, bonus.
         */
        ADDBALL(10, "add_ball", true),

        /**
         * hit the row of the block.
         */
        HORIZONTAL(10, "horizontal_row (1)", false),

        /**
         * hiw the column of the block.
         */
        VERTICAL(10, "vertical-row", false);

        private final double radius;
        private final String img;
        private final boolean instatDelete;

        BonusType(final double radius, final String img, final boolean instatDelete) {
            this.radius = radius;
            this.img = img;
            this.instatDelete = instatDelete;
        }

        public static BonusType getBonusByIndex(final int index) {
            switch (index) {
                case 0:
                    return COIN;
                case 1:
                    return ADDBALL;
                case 2:
                    return HORIZONTAL;
                case 3:
                    return VERTICAL;
                default:
                    throw new IndexOutOfBoundsException();
            }
        }

        @Override
        public double getRadius() {
            return this.radius;
        }

        @Override
        public String getImg() {
            return this.img;
        }

        @Override
        public boolean isInstatDelete() {
            return this.instatDelete;
        }
    }

    public BonusFactoryImpl(final Map<BonusType, Observer<BonusBlock>> mapPassed) {
        this.map = mapPassed;
    }

    @Override
    public BonusBlock random(final Point2D pos) {
        legalPosition(pos);
        return createBonus(BonusType.getBonusByIndex(new Random().nextInt(BonusType.values().length)), pos);
    }

    @Override
    public BonusBlock coin(final Point2D pos) {
        return createBonus(BonusType.COIN, pos);
    }

    @Override
    public BonusBlock addBall(final Point2D pos) {
        return createBonus(BonusType.ADDBALL, pos);
    }

    @Override
    public BonusBlock horizontal(final Point2D pos) {
        return createBonus(BonusType.HORIZONTAL, pos);
    }

    @Override
    public BonusBlock vertical(final Point2D pos) {
        return createBonus(BonusType.VERTICAL, pos);
    }

    private BonusBlock createBonus(final BonusType b, final Point2D pos) {

        final Source<BonusBlock> sourcec = new SourceImpl<>();
        sourcec.addObserver(map.get(b));

        return new BonusBlock() {

            private Point2D position = pos;
            private final BonusType type = b;
            private final Source<BonusBlock> source = sourcec;

            @Override
            public void setPosition(final Point2D p) {
                this.position = p;
            }

            @Override
            public Point2D getPosition() {
                return this.position;
            }

            @Override
            public double getRadius() {
                return this.type.getRadius();
            }

            @Override
            public boolean isInstatDelete() {
                return this.type.isInstatDelete();
            }

            @Override
            public String getImg() {
                return this.type.getImg();
            }

            @Override
            public void hitted() {
                this.source.notifyObservers(this);
            }
        };
    }

    private void legalPosition(Point2D pos){
        if (Objects.isNull(pos)) {
            Logger.error("Posizione del blocco bonus non valida.");
            throw new IllegalStateException();
        }
    }
}
