package lgh.gui.bardiagram;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;
import lgh.model.DataSet;

public class BarDiagram extends JPanel{
    private int barWidth;
    private Bar[] bars;

    public BarDiagram(DataSet dataSet){
        bars = new Bar[dataSet.getLength()];
        barWidth = GUISettings.BAR_DIAGRAM_WIDTH / dataSet.getLength();

        for(int i = 0; i<dataSet.getLength(); i++){
            bars[i] = new Bar(dataSet.get(i), barWidth, dataSet.getMax(), i);
        }

        setPreferredSize(new Dimension(GUISettings.BAR_DIAGRAM_WIDTH,GUISettings.BAR_DIAGRAM_HEIGHT));        
        setBackground(GUISettings.BAR_DIAGRAM_COLOR);
        setVisible(true);
        revalidate();
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) { //Das am besten alles zu Bar rüber
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        for(Bar b: bars){
            b.draw(g2);
        }

    }
}
