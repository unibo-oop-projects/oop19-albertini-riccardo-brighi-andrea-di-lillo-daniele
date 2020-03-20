package Model.Ball;

import elements2D.Point2D;

public interface BallFactory {

    /**
     *
     * @param startingPoint the point where is the ball after the creation
     * @return a ball at the @param startingPoint with radius 1 and damage 1
     */

    Ball standardBall(Point2D startingPoint);

    /**
     *
     * @param startingPoint the point where is the ball after the creation
     * @param radius the radius of the ball
     * @return a ball at the @param startingPoint with radius @param radius and damage 1
     */

    Ball notStandardRadiusBall(Point2D startingPoint, double radius);

    /**
     *
     * @param startingPoint the point where is the ball after the creation
     * @param damage the damage of the ball
     * @return a ball at the @param startingPoint with radius 1 and damage @param damage
     */

    Ball notStandardDamageBall(Point2D startingPoint, double damage);

    /**
     *
     * @param startingPoint the point where is the ball after the creation
     * @param radius the radius of the ball
     * @param damage the damage of the ball
     * @return a ball at the @param startingPoint with radius @param radius and damage @param damage
     */

    Ball notStandardRadiusDamageBall(Point2D startingPoint, double radius, double damage);

}
