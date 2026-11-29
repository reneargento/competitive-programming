package algorithms.math;

// Solves a quadratic equation in the format a * x^2 + b * x + c = 0
public class QuadraticEquationSolver {

    private static double[] solveQuadraticEquation(double a, double b, double c) {
        if (a == 0) {
            // Not a quadratic equation
            return null;
        }
        double delta = b * b - (4 * a * c);
        double solution1 = (-b + Math.sqrt(delta)) / (2 * a);
        double solution2 = (-b - Math.sqrt(delta)) / (2 * a);
        return new double[] { solution1, solution2 };
    }
}
