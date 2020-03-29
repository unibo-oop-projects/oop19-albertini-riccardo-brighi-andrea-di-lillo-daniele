package Model.Ball;

import Utility.*;
import elements2D.Point2D;
import elements2D.Vector2D;
import elements2D.Elements;

import java.util.Objects;
import java.util.Optional;

public class BallBuilderImpl implements BallBuilder {

    private double radius = 1;
    private int damage = 1;
    private int startSpeed = 1;
    final private Source<Ball> movementUpdate = new SourceImpl<>();
    final private Source<Ball> stopUpdate = new SourceImpl<>();
    private Point2D startPosition;

    @Override
    public Ball build() {
        if (Objects.isNull(startPosition)) {
            throw new IllegalStateException();
        }
        return new Ball() {

            private Counter speed = new CounterImpl(startSpeed);
            private Point2D position = startPosition;
            private Vector2D direction = Elements.VECTOR_NULL;
            private Optional<Point2D> destination = Optional.empty();

            @Override
            public double getRadius() {
                return radius;
            }

            @Override
            synchronized public double getSpeed() {
                return direction.isNullVector() ? 0 : speed.getValue();
            }

            @Override
            synchronized public void incrementSpeed() {
                this.speed.increment();
            }

            @Override
            public int getDamage() {
                return damage;
            }

            @Override
            synchronized public Point2D getPosition() {
                return this.position;
            }

            @Override
            synchronized public Vector2D getDirection() {
                return this.direction;
            }

            @Override
            synchronized public void setDirection(Vector2D newDirection) throws IllegalArgumentException {
                if (Objects.isNull(newDirection)) {
                    throw new IllegalArgumentException();
                }
                if (!this.direction.equals(newDirection)) {
                    this.direction = newDirection;
                    if (this.direction.isNullVector()) {
                        this.speed.reset();
                        stopUpdate.notifyObservers(this);
                    } else {
                        this.direction = this.direction.getNormalizedVector();
                    }
                }
            }

            @Override
            synchronized public boolean isStationary() {
                return this.direction.isNullVector();
            }

            @Override
            synchronized public void moveByTime(long timeInterval) {
                this.moveByDistance(timeInterval * this.getSpeed());
            }

            @Override
            synchronized public void moveByDistance(double distance) {
                if (destination.isPresent()) {
                    Vector2D difference = destination.get().subtraction(this.position);
                    if (difference.hasSameNormalizedVector(this.direction) && difference.getModulus() <= distance) {
                        this.move(difference);
                        this.setDirection(Elements.VECTOR_NULL);
                        this.destination = Optional.empty();
                    }
                }
                this.move(this.direction.scalarMultiplication(distance));
            }

            private void move(Vector2D distance) {
                if (!distance.isNullVector()) {
                    this.position = this.position.sum(distance);
                    movementUpdate.notifyObservers(this);
                }
            }

            @Override
            synchronized public void collision(Point2D centerPoint, Vector2D newDirection) throws IllegalArgumentException {
                if (Objects.isNull(centerPoint) || Objects.isNull(newDirection)) {
                    throw new IllegalArgumentException();
                }
                if (!centerPoint.equals(this.position)) {
                    Vector2D distance = this.position.subtraction(centerPoint);
                    if (distance.isNullVector() || direction.isNullVector() || !distance.hasSameNormalizedVector(this.direction)) {
                        throw new IllegalArgumentException();
                    }
                    this.position = centerPoint;
                    this.setDirection(newDirection);
                    this.moveByDistance(distance.getModulus());
                }
            }

            @Override
            synchronized public void setDestination(Point2D destination) {
                if (this.position.equals(destination)) {
                    this.setDirection(Elements.VECTOR_NULL);
                } else {
                    this.destination = Optional.of(destination);
                }
            }
        };
    }

    @Override
    public BallBuilder setRadius(double radius) throws IllegalArgumentException {
        if (radius <= 0) {
            throw new IllegalArgumentException();
        }
        this.radius = radius;
        return this;
    }

    @Override
    public BallBuilder setDamage(int damage) throws IllegalArgumentException {
        if (damage <= 0) {
            throw new IllegalArgumentException();
        }
        this.damage = damage;
        return this;
    }

    @Override
    public BallBuilder setStartSpeed(int startSpeed) throws IllegalArgumentException {
        if (startSpeed <= 0) {
            throw new IllegalArgumentException();
        }
        this.startSpeed = startSpeed;
        return this;
    }

    @Override
    public BallBuilder setStartPosition(Point2D startPosition) throws IllegalArgumentException {
        if (Objects.isNull(startPosition)) {
            throw new IllegalArgumentException();
        }
        this.startPosition = startPosition;
        return this;
    }

    @Override
    public BallBuilder addMovementObserver(Observer<Ball> observer) throws IllegalArgumentException {
        if (Objects.isNull(observer)) {
            throw new IllegalArgumentException();
        }
        this.movementUpdate.addObserver(observer);
        return this;
    }

    @Override
    public BallBuilder addStopObserver(Observer<Ball> observer) {
        if (Objects.isNull(observer)) {
            throw new IllegalArgumentException();
        }
        this.stopUpdate.addObserver(observer);
        return this;
    }
}
