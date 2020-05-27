package utility;

public class ViewChangeDimension {

    private static Source v = new SourceImpl<Double>();

    private ViewChangeDimension() { }

    public static Source<Double> getViewChangeObject() {
        return v;
    }

    public static void notifyNewDimension(final double newDimension) {
        v.notifyObservers(newDimension);
    }

}
