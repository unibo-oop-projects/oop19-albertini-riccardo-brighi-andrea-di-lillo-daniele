package controller.ballscontroller.time;

@FunctionalInterface
public interface Time {

    /**
     * @param interval    the abstract interval
     * @param elapsedTime the real interval
     * @return the selected type of interval
     */
    double getElapsedTime(long interval, long elapsedTime);
}
