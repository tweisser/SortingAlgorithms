package lgh.gui; 

import javax.swing.JButton;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;

public class SideScreen extends JPanel {
    private JButton start = new JButton("Start"); 

    public SideScreen(){
        start.setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setBackground(GUISettings.SIDE_SCREEN_BACKGROUND);
        setPreferredSize(GUISettings.SIDE_SCREEN_SIZE);
        add(start); 

        start.addActionListener(e -> {
            // Code to be executed when the button is clicked
            if (start.getText().equals("Start")) {
                start.setText("Pause");
            } else {
                start.setText("Start");
            }
        });

    }
}
