class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] columns = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int r=0; r<9; r++) {
            for (int c=0; c<9; c++) {
                if (board[r][c] == '.') {
                    continue;
                }
                
                int num = board[r][c] - '1';
                int b = (r/3) * 3 + c/3;

                if (rows[r][num] || columns[c][num] || boxes[b][num]) {
                    return false;
                }

                rows[r][num] = columns[c][num] = boxes[b][num] = true;
            }
        }

        return true;
    }
}
