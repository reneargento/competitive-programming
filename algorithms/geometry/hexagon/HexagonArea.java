package algorithms.geometry.hexagon;

/**
 * Created by Rene Argento on 13/12/26.
 */
// Computes the area of a regular hexagon
public class HexagonArea {

    private static double hexagonArea(double hexagonSideLength) {
        return (3.0 * Math.sqrt(3.0)) / 2.0 * (hexagonSideLength * hexagonSideLength);
    }
}
