package algorithms.geometry.circle;

import datastructures.geometry.Point;
import static algorithms.geometry.point.DistanceBetweenPoints.distanceBetweenPoints;

/**
 * Created by Rene Argento on 10/12/26.
 */
public class LineSegmentIntersectsCircle {

    private static final double EPSILON = 1E-9;

    private static boolean doesLineSegmentIntersectsCircle(Point startPoint, Point endPoint, Point circleCenter,
                                                           double radius) {
        double distanceCenterPoint1 = distanceBetweenPoints(circleCenter, startPoint);
        double distanceCenterPoint2 = distanceBetweenPoints(circleCenter, endPoint);
        double distancePoint1Point2 = distanceBetweenPoints(startPoint, endPoint);
        return intersectsCircle(distanceCenterPoint1, distanceCenterPoint2, distancePoint1Point2, radius);
    }

    private static boolean intersectsCircle(double sideLength1, double sideLength2, double sideLength3, double radius) {
        if (compare(sideLength1) <= 0 || compare(sideLength2) <= 0 || compare(sideLength3) <= 0) {
            return false;
        }
        if (sideLength1 * sideLength1 >= sideLength2 * sideLength2 + sideLength3 * sideLength3) {
            return compare(sideLength2 - radius) < 0;
        }
        if (sideLength2 * sideLength2 >= sideLength1 * sideLength1 + sideLength3 * sideLength3) {
            return compare(sideLength1 - radius) < 0;
        }
        double semiPerimeter = (sideLength1 + sideLength2 + sideLength3) / 2;
        double area = Math.sqrt(semiPerimeter * (semiPerimeter - sideLength1)
                * (semiPerimeter - sideLength2) * (semiPerimeter - sideLength3));
        double altitude = 2 * area / sideLength3;
        return compare(altitude - radius) < 0;
    }

    private static int compare(double value) {
        if (Math.abs(value) < EPSILON) {
            return 0;
        }
        return value > 0 ? 1 : -1;
    }
}
