package model.bonusBlock;

import element.Point2D;
import utility.Observer;
import utility.Source;
import utility.SourceImpl;

import java.util.Map;
import java.util.Random;

public class BonusFactoryImpl implements BonusFactory {

    private final Map<bonusType, Observer<BonusBlock>> map;

    public enum bonusType implements BonusType {
        COIN(15, "coin"),
        ADDBALL(10, "add_ball"),
        HORIZONTAL(10, "horizontal_row (1)"),
        VERTICAL(10, "vertical-row");

        private double radius;
        private String img;

        private bonusType(double radius, String img) {
            this.radius = radius;
            this.img = img;
        }

        public static bonusType getBonusByIndex(final int index) {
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
            }
            throw new IndexOutOfBoundsException();
        }

        public double getRadius() {
            return this.radius;
        }

        public String getImg() {
            return this.img;
        }

    }

    ;

    public BonusFactoryImpl(Map<bonusType, Observer<BonusBlock>> map) {
        this.map = map;
    }

    @Override
    public BonusBlock random(Point2D pos) {
        return createBonus(bonusType.getBonusByIndex(new Random().nextInt(bonusType.values().length)), pos);
    }

    @Override
    public BonusBlock coin(Point2D pos) {
        return createBonus(bonusType.COIN, pos);
    }

    @Override
    public BonusBlock addBall(Point2D pos) {
        return createBonus(bonusType.ADDBALL, pos);
    }

    @Override
    public BonusBlock horizontal(Point2D pos) {
        return createBonus(bonusType.HORIZONTAL, pos);
    }

    @Override
    public BonusBlock vertical(Point2D pos) {
        return createBonus(bonusType.VERTICAL, pos);
    }

    private BonusBlock createBonus(bonusType b, Point2D pos) {

        return new BonusBlock() {

            private Point2D position;
            private bonusType type;
            private Source<BonusBlock> source = new SourceImpl<>();

            {
                this.position = pos;
                this.type = b;
                this.source.addObserver(map.get(b));
            }

            @Override
            public void setPosition(Point2D p) {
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
            public BonusType getType () {
                return this.type;
            }

            @Override
            public void hitted() {
                this.source.notifyObservers(this);
            }
        };
    }

}
