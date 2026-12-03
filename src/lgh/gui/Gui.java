package lgh.gui;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;
import javax.swing.JPanel;
public class Gui extends JFrame {
    private static int x = 800;
    private static int y = 500;
    public Gui(){
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        JPanel mainScreen = new MainScreen(this);
        JPanel sideScreen = new SideScreen();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(false); 
        setSize(new Dimension(x, y));
        setLayout(new BorderLayout()); 
        add(mainScreen, BorderLayout.CENTER); 
        add(sideScreen, BorderLayout.WEST);
        setVisible(true); 
    }
    public static void main(String[] args) {
        Gui gui = new Gui();    
    }

    public int getx(){
        return x;
    }
    public int gety(){
        return y;
    }

}
