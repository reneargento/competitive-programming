package algorithms.geometry.coordinates;

// Given cartesian coordinates x and y, compute the radius and the angle (in radians)
// If the angle is required in degrees, use Math.toDegrees(angle)
public class CartesianToPolarCoordinates {

    private static class PolarCoordinates {
        double radius;
        double angle;

        public PolarCoordinates(double radius, double angle) {
            this.radius = radius;
            this.angle = angle;
        }
    }

    private static PolarCoordinates computePolarCoordinates(double x, double y) {
        double radius = Math.sqrt(x * x + y * y);
        double angle = Math.atan2(y, x);
        return new PolarCoordinates(radius, angle);
    }
}
