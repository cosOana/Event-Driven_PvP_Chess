public class Bishop extends Piece {
    public Bishop(String color, Position position)
    {
        super(color, position);
    }

    @Override
    public boolean moveValidate(Position position)
    {
       return !this.position.equals(position) &&
               (Math.abs(position.getRow()-this.position.getRow()) == Math.abs(position.getCol()-this.position.getCol()));
    }
    @Override
    public String getPieceName()
    {
        return "bishop";
    }

}
