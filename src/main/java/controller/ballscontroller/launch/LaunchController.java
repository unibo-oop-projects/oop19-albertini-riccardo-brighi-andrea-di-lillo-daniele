package controller.ballscontroller.launch;

import element2d.Vector2D;

public interface LaunchController {

    /**
     *
     * @param direction the direction of the launch
     * @throws IllegalArgumentException if the vector is null, arithmetic null or with yComponent <=0
     */

    void setVector(final Vector2D direction) throws IllegalArgumentException, ErroneousVectorException;


    /**
     * launch the balls
     * @throws IllegalStateException if there is no direction
     */
    void launch() throws IllegalStateException;

}
