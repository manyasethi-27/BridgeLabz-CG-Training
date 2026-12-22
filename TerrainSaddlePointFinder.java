// public class A18_L2_SaddlePointLookout {
//     public static void main(String[] args) {
//         int[][] g = { {3,7,8}, {9,11,13}, {15,16,17} };
//         for (int r = 0; r < 3; r++) {
//             int minC = 0; for (int c = 1; c < 3; c++) if (g[r][c] < g[r][minC]) minC = c;
//             int val = g[r][minC]; boolean colMax = true;
//             for (int rr = 0; rr < 3; rr++) if (g[rr][minC] > val) { colMax = false; break; }
//             if (colMax) { System.out.printf("Saddle Point: %d at (Row %d, Col %d)%n", val, r + 1, minC + 1); return; }
//         }
//         System.out.println("No Saddle Point");
//     }
    
import java.util.Scanner;

public class TerrainSaddlePointFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter 3x3 Grid:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < 3; i++) {
            int min = arr[i][0];
            int col = 0;

            for (int j = 1; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            boolean isMax = true;

            for (int k = 0; k < 3; k++) {
                if (arr[k][col] > min) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + min
                        + " at (Row " + (i + 1)
                        + ", Col " + (col + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }

        sc.close();
    }
}