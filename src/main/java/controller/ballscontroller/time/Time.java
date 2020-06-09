package controller.ballscontroller.time;

@FunctionalInterface
public interface Time {

    double getElapsedTime(long interval,long elapsedTime);
}
