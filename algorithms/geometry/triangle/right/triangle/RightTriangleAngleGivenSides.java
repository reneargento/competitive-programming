package algorithms.geometry.triangle.right.triangle;

/**
 * Created by Rene Argento on 13/12/26.
 */
// Computes an angle in degrees of the triangle, given two of its sides
// Only valid for right triangles
//
//           |\ Hypotenuse
//  Opposite | \
//           ----
//     Adjacent  Angle
public class RightTriangleAngleGivenSides {

    private static double computeAngleGivenOppositeHypotenuse(double oppositeSide, double hypotenuse) {
        return Math.toDegrees(Math.asin(oppositeSide / hypotenuse));
    }

    private static double computeAngleGivenAdjacentHypotenuse(double adjacentSide, double hypotenuse) {
        return Math.toDegrees(Math.acos(adjacentSide / hypotenuse));
    }

    private static double computeAngleGivenOppositeAdjacent(double oppositeSide, double adjacentSide) {
        return Math.toDegrees(Math.atan2(oppositeSide, adjacentSide));
    }
}
