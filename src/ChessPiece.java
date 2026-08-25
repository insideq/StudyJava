public abstract class ChessPiece implements Movable{
    private final PieceColor color;
    private int x;
    private int y;

    public ChessPiece(PieceColor color, int x, int y) {
        this.color = color;
        setX(x);
        setY(y);
    }

    public PieceColor getColor() {
        return color;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        if(x >= 0 && x <= 7){
            this.x = x;
        } else {
            System.out.println("Некорректная координата X: " + x);
        }
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        if(y >= 0 && y <= 7){
            this.y = y;
        } else {
            System.out.println("Некорректная координата Y: " + y);
        }
    }

    public void move(int newX, int newY) {
        if (canMove(newX, newY)){
            Board.board[getY()][getX()] = null;
            setX(newX);
            setY(newY);
            Board.board[newY][newX] = this;
        } else {
            System.out.println("Ход невозможен");
        }
    }
}
