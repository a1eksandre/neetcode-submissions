class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> col = new HashSet<>();
        Set<Character> row = new HashSet<>();
        char dot = '.';

        for (int i = 0; i < 9; i++) {
            row.clear();
            col.clear();
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != dot && !row.add(board[i][j])) {
                    return false;
                }
                if (board[j][i] != dot && !col.add(board[j][i])) {
                    return false;
                }
            }
        }

        Set<Character> sq = new HashSet<>();
        for (int ik = 0; ik < 3; ik++) {
            for (int jk = 0; jk < 3; jk++) {
                sq.clear();
                for (int i = ik * 3; i < ik * 3 + 3; i++) {
                    for (int j = jk * 3; j < jk * 3 + 3; j++) {
                        if (board[i][j] == dot) {
                            continue;
                        }
                        if (!sq.add(board[i][j])) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
