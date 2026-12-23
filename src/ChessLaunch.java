import javax.swing.*;

public class ChessLaunch {
    public static void main(String[] args){
        JFrame a=new JFrame("CHESS");
        a.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        GameSession game=new GameSession();
        game.init();
        a.setContentPane(game);
        a.pack();
        a.setLocationRelativeTo(null);
        a.setVisible(true);
        game.launch();
    }
}
