public class Knight extends ChessPiece{
    public Knight(PieceColor color, int x, int y) {
        super(color, x, y);
    }

    @Override
    public boolean canMove(int newX, int newY) {
        return (newX == getX() + 2 && newY == getY() + 1) || (newX == getX() - 2 && newY == getY() - 1) || (newY == getY() + 2 && newX == getX() + 1) || (newY == getY() - 2 && newX == getX() - 1) || (newX == getX() + 2 && newY == getY() - 1) || (newX == getX() - 2 && newY == getY() + 1) || (newY == getY() - 2 && newX == getX() + 1) || (newY == getY() + 2 && newX == getX() - 1);
    }
}
