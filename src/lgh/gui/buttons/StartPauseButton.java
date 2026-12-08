package lgh.gui.buttons;

import lgh.Settings.GUISettings;

public class StartPauseButton extends MyButton {
    private String text = "Start"; 
    
    public StartPauseButton(){
        setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setText(text); 
        
        addActionListener(e -> {
            // Code to be executed when the button is clicked
            if (getText().equals("Start")) {
                setText("Pause");
            } else {
                setText("Start");
            }
        });
    }
}
