import java.util.ArrayList;
import java.util.List;

public class BoardEventBus {
    protected final List<SquareClickListener> listeners=new ArrayList<>();

    public void subscribe(SquareClickListener listener){
        listeners.add(listener);
    }

    public void unsubscribe(SquareClickListener listener){
        listeners.remove(listener);
    }

    public void retain(Position p){
        SquareClickEvent event=new SquareClickEvent(p);
        for(SquareClickListener listener : listeners){
            listener.onSquareClicked(event);
        }
    }
}
