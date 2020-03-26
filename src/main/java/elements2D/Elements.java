package elements2D;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
     * @param places the number of digit after the ,
     * @throws IllegalArgumentException if the place is minus of 0
     * @return the value rounded
     */
    public static double round(double value, int places) throws IllegalArgumentException {
        if (places < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
