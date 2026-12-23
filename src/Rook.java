public class Rook extends Piece{
      public Rook(String color, Position position)
      {
          super(color, position);
      }
      @Override
    public boolean moveValidate(Position position)
      {
          return !this.position.equals(position) && ((this.position.getRow()==position.getRow())
                  || (this.position.getCol()==position.getCol()));
      }
    @Override
    public String getPieceName()
    {
        return "rook";
    }
}
