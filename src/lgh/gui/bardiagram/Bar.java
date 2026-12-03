package lgh.gui.bardiagram;
import java.awt.Color;
import javax.swing.JComponent;
import lgh.gui.ColorManager;

public class Bar extends JComponent{
    public int height; 
    private int value;
    public int width;
    public int nwx;
    public int nwy;
    public Color color;

    public Bar(int value, int total, int screenx, int screeny, int top, int i){ //total = wie viele bars es gibt; screenx / screeny = maße des bildschirms !MANATEE kann später durch dimension ersetzt werden
        this.value = value;
        color = ColorManager.getColor(i);
        setDimensions(value, total, screenx, screeny, top, i);
    }

    private void setDimensions(int value, int total, int screenx, int screeny, int top, int i) {
        width = ((screenx-(screenx/20))/total);
        height = ((screeny - (screeny/20))/top)*value;
        nwx = i*width;
        nwy = screeny-height;
        System.out.println(height);
    }

}
