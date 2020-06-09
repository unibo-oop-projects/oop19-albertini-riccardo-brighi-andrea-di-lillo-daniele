package controller.ballscontroller.time;

public interface TimeConverter {

    double getTimeFromMillisecondToSelected(double millisecond);

    double getTimeToMillisecondFromSelected(double time);
}
