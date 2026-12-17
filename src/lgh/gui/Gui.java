package lgh.gui;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;
import lgh.model.DataSet;
import lgh.model.Model;
public class Gui extends JFrame {
    Model model; 
    JPanel mainScreen;
    JPanel sideScreen;

    public Gui(){
        model = new Model(new DataSet()); 
        mainScreen = new MainScreen(model);
        sideScreen = new SideScreen();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(false); 
        setSize(new Dimension(GUISettings.SCREEN_WIDTH,GUISettings.SCREEN_HEIGHT));
        setLayout(new BorderLayout()); 
        add(mainScreen, BorderLayout.CENTER); 
        add(sideScreen, BorderLayout.WEST);
        setResizable(false);
        setVisible(true); 
    }

    public static void main(String[] args) {
        Gui gui = new Gui();
    }

}
