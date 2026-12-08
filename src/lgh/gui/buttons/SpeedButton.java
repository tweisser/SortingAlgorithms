package lgh.gui.buttons;

import lgh.Settings.GUISettings;

public class SpeedButton extends MyButton {
    private String text = "Speed: slow"; 
    
    public SpeedButton(){
        setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setText(text); 
        
        addActionListener(e -> {
            // Code to be executed when the button is clicked
            if (getText().equals("Speed: slow")) {
                setText("Speed: medium");
            } else if (getText().equals("Speed: medium")){
                setText("Speed: fast");
            } else if (getText().equals("Speed: fast")){
                setText("Speed: very fast");
            } else if (getText().equals("Speed: very fast")){
                setText("Speed: ultrafast");
            } else if (getText().equals("Speed: ultrafast")){
                setText("Speed: slow");
            }
        });
    }
}
