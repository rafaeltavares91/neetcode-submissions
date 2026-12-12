class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            Set<Character> uniqueNumbersHorizontal = new HashSet<>();
            Set<Character> uniqueNumbersVertical = new HashSet<>();
            Set<Character> uniqueSudoku = new HashSet<>();

            for (int j = 0; j < board.length; j++) {
                int row = (i / 3) * 3 + j / 3;
                int col = (i % 3) * 3 + j % 3;

                if (Character.isDigit(board[i][j]) 
                        && !uniqueNumbersHorizontal.add(board[i][j])) return false;

                if (Character.isDigit(board[j][i]) 
                        && !uniqueNumbersVertical.add(board[j][i])) return false;

                if (Character.isDigit(board[row][col]) 
                        && !uniqueSudoku.add(board[row][col])) return false;
            }
        }
        return true;
    }
}
