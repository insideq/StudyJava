import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Board.board[0][0] = new Rook(PieceColor.BLACK, 0, 0);
//        Board.board[0][1] = new Knight(PieceColor.BLACK, 1, 0);
//        Board.board[0][2] = new Pawn(PieceColor.BLACK, 2, 0);
//        Board.board[0][3] = new Pawn(PieceColor.BLACK, 3, 0);
//        Board.board[0][4] = new Pawn(PieceColor.BLACK, 4, 0);
//        Board.board[0][5] = new Pawn(PieceColor.BLACK, 5, 0);
//        Board.board[0][6] = new Knight(PieceColor.BLACK, 6, 0);
//        Board.board[0][7] = new Rook(PieceColor.BLACK, 7, 0);
//        for (int i = 1; i < 2; i++) {
//            for (int j = 0; j < Board.board.length; j++) {
//                Board.board[i][j] = new Pawn(PieceColor.BLACK, i, j);
//            }
//        }
//        for (int i = 6; i < 7; i++) {
//            for (int j = 0; j < Board.board.length; j++) {
//                Board.board[i][j] = new Pawn(PieceColor.WHITE, i, j);
//            }
//        }
//        Board.board[7][0] = new Rook(PieceColor.WHITE, 0, 7);
//        Board.board[7][1] = new Knight(PieceColor.WHITE, 1, 7);
//        Board.board[7][2] = new Pawn(PieceColor.WHITE, 2, 7);
//        Board.board[7][3] = new Pawn(PieceColor.WHITE, 3, 7);
//        Board.board[7][4] = new Pawn(PieceColor.WHITE, 4, 7);
//        Board.board[7][5] = new Pawn(PieceColor.WHITE, 5, 7);
//        Board.board[7][6] = new Knight(PieceColor.WHITE, 6, 7);
        Board.board[7][7] = new Rook(PieceColor.WHITE, 7, 7);
        Board.printBoard(Board.board);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("Выберите фигуру: p - пешка, r - ладья, k - конь, m - передвижение");
            String choise = scanner.nextLine();
            Board.printBoard(Board.board);
            int x, y;
            switch (choise){
                case "p":
                    System.out.println("Введите x:");
                    x = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите y:");
                    y = scanner.nextInt();
                    scanner.nextLine();
                    Board.board[y][x] = new Pawn(PieceColor.WHITE, x, y);
                    Board.printBoard(Board.board);
                    break;
                case "r":
                    System.out.println("Введите x:");
                    x = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите y:");
                    y = scanner.nextInt();
                    scanner.nextLine();
                    Board.board[y][x] = new Rook(PieceColor.WHITE, x, y);
                    Board.printBoard(Board.board);
                    break;
                case "k":
                    System.out.println("Введите x:");
                    x = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите y:");
                    y = scanner.nextInt();
                    scanner.nextLine();
                    Board.board[y][x] = new Knight(PieceColor.WHITE, x, y);
                    Board.printBoard(Board.board);
                    break;
                case "m":
                    System.out.println("Введите x, где находится фигура:");
                    x = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите y, где находится фигура:");
                    y = scanner.nextInt();
                    scanner.nextLine();
                    ChessPiece chess = Board.board[y][x];
                    System.out.println("Введите x для передвижения:");
                    x = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите y для передвижения::");
                    y = scanner.nextInt();
                    scanner.nextLine();
                    if (chess != null) {
                        chess.move(x, y);
                        Board.printBoard(Board.board);
                    } else {
                        System.out.println("На этой позиции нет фигуры");
                    }
                    break;
                case "0":
                    running = false;
                    break;
            }
        }
    }
}