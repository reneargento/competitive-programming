package algorithms.geometry.hexagon;

/**
 * Created by Rene Argento on 13/12/26.
 */
// Computes the radius of an inscribed circle in a regular hexagon
public class InscribedCircleRadius {

    private static double inscribedCircleRadius(double hexagonSideLength) {
        return Math.sqrt(3.0) / 2.0 * hexagonSideLength;
    }
}
