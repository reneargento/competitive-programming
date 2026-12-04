package algorithms.geometry.quadrilateral.parallelogram;

import datastructures.geometry.Point;

/**
 * Created by Rene Argento on 01/12/26.
 */
// Computes the area of a parallelogram given 3 of its points.
// Assumes that pointA and pointC are adjacent to pointB.
public class Parallelogram {

    private static double parallelogramArea(Point pointA, Point pointB, Point pointC) {
        double ux = pointA.x - pointB.x;
        double uy = pointA.y - pointB.y;

        double vx = pointC.x - pointB.x;
        double vy = pointC.y - pointB.y;
        // Cross-product
        return Math.abs(ux * vy - vx * uy);
    }
}
