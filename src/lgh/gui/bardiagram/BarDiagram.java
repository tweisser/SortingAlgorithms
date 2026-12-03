package lgh.gui.bardiagram;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;

public class BarDiagram extends JPanel{
    private int size;
    private Bar[] bars;

    public BarDiagram(int screenx, int screeny){
        int[] values = {1, 2, 3, 4, 5}; // MANATEE!! Hier values aus anderem bereich importieren
        this.size = values.length;
        bars = new Bar[size];
        int top = 0;
        for(int i: values){
            if(i>top){
                top = i;
            }
        }
        for(int i = 0; i<size; i++){
            bars[i] = new Bar(values[i], size, screenx, screeny, top, i);
        }

        setPreferredSize(new Dimension(GUISettings.MAIN_SCREEN_WIDTH,GUISettings.MAIN_SCREEN_HEIGHT));        setVisible(true);
        revalidate();
        repaint();
    }
    @Override
    protected void paintComponent(Graphics g) { //Das am besten alles zu Bar rüber
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(1));
        for(Bar b: bars){
            g2.setColor(b.color);
            g2.fillRect(b.nwx, b.nwy, b.width, b.height);
        }
    }
}
