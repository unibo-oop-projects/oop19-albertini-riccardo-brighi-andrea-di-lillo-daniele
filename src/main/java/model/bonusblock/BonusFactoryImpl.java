package model.bonusblock;

import element.Point2D;
import utility.Observer;
import utility.Source;
import utility.SourceImpl;

import java.util.Map;
import java.util.Random;

public class BonusFactoryImpl implements BonusFactory {

    private final Map<BonusType, Observer<BonusBlock>> map;

    public enum BonusType implements BonusEnum {
        COIN(15, "coin"),
        ADDBALL(10, "add_ball"),
        HORIZONTAL(10, "horizontal_row (1)"),
        VERTICAL(10, "vertical-row");

        private double radius;
        private String img;

        BonusType(final double radius, final String img) {
            this.radius = radius;
            this.img = img;
        }

        public static BonusType getBonusByIndex(final int index) {
            switch (index) {
                case 0: {
                    return COIN;
                }
                case 1: {
                    return ADDBALL;
                }
                case 2: {
                    return HORIZONTAL;
                }
                case 3: {
                    return VERTICAL;
                }
                default: {
                    throw new IndexOutOfBoundsException();
                }
            }
        }

        public double getRadius() {
            return this.radius;
        }

        public String getImg() {
            return this.img;
        }
    }

    public BonusFactoryImpl(Map<BonusType, Observer<BonusBlock>> mapPassed) {
        this.map = mapPassed;
    }

    @Override
    public BonusBlock random(final Point2D pos) {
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
            public BonusEnum getType() {
                return this.type;
            }

            @Override
            public void hitted() {
                this.source.notifyObservers(this);
            }
        };
    }

}
