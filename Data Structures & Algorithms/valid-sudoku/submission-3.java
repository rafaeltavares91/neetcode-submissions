class Solution {
    public boolean isValidSudoku(char[][] board) {
        var h = 0;
        var v = 0;
        var currentHorizontalReset = 0;
        var currentVerticalReset = 0;
        var step = 3;

        for (int i = 0; i < board.length; i++) {
            Set<Character> uniqueNumbersHorizontal = new HashSet<>();
            Set<Character> uniqueNumbersVertical = new HashSet<>();
            Set<Character> uniqueSudoku = new HashSet<>();

            for (int j = 0; j < board.length; j++) {
                if (Character.isDigit(board[i][j])
                        && !uniqueNumbersHorizontal.add(board[i][j])) return false;

                if (Character.isDigit(board[j][i])
                        && !uniqueNumbersVertical.add(board[j][i])) return false;

                if (Character.isDigit(board[v][h])
                        && !uniqueSudoku.add(board[v][h])) return false;

                h++;

                if (h >= step) {
                    h = currentHorizontalReset;
                    v++;
                }
            }

            currentHorizontalReset = step;
            step += 3;

            if (currentHorizontalReset >= board.length) {
                currentHorizontalReset = 0;
                currentVerticalReset += 3;
                step = 3;
            }

            h = currentHorizontalReset;
            v = currentVerticalReset;
        }

        return true;
    }
}
