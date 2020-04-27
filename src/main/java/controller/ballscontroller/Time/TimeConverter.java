package controller.ballscontroller.Time;

public interface TimeConverter {

    double getTimeFromMillisecondToSelected(double millisecond);

    double getTimeToMillisecondFromSelected(double time);
}
