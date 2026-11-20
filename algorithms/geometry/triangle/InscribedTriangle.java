package algorithms.geometry.triangle;

import algorithms.geometry.point.DistanceBetweenPoints;
import datastructures.geometry.Point;

/**
 * Created by Rene Argento on 28/12/18.
 */
public class InscribedTriangle {

    private static final double EPSILON = 1E-9;

    // Returns the radius of the circle around an inscribed triangle, given the 3 triangle edge lengths.
    // Circle radius = (triangle edge 1 * triangle edge 2 * triangle edge 3) / (4 * triangle area)
    public static double radius(double edgeLength1, double edgeLength2, double edgeLength3) {
        double area = TriangleArea.triangleArea(edgeLength1, edgeLength2, edgeLength3);
        return (edgeLength1 * edgeLength2 * edgeLength3) / (4 * area);
    }

    public static double radius(Point point1, Point point2, Point point3) {
        return radius(DistanceBetweenPoints.distanceBetweenPoints(point1, point2),
                DistanceBetweenPoints.distanceBetweenPoints(point2, point3),
                DistanceBetweenPoints.distanceBetweenPoints(point3, point1));
    }

    // Returns the center of the circle around an inscribed triangle
    private static Point center(Point point1, Point point2, Point point3) {
        double determinant = 2 * (point1.x * (point2.y - point3.y)
                + point2.x * (point3.y - point1.y)
                + point3.x * (point1.y - point2.y));

        if (Math.abs(determinant) < EPSILON) {
            // Points are collinear (or numerically almost collinear)
            return null;
        }

        double point1Squared = point1.x * point1.x + point1.y * point1.y;
        double point2Squared = point2.x * point2.x + point2.y * point2.y;
        double point3Squared = point3.x * point3.x + point3.y * point3.y;

        double centerX = (point1Squared * (point2.y - point3.y)
                + point2Squared * (point3.y - point1.y)
                + point3Squared * (point1.y - point2.y)) / determinant;
        double centerY = (point1Squared * (point3.x - point2.x)
                + point2Squared * (point1.x - point3.x)
                + point3Squared * (point2.x - point1.x)) / determinant;
        return new Point(centerX, centerY);
    }

    // The centroid (intersection of the medians)
    // Reference: https://www.geeksforgeeks.org/program-to-find-the-centroid-of-the-triangle/
    public static Point centroid(Point point1, Point point2, Point point3) {
        double centerX = (point1.x + point2.x + point3.x) / 3;
        double centerY = (point1.y + point2.y + point3.y) / 3;
        return new Point(centerX, centerY);
    }
}
