import javax.swing.*;

public class GameSession extends JPanel implements Runnable{
    protected static final int DISPLAY_W=800;
    protected static final int DISPLAY_H=600;
    protected Thread session;
    protected Board board;
    protected BoardEventBus bus;

    public void init(){
        bus=new BoardEventBus();
        board=new Board(DISPLAY_W, DISPLAY_H, bus);
        this.add(board);
        bus.subscribe(event->onSquareClicked(event));
    }

    public void launch(){
        session=new Thread(this);
        session.start();//starts run
    }

    @Override
    public void run() {
        while(session!=null){

        }
    }

    public void update(){

    }

    public void react(){

    }

    public void onSquareClicked(SquareClickEvent event){
        Position p=event.getPosition();
    }
}
