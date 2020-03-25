package elements2D;

public class Elements {

    /**
     * the arithmetic null vector
     */
    public static final Vector2D VECTOR_NULL = new Vector2DImpl(0, 0);

    /**
     * the origin point
     */
    public static final Point2D ORIGIN = new Point2DImpl(0, 0);

    /**
     * @param value     the value to round
     * @param precision the number of digit after the ,
     * @return the value rounded
     */
    public static double round(double value, int precision) {
        return Math.round(value * Math.pow(10, precision)) * Math.pow(10, -precision);
    }
}
