import javax.swing.*;
import java.awt.*;

public class Board extends JPanel{
    protected final int maxCol=8;
    protected final int maxRow=8;
    Board(int width, int height, BoardEventBus bus){
        JPanel boardStructure=new JPanel(new GridLayout(maxCol,maxRow,1,1));
        this.add(boardStructure);
        boardStructure.setPreferredSize(new Dimension(width, height));//inherited from java.awt.Component
        for(int row=0;row<maxRow;row++){
            for(int col=0;col<maxCol;col++){
                final int r=row;
                final int c=col;
                JButton square=new JButton();
                square.setOpaque(true);//inherited from javax.swing.JComponent
                square.setBorderPainted(false);//inherited from javax.swing.AbstractButtton
                square.setBackground((row+col)%2==0? Color.WHITE:Color.GREEN);//from JComponent
                boardStructure.add(square);
                square.addActionListener(e -> bus.retain(new Position(r,c)));
            }
        }
    }
}
