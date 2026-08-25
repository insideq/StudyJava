public class Board {
    static ChessPiece[][] board = new ChessPiece[8][8];
    static void printBoard(ChessPiece[][] board) {
        System.out.println("a b c d e f g h");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == null)
                    System.out.print(". ");
                if (board[i][j] != null)
                    System.out.print(board[i][j].getClass().getSimpleName().replaceAll("^(.).*", "$1") + board[i][j].getColor().toString().replaceAll("^(.).*", "$1") + " ");
            }
            System.out.println();
        }
        System.out.println("a b c d e f g h");
    }
}
