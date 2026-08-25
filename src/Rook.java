public class Rook extends ChessPiece{
    public Rook(PieceColor color, int x, int y) {
        super(color, x, y);
    }

    @Override
    public boolean canMove(int newX, int newY) {
        if (newX == getX() && newY != getY()){
            return true;
        } else return newX != getX() && newY == getY();
    }
}
