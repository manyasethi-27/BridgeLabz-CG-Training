// public class MatrixZeroCleaner {
//     public static void main(String[] args) {

//         int[][] g = {
//             {1, 1, 1},
//             {1, 0, 1},
//             {1, 1, 1}
//         };

//         boolean[] zr = new boolean[3];
//         boolean[] zc = new boolean[3];

//         for (int r = 0; r < 3; r++) {
//             for (int c = 0; c < 3; c++) {
//                 if (g[r][c] == 0) {
//                     zr[r] = true;
//                     zc[c] = true;
//                 }
//             }
//         }

//         for (int r = 0; r < 3; r++) {
//             for (int c = 0; c < 3; c++) {
//                 if (zr[r] || zc[c]) {
//                     g[r][c] = 0;
//                 }
//             }

//             System.out.printf("[%d, %d, %d]%n",
//                     g[r][0], g[r][1], g[r][2]);
//         }
//     }
// }

public class GridRowZeroCleaner{
    public static void main(String[] args) {
        int[][] grid = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };
        int rows = 3;
        int cols = 3;

        boolean[] zeroRow = new boolean[rows];
        boolean[] zeroCol = new boolean[cols];

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == 0){
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(zeroRow[i] || zeroCol[j]) grid[i][j] = 0;
            }
        }
        for (int i = 0; i < rows; i++) {
            System.out.print("[");
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j]);
                if (j < cols - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }

    }
}