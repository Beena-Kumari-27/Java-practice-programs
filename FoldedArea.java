import java.util.*;

public class FoldedArea {

    // Method to calculate the reflection of a point (x, y) over a line defined by (x1, y1) and (x2, y2)
    public static double[] reflectPoint(double x, double y, double x1, double y1, double x2, double y2) {
        // Calculate direction of the line
        double dx = x2 - x1;
        double dy = y2 - y1;
        
        // Formula for the reflection of a point (x, y) over a line (x1, y1) -> (x2, y2)
        double t = ((x - x1) * dx + (y - y1) * dy) / (dx * dx + dy * dy);
        
        double xr = 2 * t * dx + x - x1;
        double yr = 2 * t * dy + y - y1;
        
        return new double[] { xr, yr };
    }

    public static void main(String[] args) {
        // Read inputs
        Scanner sc = new Scanner(System.in);
        
        // Area of the square sheet
        int area = sc.nextInt();
        double side = Math.sqrt(area);  // Calculate the side length of the square
        
        // Folding line coordinates
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        
        // Initial corners of the square
        double[][] corners = {
            {0, 0}, {0, side}, {side, side}, {side, 0}
        };

        // List to store the reflected corners
        List<double[]> reflectedCorners = new ArrayList<>();
        
        // Reflect each corner
        for (double[] corner : corners) {
            double[] reflected = reflectPoint(corner[0], corner[1], x1, y1, x2, y2);
            reflectedCorners.add(reflected);
        }

        // Sort the corners first by x, then by y
        reflectedCorners.sort((p1, p2) -> {
            if (p1[0] != p2[0]) {
                return Double.compare(p1[0], p2[0]);
            }
            return Double.compare(p1[1], p2[1]);
        });

        // Output the coordinates of the folded corners
        for (double[] corner : reflectedCorners) {
            System.out.printf("%.2f %.2f\n", corner[0], corner[1]);
        }

        sc.close();
    }
}
