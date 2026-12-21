import java.util.Objects;

public class Position {
    private final int row;
    private final int col;
    public Position(int row, int col)
    {
        this.row=row;
        this.col=col;
    }
    public int getRow()
    {
        return row;
    }
    public int getCol()
    {
        return col;
    }
    public boolean isValid()
    {
        return row>=0 && row<8 && col>=0 && col<8;
    }
    @Override
    public boolean equals(Object o)
    {
        if(this==o)
            return true;
        if(o==null || this.getClass() != o.getClass()) {
            return false;
        }
        Position other=(Position)o;
        return this.row==other.row && this.col==other.col;
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(getClass(), row, col);
    }

}
