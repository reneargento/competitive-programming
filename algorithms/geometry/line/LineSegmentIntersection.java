package algorithms.geometry.line;

/**
 * Created by Rene Argento on 13/03/20.
 */
// Gets the point of intersection between two line segments (if it exists)
public class LineSegmentIntersection {

    private static class Point {
        public double x, y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class LineSegment {
        public Point start, end;
        public double slope, yIntercept;

        public LineSegment(Point start, Point end) {
            this.start = start;
            this.end = end;

            if (start.x == end.x) { // Vertical line
                slope = Double.POSITIVE_INFINITY;
                yIntercept = Double.POSITIVE_INFINITY;
            } else {
                slope = (end.y - start.y) / (end.x - start.x);
                yIntercept = end.y - slope * end.x;
            }
        }

        public boolean isVertical() {
            return slope == Double.POSITIVE_INFINITY;
        }

        public double getYIntersectionFromXIntersection(double x) {
            if (isVertical()) {
                return Double.POSITIVE_INFINITY;
            }
            return slope * x + yIntercept;
        }
    }

    private static final double EPSILON = 1E-9;

    // O(1) runtime
    // O(1) space
    private static Point intersection(LineSegment line1, LineSegment line2) {
        // Parallel lines only intercept if they have the same y-intercept (are the same line) and if the start or
        // the end of one line is within the other line.
        if (line1.slope == line2.slope) { // Parallel lines
            if (line1.yIntercept != line2.yIntercept) return null;

            if (isBetween(line1.start, line2.start, line1.end)) return line2.start;
            if (isBetween(line1.start, line2.end, line1.end)) return line2.end;
            if (isBetween(line2.start, line1.start, line2.end)) return line1.start;
            if (isBetween(line2.start, line1.end, line2.end)) return line1.end;
            return null;
        }

        // Compute intersection point for infinite lines
        double xIntersection;
        if (line1.isVertical() || line2.isVertical()) {
            // A vertical line is not described by the y = m * x + b equation, it is described by the x = x1 equation
            xIntersection = line1.isVertical() ? line1.start.x : line2.start.x;
        } else { // Set y = m * x + b equations equal and solve for x (where m is the slope and b is the y-intercept)
            xIntersection = (line2.yIntercept - line1.yIntercept) / (line1.slope - line2.slope);
        }
        // Compute y intersection point using a non-vertical line
        double yIntersection = line1.isVertical() ? line2.getYIntersectionFromXIntersection(xIntersection) :
                line1.getYIntersectionFromXIntersection(xIntersection);
        Point intersection = new Point(xIntersection, yIntersection);

        // Check if intersection point is within both line segments
        if (isBetween(line1.start, intersection, line1.end) && isBetween(line2.start, intersection, line2.end)) {
            return intersection;
        }
        return null;
    }

    private static boolean isBetween(Point start, Point middle, Point end) {
        return isBetween(start.x, middle.x, end.x) && isBetween(start.y, middle.y, end.y);
    }

    // Checks if middle is between start and end
    private static boolean isBetween(double start, double middle, double end) {
        return middle >= Math.min(start, end) - EPSILON &&
                middle <= Math.max(start, end) + EPSILON;
    }
}
