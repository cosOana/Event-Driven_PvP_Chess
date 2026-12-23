import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Board extends JPanel{
    protected final int maxCol=8;
    protected final int maxRow=8;
    protected final JButton[][] s;
    protected final Map<String, ImageIcon> iconH;
    protected final int iconDim;
    Board(int width, int height, BoardEventBus bus){
        this.s=new JButton[maxRow][maxCol];
        this.iconH=new HashMap<>();
        this.iconDim=Math.min(width/maxCol,height/maxRow)-5;
        JPanel boardStructure=new JPanel(new GridLayout(maxRow,maxCol,1,1));
        this.add(boardStructure);
        boardStructure.setPreferredSize(new Dimension(width, height));//inherited from java.awt.Component
        for(int row=0;row<maxRow;row++){
            for(int col=0;col<maxCol;col++){
                final int r=row;
                final int c=col;
                JButton square=new JButton();
                square.setOpaque(true);//inherited from javax.swing.JComponent
                square.setBorderPainted(false);//inherited from javax.swing.AbstractButtton
                square.setFocusPainted(false);
                square.setBackground((row+col)%2==0? Color.WHITE:Color.GREEN);//from JComponent
                boardStructure.add(square);
                square.addActionListener(e -> bus.retain(new Position(r,c)));
                s[row][col]=square;
            }
        }
    }

    public String getKey(String color, String name){
        return color+"_"+name;
    }

    public void loadIcon(String keyColorComponent, String keyNameComponent, String path){
        if(keyColorComponent==null || keyNameComponent==null || path==null || path.isBlank()){
            return;
        }
        //try-with-resources-C11
        try(InputStream in=new BufferedInputStream(new FileInputStream(path))){
            BufferedImage raw=ImageIO.read(in);
            if(raw==null){
                System.out.println("Format nerecunoscut: " + path);
                return;
            }
            Image scaled=raw.getScaledInstance(iconDim, iconDim, Image.SCALE_SMOOTH);
            iconH.put(getKey(keyColorComponent,keyNameComponent), new ImageIcon(scaled));
        }catch(IOException e){
            System.out.println("Eroare incarcare imagine");
        }//FileNotFoundException este o subclasa a IOException
    }

    public void setLoc(int row, int col, Piece piece){
        if(piece==null || piece.isCaptured()){
            s[row][col].setIcon(null);
        }
        else{
            String key=getKey(piece.getColor(), piece.getPieceName());
            s[row][col].setIcon(iconH.get(key));
        }
    }

    public void refresh(ArrayList<Piece> board){
        for(int i=0;i<maxRow;i++){
            for(int j=0;j<maxCol;j++){
                s[i][j].setIcon(null);
            }
        }
        for(Piece piece : board){
            if(piece.getPosition()!=null){
                setLoc(piece.getPosition().getRow(), piece.getPosition().getCol(), piece);
            }
        }
        revalidate();
        repaint();
    }
}
