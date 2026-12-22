// public class A17_L2_RotateGrid90 {
//     public static void main(String[] args) {

//         int[][] g = {
//             {1, 2, 3},
//             {4, 5, 6},
//             {7, 8, 9}
//         };

//         for (int r = 0; r < 3; r++) {
//             for (int c = r + 1; c < 3; c++) {
//                 int t = g[r][c];
//                 g[r][c] = g[c][r];
//                 g[c][r] = t;
//             }
//         }

//         for (int r = 0; r < 3; r++) {
//             int t = g[r][0];
//             g[r][0] = g[r][2];
//             g[r][2] = t;
//         }

//         System.out.println("Rotated 90 Clockwise:");

//         for (int r = 0; r < 3; r++) {
//             System.out.printf("[%d, %d, %d]%n",
//                     g[r][0], g[r][1], g[r][2]);
//         }
//     }
// }

import java.util.Scanner;

public class GridClockwiseRotator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter 3x3 Grid:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for (int i = 0; i < 3; i++) {
            int left = 0;
            int right = 2;

            while (left < right) {
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }

        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}