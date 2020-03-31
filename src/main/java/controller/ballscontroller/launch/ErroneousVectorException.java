package controller.ballscontroller.launch;

@Deprecated
public class ErroneousVectorException extends Exception {

    private static final long serialVersionUID = 1;

    @Override
    public String toString() {
        return "Erroneous vector for the launch";
    }
}
