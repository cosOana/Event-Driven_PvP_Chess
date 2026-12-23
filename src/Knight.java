public class Knight extends Piece{
    public Knight(String color, Position position)
    {
        super(color, position);
    }
    @Override
    public boolean moveValidate(Position position)
    {
        return !this.position.equals(position)
                && ((Math.abs(position.getRow()-this.position.getRow()) ==1 && Math.abs(position.getCol()-this.position.getCol())==2)
                || (Math.abs(position.getRow()-this.position.getRow())==2 && Math.abs(position.getCol()-this.position.getCol())==1));
    }
    @Override
    public String getPieceName()
    {
        return "knight";
    }
}
