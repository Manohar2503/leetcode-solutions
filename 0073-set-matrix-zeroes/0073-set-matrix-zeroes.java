
class Solution {
    public void setZeroes(int[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        boolean is_FirstRow_zero = false;
        boolean is_FirstCol_zero = false;

        // Check whether first column contains zero
        for (int i = 0; i < row; i++) {
            if (matrix[i][0] == 0) {
                is_FirstCol_zero = true;
            }
        }

        // Check whether first row contains zero
        for (int j = 0; j < col; j++) {
            if (matrix[0][j] == 0) {
                is_FirstRow_zero = true;
            }
        }

        // Mark rows and columns using first row and column
        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Set zeroes in the remaining matrix
        for (int i = 1; i < row; i++) {
            for (int j = 1; j < col; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Set first row to zero if required
        if (is_FirstRow_zero) {
            for (int j = 0; j < col; j++) {
                matrix[0][j] = 0;
            }
        }

        // Set first column to zero if required
        if (is_FirstCol_zero) {
            for (int i = 0; i < row; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}
