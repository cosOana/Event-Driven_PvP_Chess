import java.util.Objects;

public abstract class Piece {
    protected final String color;
    protected Position position;
    protected boolean captured;

    public Piece(String color, Position position) {
        this.color = color;
        this.position = position;
        this.captured = false;
    }

    public String getColor() {
        return color;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;

    }

    public boolean isCaptured()
    {
        return captured;
    }
    public void setCaptured(boolean captured)
    {
        this.captured=captured;
    }
    @Override
    public boolean equals(Object o)
    {
        if(this==o)
            return true;
        if(o==null || this.getClass()!=o.getClass())
            return false;
        Piece piece=(Piece) o;
        return captured==piece.captured && Objects.equals(color, piece.color) && Objects.equals(position, piece.position);
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(color, position, captured);
    }
    public abstract boolean moveValidate(Position position);
    public abstract String getPieceName();
    public String getImagePath()
    {
        return "/images/" + color + "_" +getPieceName() + ".png";
    }
}
