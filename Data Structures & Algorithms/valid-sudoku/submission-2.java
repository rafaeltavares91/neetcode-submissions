class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            boolean[] rows = new boolean[9];
            boolean[] cols = new boolean[9];
            boolean[] boxes = new boolean[9];

            for (int j = 0; j < board.length; j++) {
                int row = (i / 3) * 3 + j / 3;
                int col = (i % 3) * 3 + j % 3;

                if (isDuplicate(rows, board[i][j])) return false;
                if (isDuplicate(cols, board[j][i])) return false;
                if (isDuplicate(boxes, board[row][col])) return false;
            }
        }
        return true;
    }

    private boolean isDuplicate(boolean[] seen, char value) {
        if (value == '.') return false;

        int index = value - '1';

        if (seen[index]) return true;

        seen[index] = true;
        return false;
    }
}
