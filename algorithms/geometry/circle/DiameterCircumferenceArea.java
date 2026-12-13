package algorithms.geometry.circle;

public class DiameterCircumferenceArea {

    private static double getDiameter(double radius) {
        return 2 * radius;
    }

    private static double getCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    private static double getCircleArea(double radius) {
        return Math.PI * radius * radius;
    }
}
