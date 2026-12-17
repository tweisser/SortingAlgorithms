package lgh.Settings;

import java.awt.Color;
import java.awt.Dimension; 


public class GUISettings {
    /**
     * Todo: 
     * Possibly a loading bar screen
     * 
     */

    public static int colorScheme = 0;

    public static final int SCREEN_WIDTH = 800;
    public static final int SCREEN_HEIGHT = 500;
    public static final Dimension SCREEN_SIZE = new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT);
    public static final Color SCREEN_BACKGROUND = Color.decode("000000");

    public static final int SIDE_SCREEN_WIDTH = (int) (SCREEN_WIDTH*0.15);
    public static final int SIDE_SCREEN_HEIGHT = SCREEN_HEIGHT;
    public static final Dimension SIDE_SCREEN_SIZE = new Dimension(SIDE_SCREEN_WIDTH, SIDE_SCREEN_HEIGHT);
    public static final Color SIDE_SCREEN_BACKGROUND = Color.decode("#a23b54");

    public static final int MAIN_SCREEN_WIDTH = (int) (SCREEN_WIDTH*0.85); 
    public static final int MAIN_SCREEN_HEIGHT = (int) (SCREEN_HEIGHT*0.85);
    public static final Dimension MAIN_SCREEN_SIZE = new Dimension(MAIN_SCREEN_WIDTH, MAIN_SCREEN_HEIGHT);
    public static final Color MAIN_SCREEN_BACKGROUND = Color.decode("#e9dccb");
    public static final int BAR_DIAGRAM_WIDTH = (int) (MAIN_SCREEN_WIDTH*0.85); 
    public static final int BAR_DIAGRAM_HEIGHT = (int) (MAIN_SCREEN_HEIGHT*0.85);
    public static final Dimension BAR_DIAGRAM_SIZE = new Dimension(MAIN_SCREEN_WIDTH, MAIN_SCREEN_HEIGHT);
    public static final Color BAR_DIAGRAM_COLOR = Color.decode("#e9dccb");
    // Font settings

    // Color composition
    public static final Color COLOR_BORDEAUX = Color.decode("#6b1e3a");
    public static final Color COLOR_OLIVE = Color.decode("#3f4a22");
    public static final Color COLOR_SAND = Color.decode("#e9dccb");
    public static final Color COLOR_ROSE = Color.decode("#a23b54");

    // Default constructor (private to prevent instantiation)
    private GUISettings() {}; 
    public static final double MARGIN = 0.95;

    // Button settings
    public static final int BUTTON_START_WIDTH = 30;
    public static final int BUTTON_START_HEIGHT = 100; 
    public static final Dimension BUTTON_START_SIZE = new Dimension(BUTTON_START_HEIGHT, BUTTON_START_WIDTH);

    public static Color getColor(int i, int colorScheme){

        switch (colorScheme) {
            case 0:
                switch (i%3) {
                    case 0: return new Color(0, 20, 110);
                    case 1: return new Color(0, 100, 105);
                    case 2: return new Color(95, 0, 95);
                }
            default:
                switch (i%3) {
                    case 0: return new Color(0, 0, 255);
                    case 1: return new Color(0, 255, 0);
                    case 2: return new Color(255, 0, 0);
                }
        }
        return null;
    }


    

}