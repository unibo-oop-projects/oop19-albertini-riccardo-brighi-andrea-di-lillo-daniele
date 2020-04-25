package controller.ballscontroller;

@FunctionalInterface
public interface Time {

    double getElapsedTime(long interval,long elapsedTime);
}
