public class Pawn extends ChessPiece{
    public Pawn(PieceColor color, int x, int y) {
        super(color, x, y);
    }

    @Override
    public boolean canMove(int newX, int newY) {
        if (getColor() == PieceColor.WHITE && newY == getY() + 1){
            return true;
        } else return getColor() == PieceColor.BLACK && newY == getY() - 1;
    }
}
