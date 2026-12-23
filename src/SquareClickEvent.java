public class SquareClickEvent {
    protected final Position p;

    SquareClickEvent(Position p){
        this.p=p;
    }

    public Position getPosition(){
        return this.p;
    }
}
