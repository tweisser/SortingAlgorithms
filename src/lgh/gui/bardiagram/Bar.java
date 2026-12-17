package lgh.gui.bardiagram;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;

import lgh.Settings.GUISettings;

public class Bar {
    private int value;
    public int width;
    public int height; 
    public int nwx;
    public int nwy;
    public Color color;

    public Bar(int value, int width, int top, int i){ 
        //total = wie viele bars es gibt;
        //top = maximum der Werte
        this.value = value;
        this.width = width;
        calcHeight(top);
        calcPos(i);
        color = GUISettings.getColor(i, GUISettings.colorScheme); 
    }

    private void calcHeight(int top){
        height = (int) (GUISettings.BAR_DIAGRAM_HEIGHT*value/top);
    }

    private void calcPos(int i){
        nwx = i*width;
        nwy = GUISettings.BAR_DIAGRAM_HEIGHT-height;
    }

    public void draw(Graphics2D g2){
        g2.setStroke(new BasicStroke(1)); //set stroke width in Settings
        g2.setColor(color);
        g2.fillRect(nwx, nwy, width, height);
    }
}
