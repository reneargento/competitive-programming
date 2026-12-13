package algorithms.geometry.triangle.right.triangle;

/**
 * Created by Rene Argento on 13/12/26.
 */
// Computes the length of a triangle side, given another side and an angle
// Only valid for right triangles
//
//           |\ Hypotenuse
//  Opposite | \
//           ----
//     Adjacent  Angle
public class RightTriangleSidesGivenAngle {

    private static double computeAdjacentSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.cos(Math.toRadians(angleInDegrees));
    }

    private static double computeHypotenuseLengthGivenAdjacentSide(double adjacentSide, double angleInDegrees) {
        return adjacentSide / Math.cos(Math.toRadians(angleInDegrees));
    }

    private static double computeOpposideSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.sin(Math.toRadians(angleInDegrees));
    }

    private static double computeHypotenuseLengthGivenOppositeSide(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.sin(Math.toRadians(angleInDegrees));
    }

    private static double computeAdjacentSideLengthGivenOpposite(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.tan(Math.toRadians(angleInDegrees));
    }

    private static double computeOppositeSideLengthGivenAdjacent(double adjacentSide, double angleInDegrees) {
        return adjacentSide * Math.tan(Math.toRadians(angleInDegrees));
    }
}
