import java.util.*;

public class MatrixRotation {

    // Helper method to rotate a layer in the matrix
    public static List<Character> rotateLayer(List<Character> layer, int size, boolean isOddLayer) {
        if (isOddLayer) {
            // Rotate counter-clockwise by 'size' positions
            Collections.rotate(layer, -size);
            // Shift each letter to the previous one in the alphabet (backward)
            for (int i = 0; i < layer.size(); i++) {
                char currentChar = layer.get(i);
                layer.set(i, (char) ((currentChar - 'A' - 1 + 26) % 26 + 'A'));
            }
        } else {
            // Rotate clockwise by 'size' positions
            Collections.rotate(layer, size);
            // Shift each letter to the next one in the alphabet (forward)
            for (int i = 0; i < layer.size(); i++) {
                char currentChar = layer.get(i);
                layer.set(i, (char) ((currentChar - 'A' + 1) % 26 + 'A'));
            }
        }
        return layer;
    }

    // Extracts a layer from the sub-matrix starting at (row, col) with the given size and layer number
    public static List<Character> getLayer(char[][] matrix, int row, int col, int size, int layerNum) {
        List<Character> layer = new ArrayList<>();
        int topRow = row + layerNum;
        int leftCol = col + layerNum;
        int bottomRow = row + size - layerNum - 1;
        int rightCol = col + size - layerNum - 1;

        // Top row (left to right)
        for (int c = leftCol; c <= rightCol; c++) {
            layer.add(matrix[topRow][c]);
        }

        // Right column (top to bottom)
        for (int r = topRow + 1; r <= bottomRow; r++) {
            layer.add(matrix[r][rightCol]);
        }

        // Bottom row (right to left)
        if (bottomRow > topRow) {  // Avoid duplicate when top == bottom
            for (int c = rightCol - 1; c >= leftCol; c--) {
                layer.add(matrix[bottomRow][c]);
            }
        }

        // Left column (bottom to top)
        if (leftCol < rightCol) {  // Avoid duplicate when left == right
            for (int r = bottomRow - 1; r > topRow; r--) {
                layer.add(matrix[r][leftCol]);
            }
        }

        return layer;
    }

    // Set the rotated layer back into the matrix
    public static void setLayer(char[][] matrix, int row, int col, int size, int layerNum, List<Character> rotatedLayer) {
        int topRow = row + layerNum;
        int leftCol = col + layerNum;
        int bottomRow = row + size - layerNum - 1;
        int rightCol = col + size - layerNum - 1;
        int idx = 0;

        // Top row (left to right)
        for (int c = leftCol; c <= rightCol; c++) {
            matrix[topRow][c] = rotatedLayer.get(idx++);
        }

        // Right column (top to bottom)
        for (int r = topRow + 1; r <= bottomRow; r++) {
            matrix[r][rightCol] = rotatedLayer.get(idx++);
        }

        // Bottom row (right to left)
        if (bottomRow > topRow) {  // Avoid duplicate when top == bottom
            for (int c = rightCol - 1; c >= leftCol; c--) {
                matrix[bottomRow][c] = rotatedLayer.get(idx++);
            }
        }

        // Left column (bottom to top)
        if (leftCol < rightCol) {  // Avoid duplicate when left == right
            for (int r = bottomRow - 1; r > topRow; r--) {
                matrix[r][leftCol] = rotatedLayer.get(idx++);
            }
        }
    }

    // Process the queries and apply rotations
    public static char[][] processQueries(char[][] matrix, List<int[]> queries) {
        for (int[] query : queries) {
            int row = query[0];
            int col = query[1];
            int size = query[2];

            int layersCount = (size + 1) / 2;  // Number of layers

            for (int layerNum = 0; layerNum < layersCount; layerNum++) {
                List<Character> layer = getLayer(matrix, row, col, size, layerNum);
                boolean isOddLayer = (layerNum + 1) % 2 != 0;
                List<Character> rotatedLayer = rotateLayer(layer, layerNum + 1, isOddLayer);
                setLayer(matrix, row, col, size, layerNum, rotatedLayer);
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read matrix size
        int N = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Read matrix
        char[][] matrix = new char[N][N];
        for (int i = 0; i < N; i++) {
            String line = scanner.nextLine();
            // Convert each character in the row to a char and store in matrix
            matrix[i] = line.replace(" ", "").toCharArray();
        }

        // Read number of queries
        int K = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Read queries
        List<int[]> queries = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            String[] query = scanner.nextLine().split(" ");
            int row = Integer.parseInt(query[0]);
            int col = Integer.parseInt(query[1]);
            int size = Integer.parseInt(query[2]);
            queries.add(new int[]{row, col, size});
        }

        // Process the queries
        matrix = processQueries(matrix, queries);

        // Print the final matrix as a string
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                result.append(matrix[i][j]);
            }
        }

        // Output the result
        System.out.print(result.toString());
    }
}
