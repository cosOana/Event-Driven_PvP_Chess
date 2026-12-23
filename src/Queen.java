public class Queen extends Piece{
        Queen(String color, Position position, boolean captured){
            super(color, position);
        };
        @Override
        public boolean moveValidate(Position position){
            return (this.position.equals(position) ||
                    (this.position.getCol()==position.getCol()) ||
                    (this.position.getRow()==position.getRow()) ||
                    (Math.abs(this.position.getRow()-position.getRow())
                            ==Math.abs(this.position.getCol()-position.getCol())));
        }
    @Override
    public String getPieceName()
    {
        return "queen";
    }
}
