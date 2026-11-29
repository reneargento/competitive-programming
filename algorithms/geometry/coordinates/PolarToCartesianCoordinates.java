package algorithms.geometry.coordinates;

import datastructures.geometry.Point;

// Given a radius and an angle (in radians), compute the cartesian coordinates
// If the angle is in degrees, use Math.toRadians(angle)
public class PolarToCartesianCoordinates {

    private static Point computeCartesianCoordinates(double radius, double angle) {
        double x = radius * Math.cos(angle);
        double y = radius * Math.sin(angle);
        return new Point(x, y);
    }
}
