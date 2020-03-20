package Model.Ball;

import elements2D.Point2D;
import elements2D.Vector2D;
import elements2D.Vector2DImpl;

import java.util.Objects;
import java.util.function.Consumer;

public class BallFactoryImpl implements BallFactory {
    @Override
    public Ball standardBall(final Point2D startingPoint, final Consumer<Ball> movementUpdate) {
        final double radius=1;
        final double damage=1;
        return notStandardRadiusDamageBall(startingPoint,radius,damage,movementUpdate);
    }

    @Override
    public Ball notStandardRadiusBall(final Point2D startingPoint, final double radius, final Consumer<Ball> movementUpdate) {
        final double damage=1;
        return notStandardRadiusDamageBall(startingPoint,radius,damage,movementUpdate);
    }

    @Override
    public Ball notStandardDamageBall(final Point2D startingPoint, final double damage, final Consumer<Ball> movementUpdate) {
        final double radius=1;
        return notStandardRadiusDamageBall(startingPoint,radius,damage,movementUpdate);
    }

    @Override
    public Ball notStandardRadiusDamageBall(final Point2D startingPoint, final double radius, final double damage, final Consumer<Ball> movementUpdate) {
        return new Ball() {

            private double speed;
            private Point2D position=startingPoint;
            private Vector2D direction=new Vector2DImpl(0,0);

            @Override
            public double getRadius() {
                return radius;
            }

            @Override
            public double getSpeed() {
                return this.speed;
            }

            @Override
            public void incrementSpeed() {
                this.speed++;
            }

            @Override
            public double getDamage() {
                return damage;
            }

            @Override
            public Point2D getPosition() {
                return this.position;
            }

            @Override
            public Vector2D getDirection() {
                return this.direction;
            }

            @Override
            public void setDirection(Vector2D newDirection) throws NullPointerException {
                if(Objects.isNull(newDirection)){
                    throw new NullPointerException();
                }
                this.direction=newDirection.getNormalizedVector();
            }

            @Override
            public void moveByTime(long timeInterval) {
                this.moveByDistance(timeInterval*this.speed);
            }

            @Override
            public void moveByDistance(double distance) {
                this.position=this.position.sum(this.direction.getNormalizedVector().scalarMultiplication(distance));
                movementUpdate.accept(this);
            }

            @Override
            public void collision(Point2D centerPoint, Vector2D newDirection) throws IllegalArgumentException, NullPointerException {
                if(Objects.isNull(centerPoint)){
                    throw new NullPointerException();
                }
                final Vector2D subtraction=centerPoint.subtraction(position);
                if(subtraction.getNormalizedVector().equals(direction)){
                    throw new IllegalArgumentException();
                }
                this.setDirection(newDirection);
                this.moveByDistance(subtraction.getModulus());
            }
        };
    }
}
