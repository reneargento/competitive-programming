package algorithms.geometry.quadrilateral.parallelogram;

import datastructures.geometry.Point;

// Computes the 4th point of a parallelogram given the three other points.
// Assumes pointA, pointB and pointC are consecutive vertices, in order.
public class Compute4thPointGiven3 {

    private static Point compute4thPoint(Point pointA, Point pointB, Point pointC) {
        double x = pointA.x + pointC.x - pointB.x;
        double y = pointA.y + pointC.y - pointB.y;
        return new Point(x, y);
    }
}
