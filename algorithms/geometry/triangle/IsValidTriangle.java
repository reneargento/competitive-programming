package algorithms.geometry.triangle;

public class IsValidTriangle {

    private static boolean isValidTriangle(double edgeLength1, double edgeLength2, double edgeLength3) {
        return (edgeLength1 + edgeLength2 > edgeLength3)
                && (edgeLength1 + edgeLength3 > edgeLength2)
                && (edgeLength2 + edgeLength3 > edgeLength1);
    }
}
