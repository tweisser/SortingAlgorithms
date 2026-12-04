package lgh.gui;
import java.awt.Color;

public class ColorManager{
    public static Color getColor(int i){
        return switch (i%3) {
            case 0 -> new Color(0, 20, 110);
            case 1 -> new Color(0, 100, 105);
            case 2 -> new Color(95, 0, 95);
            default -> new Color(0);
        };
    }
}