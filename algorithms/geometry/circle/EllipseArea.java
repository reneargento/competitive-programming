package algorithms.geometry.circle;

/**
 * Created by Rene Argento on 07/12/26.
 */
public class EllipseArea {

    // semiMajorAxis: The longest distance from the center to the edge of the ellipse.
    // semiMinorAxis: The shortest distance from the center to the edge of the ellipse.
    private static double ellipseArea(double semiMajorAxis, double semiMinorAxis) {
        return Math.PI * semiMajorAxis * semiMinorAxis;
    }
}
