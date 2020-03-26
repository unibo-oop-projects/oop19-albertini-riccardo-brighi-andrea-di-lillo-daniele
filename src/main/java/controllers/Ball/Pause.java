package controllers.Ball;

public interface Pause {

    /**
     * start it
     */

    void start();

    /**
     * restart it
     */

    void restart();

    /**
     * pause it
     */

    void pause();

    /**
     *
     * @return true if it's in pause else false
     */

    boolean isPause();

    /**
     *
     * @return true if it's over else false
     */

    boolean isOver();
}
