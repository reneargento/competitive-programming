package algorithms.geometry.triangle;

public class AngleGivenSideLengths {

    // Computes the angle between points A-B-C, assuming sideLength1 is the length of A-B and sideLength2 is the length of B-C
    // Uses the law of cosines c^2 = a^2 + b^2 - 2 * a * b * cos(C)
    private static double angleInRadiansGivenSideLengths(double sideLength1, double sideLength2, double sideLength3) {
        double squaredLengths = (sideLength1 * sideLength1) + (sideLength2 * sideLength2) - (sideLength3 * sideLength3);
        return Math.acos(squaredLengths / (2 * sideLength1 * sideLength2));
    }
}
