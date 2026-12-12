class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            Set<Character> rows = new HashSet<>();
            Set<Character> cols = new HashSet<>();
            Set<Character> boxes = new HashSet<>();

            int boxRow = (i / 3) * 3;
            int boxCol = (i % 3) * 3;

            for (int j = 0; j < board.length; j++) {
                int row = boxRow + j / 3;
                int col = boxCol + j % 3;

                if (isDuplicate(rows, board[i][j])) return false;
                if (isDuplicate(cols, board[j][i])) return false;
                if (isDuplicate(boxes, board[row][col])) return false;
            }
        }
        return true;
    }

    private boolean isDuplicate(Set<Character> set, char value) {
        return value != '.' && !set.add(value);
    }
}
