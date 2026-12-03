
class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board[0].length; j++) {

                if(board[i][j] == word.charAt(0)) {
                    if(helper(board, i, j, word, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean helper(char[][] board, int i, int j, String word, int k) {

        if(k == word.length()) {
            return true;
        }

        // Boundary check
        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
            return false;
        }

        // Character check
        if(board[i][j] == '#' || board[i][j] != word.charAt(k)) {
            return false;
        }

        char ch = board[i][j];
        board[i][j] = '#';

        boolean ans = helper(board, i + 1, j, word, k + 1) ||
                      helper(board, i - 1, j, word, k + 1) ||
                      helper(board, i, j + 1, word, k + 1) ||
                      helper(board, i, j - 1, word, k + 1);

        board[i][j] = ch;

        return ans;
    }
}
