class Solution {
    public boolean exist(char[][] board, String word) {
        if (word.length() > board.length * board[0].length) {
            return false;
        }
        return helper(board,word);
    }
    static Boolean helper(char[][] board, String word){
        for (int i=0;i<board.length;i++){
            for (int j=0;j<board[0].length;j++){
                if (check(0,i,j,board,word)) return true;
            }
        }
        return false;
    }
    static Boolean check(int pos, int i, int j,char[][] board, String word){
        // All characters matched
        if (pos == word.length()) return true;

        // Boundary check
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;

        // Character mismatch or already visited
        if (board[i][j] != word.charAt(pos)) return false;

        // Mark visited
        char temp = board[i][j];
        board[i][j] = '#';

        // Explore all four directions
        boolean found =
            check(pos + 1, i - 1, j, board, word) || // Up
            check(pos + 1, i + 1, j, board, word) || // Down
            check(pos + 1, i, j - 1, board, word) || // Left
            check(pos + 1, i, j + 1, board, word);   // Right

        // Backtrack
        board[i][j] = temp;
        return found;
    }
}