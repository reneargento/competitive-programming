package algorithms.geometry.circle;

import datastructures.geometry.Point;
import datastructures.geometry.Vector;

import static algorithms.geometry.point.DistanceBetweenPoints.distanceBetweenPoints;
import static algorithms.geometry.point.TranslatePoint.translatePoint;
import static algorithms.geometry.vector.DotProduct.dotProduct;
import static algorithms.geometry.vector.NormalizedSquare.normalizedSquare;
import static algorithms.geometry.vector.ScaleVector.scale;

/**
 * Created by Rene Argento on 10/12/26.
 */
public class LineSegmentIntersectionCircle {

    private static final double EPSILON = 1E-9;

    private static Point[] computeLineSegmentCircleIntersections(Point point1, Point point2, Point circleCenter,
                                                                 double radius) {
        Point closestPointInLine = closestPointInLine(circleCenter, point1, point2);
        double distanceCenterToLine = distanceBetweenPoints(circleCenter, closestPointInLine);
        if (distanceCenterToLine > radius + EPSILON) {
            // There is no intersection with the circle
            return null;
        }
        double vectorLength = distanceBetweenPoints(point1, point2);
        if (vectorLength < EPSILON) {
            return null;
        }

        double distanceToIntersections = Math.sqrt(Math.max(0,
                radius * radius - distanceCenterToLine * distanceCenterToLine));
        Point normalizedVector = new Point(
                (point2.x - point1.x) / vectorLength,
                (point2.y - point1.y) / vectorLength
        );
        Point distanceTimesNormalizedVector = new Point(
                normalizedVector.x * distanceToIntersections,
                normalizedVector.y * distanceToIntersections
        );
        Point intersection1 = new Point(
                closestPointInLine.x + distanceTimesNormalizedVector.x,
                closestPointInLine.y + distanceTimesNormalizedVector.y
        );
        Point intersection2 = new Point(
                closestPointInLine.x - distanceTimesNormalizedVector.x,
                closestPointInLine.y - distanceTimesNormalizedVector.y
        );

        boolean intersection1OnSegment = isPointOnLineSegment(intersection1, point1, point2);
        boolean intersection2OnSegment = isPointOnLineSegment(intersection2, point1, point2);
        if (intersection1OnSegment && intersection2OnSegment) {
            return new Point[] { intersection1, intersection2 };
        } else if (intersection1OnSegment) {
            return new Point[] { intersection1 };
        } else if (intersection2OnSegment) {
            return new Point[] { intersection2 };
        }
        return null;
    }

    private static Point closestPointInLine(Point point, Point linePoint1, Point linePoint2) {
        Vector point1ToPointVector = new Vector(linePoint1, point);
        Vector point1ToPoint2Vector = new Vector(linePoint1, linePoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);
        Vector scaledVector = scale(point1ToPoint2Vector, valueToScale);
        return translatePoint(linePoint1, scaledVector);
    }

    private static boolean isPointOnLineSegment(Point point, Point point1, Point point2) {
        Vector lineSegment = new Vector(point1, point2);
        Vector toPoint = new Vector(point1, point);
        double dotProduct = dotProduct(toPoint, lineSegment) / normalizedSquare(lineSegment);
        return dotProduct >= -EPSILON && dotProduct <= 1 + EPSILON;
    }
}
