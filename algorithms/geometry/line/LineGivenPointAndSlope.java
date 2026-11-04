package algorithms.geometry.line;

import datastructures.geometry.Line;
import datastructures.geometry.Point;

/**
 * Created by Rene Argento on 02/11/26.
 */
// Compute a line given one of its point and the line's slope
// Does not work with vertical lines
public class LineGivenPointAndSlope {

    private static Line pointSlopeToLine(Point point, double slope) {
        double a = -slope;
        double b = 1.0;
        double c = -((a * point.x) + (b * point.y));
        return new Line(a, b, c);
    }
}
