package algorithms.geometry.triangle;

/**
 * Created by Rene Argento on 29/11/26.
 */
// Computes the third side length of a triangle, given the other two sides and the angle between them.
// Uses the law of cosines
public class SideLengthGivenAngleAndTwoSides {

    // Assumes the angle is given in degrees. If it is already in radians, remove Math.toRadians()
    private static double computeThirdSide(double sideLength1, double sideLength2, double angle) {
        return Math.sqrt(sideLength1 * sideLength1 + sideLength2 * sideLength2
                - 2 * sideLength1 * sideLength2 * Math.cos(Math.toRadians(angle)));
    }
}
