package lgh.gui;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;
public class Gui extends JFrame {
    private static int x = GUISettings.SCREEN_WIDTH;
    private static int y = GUISettings.SCREEN_HEIGHT;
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

    public int getx(){
        return x;
    }
    public int gety(){
        return y;
    }
    public static void main(String[] args) {
        Gui gui = new Gui();
    }

}
