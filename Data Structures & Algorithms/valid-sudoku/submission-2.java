class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] row = new int[9];
        int[] col = new int[9];
        int[] box = new int[9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                int val = 1 << board[i][j];
                int bi = (i / 3) * 3 + j / 3;
                if ((row[i] & val) != 0 || (col[j] & val) != 0 || (box[bi] & val) != 0) {
                    return false;
                }
                row[i] |= val;
                col[j] |= val;
                box[bi] |= val;
            }
        }
        return true;
    }
}
