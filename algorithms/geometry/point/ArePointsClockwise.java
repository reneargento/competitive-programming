package algorithms.geometry.point;

import datastructures.geometry.Point;

/**
 * Created by Rene Argento on 10/12/26.
 */
// Returns true if point2 is in a clockwise direction in relation to point 1 and a center reference
public class ArePointsClockwise {

    // crossProduct > 0 -> counterclockwise
    // crossProduct < 0 -> clockwise
    // crossProduct = 0 -> collinear
    private static boolean arePointsClockwiseDirection(Point point1, Point point2, Point center) {
        double crossProduct = (point1.x - center.x) * (point2.y - center.y)
                - (point1.y - center.y) * (point2.x - center.x);
        return crossProduct < 0;
    }
}
