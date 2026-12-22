import javax.swing.*;
import java.awt.*;

public class Board {
    protected final int maxCol=8;
    protected final int maxRow=8;
    Board(){
        JFrame a =new JFrame("CHESS");
        a.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel boardStrucutre=new JPanel(new GridLayout(maxCol,maxRow,1,1));
        for(int row=0;row<maxRow;row++){
            for(int col=0;col<maxCol;col++){
                JButton square=new JButton();
                square.setOpaque(true);//inherited from javax.swing.JComponent
                square.setBorderPainted(false);//inherited from javax.swing.AbstractButtton
                square.setBackground((row+col)%2==0? Color.WHITE:Color.GREEN);//from JComponent
                boardStrucutre.add(square);
            }
        }
        a.setContentPane(boardStrucutre);
        a.pack();
        a.setLocationRelativeTo(null);
        a.setVisible(true);
    }
    /*main for testing
    public static void main(String[] args){
        Board board=new Board();
    }*/
}
