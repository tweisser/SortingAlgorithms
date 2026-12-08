package lgh.gui.bardiagram;
import java.awt.Color;
import javax.swing.JComponent;
import lgh.Settings.GUISettings;

public class Bar extends JComponent{
    public int height; 
    private int value;
    public int width;
    public int nwx;
    public int nwy;
    public Color color;

    public Bar(int value, int total, int screenx, int screeny, int top, int i){ //total = wie viele bars es gibt; screenx / screeny = maße des bildschirms !MANATEE kann später durch dimension ersetzt werden
        this.value = value;
        color = GUISettings.getColor(i, GUISettings.colorScheme);
        setDimensions(value, total, screenx, screeny, top, i);
    }

    private void setDimensions(int value, int total, int screenx, int screeny, int top, int i) {
        width = (screenx/total);
        double a = screeny;
        a /= top;
        a *= GUISettings.MARGIN;
        a*= value;
        System.out.println(a);
        height = (int) a; //((screeny - (screeny/20))/top)*value;
        nwx = i*width;
        nwy = screeny-height;
        //System.out.println(value + " " + total + " " + screenx + " " +  screeny + " " + top + " " + i);
    }

}
