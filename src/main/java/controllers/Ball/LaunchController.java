package controllers.Ball;

import elements2D.Vector2D;

public interface LaunchController {

    /**
     *
     * @param direction the direction of the launch
     * @throws IllegalArgumentException if the vector is null, arithmetic null or with yComponent <=0
     */

    void setVector(Vector2D direction) throws IllegalArgumentException;

    /**
     * restart the launch
     */

    void restart();

    /**
     * pause the launch
     */

    void pause();

    /**
     *
     * @return true if the launch is in pause else false
     */

    boolean isPause();

    /**
     * launch the balls
     * @throws IllegalStateException if there is no direction
     */
    void launch() throws IllegalStateException;

    /**
     *
     * @return true if the launch is over else false
     */

    boolean isLaunchOver();

}
