package lgh.gui; 

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;
import lgh.gui.bardiagram.BarDiagram;
import lgh.model.Model;

public class MainScreen extends JPanel {
    BarDiagram barDiagram;
    public MainScreen(Model model){
        setPreferredSize(new Dimension(GUISettings.MAIN_SCREEN_WIDTH, GUISettings.BAR_DIAGRAM_WIDTH));
        setBackground(java.awt.Color.WHITE);
        setVisible(true);

        barDiagram = new BarDiagram(model.getDataSet());
        add(barDiagram, BorderLayout.CENTER);
        revalidate();
        repaint();
    }



}
