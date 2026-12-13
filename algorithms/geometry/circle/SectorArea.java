package algorithms.geometry.circle;

/**
 * Created by Rene Argento on 27/12/18.
 */
public class SectorArea {

    // Sector area = PI * r^2 * angle / 360
    public static double sectorAreaGivenAngleDegrees(double angle, double radius) {
        return Math.PI * radius * radius * angle / 360.0;
    }

    private static double sectorAreaGivenAngleRadians(double angle, double radius) {
        return radius * radius * angle / 2.0;
    }
}
