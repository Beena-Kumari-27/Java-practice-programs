import java.util.*;

public class OrigamiFolding {

    // Helper function to reflect a point across the folding line
    public static double[] reflectPoint(double x1, double y1, double x2, double y2, double px, double py) {
        // Find the direction vector of the folding line
        double dx = x2 - x1;
        double dy = y2 - y1;
        
        // Equation of line in normal form: A(x - x1) + B(y - y1) = 0
        double A = dy;
        double B = -dx;
        double C = dx * y1 - dy * x1;

        // Distance from point to the line
        double dist = (A * px + B * py + C) / (Math.sqrt(A * A + B * B));
        
        // Calculate the reflection point by moving along the perpendicular line
        double reflectedX = px - 2 * dist * A / (A * A + B * B);
        double reflectedY = py - 2 * dist * B / (A * A + B * B);
        
        return new double[] {reflectedX, reflectedY};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the area of the sheet
        int area = scanner.nextInt();
        
        // The side length of the square
        double sideLength = Math.sqrt(area);

        // Read the folding line coordinates (x1, y1) to (x2, y2)
        double x1 = scanner.nextDouble();
        double y1 = scanner.nextDouble();
        double x2 = scanner.nextDouble();
        double y2 = scanner.nextDouble();

        // Initial corners of the square
        double[][] corners = {
            {0, 0}, // (0, 0)
            {sideLength, 0}, // (sideLength, 0)
            {sideLength, sideLength}, // (sideLength, sideLength)
            {0, sideLength}  // (0, sideLength)
        };

        // Set to store unique points after folding
        Set<String> points = new TreeSet<>();

        // Add the original corners
        for (double[] corner : corners) {
            points.add(String.format("%.2f %.2f", corner[0], corner[1]));
        }

        // Reflect each corner of the square across the folding line
        for (double[] corner : corners) {
            double[] reflected = reflectPoint(x1, y1, x2, y2, corner[0], corner[1]);
            points.add(String.format("%.2f %.2f", reflected[0], reflected[1]));
        }

        // Output all points in sorted order
        for (String point : points) {
            System.out.println(point);
        }

        scanner.close();
    }
}
