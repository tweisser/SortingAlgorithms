package lgh.gui; 

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;

import javax.swing.JPanel;
import lgh.Settings.GUISettings;
import lgh.gui.bardiagram.BarDiagram;
import lgh.model.Model;

public class MainScreen extends JPanel {
    BarDiagram barDiagram;
    public MainScreen(Model model){
        setPreferredSize(GUISettings.MAIN_SCREEN_SIZE);
        setBackground(java.awt.Color.WHITE);
        setVisible(true);

        barDiagram = new BarDiagram(model.getDataSet());
        setLayout(new GridBagLayout());
        add(barDiagram);
        revalidate();
        repaint();
    }



}
