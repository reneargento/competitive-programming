package algorithms.geometry.quadrilateral.trapezium;

public class TrapeziumArea {

    private static double trapeziumArea(double parallelEdgeLength1, double parallelEdgeLength2, double height) {
        return 0.5 * (parallelEdgeLength1 + parallelEdgeLength2) * height;
    }
}
