package lgh.gui;
import java.awt.Color;

public class ColorManager{
    public static Color getColor(int i){
        switch (i%3) {
            case 0: return new Color(0, 0, 255);
            case 1: return new Color(0, 255, 0);
            case 2: return new Color(255, 0, 0);
            default: return new Color(0);
        }
    }
}