package controllers.Ball.Launch;

import controllers.Ball.Pause;
import elements2D.Vector2D;

public interface LaunchController extends Pause {

    /**
     *
     * @param direction the direction of the launch
     * @throws IllegalArgumentException if the vector is null, arithmetic null or with yComponent <=0
     */

    void setVector(Vector2D direction) throws IllegalArgumentException;



    /**
     * launch the balls
     * @throws IllegalStateException if there is no direction
     */
    void launch() throws IllegalStateException;

}
