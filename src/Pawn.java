public class Pawn extends Piece{
    public Pawn(String color, Position position)
    {
        super(color, position);
    }
    @Override
    public boolean moveValidate(Position position)
    {
        int direction=getColor().equals("alb") ? -1 : 1;
        int startRow=getColor().equals("alb") ? 6 : 1;

        if((position.getCol()-this.position.getCol())==0 && (position.getRow()-this.position.getRow())==direction)
        {
            return true;
        }
        if((position.getCol()-this.position.getCol())==0 && this.position.getRow()==startRow &&
                (position.getRow()-this.position.getRow()==2*direction))
        {
            return true;
        }
        return Math.abs(position.getCol()-this.position.getCol())==1 && (position.getRow()-this.position.getRow())==direction;

    }
    @Override
    public String getPieceName()
    {
        return "pawn";
    }
}
