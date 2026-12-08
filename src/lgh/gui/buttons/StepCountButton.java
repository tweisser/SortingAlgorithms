package lgh.gui.buttons;

import lgh.Settings.GUISettings;

public class StepCountButton extends MyButton {
    private String text = "Stepcount: 1"; 
    
    public StepCountButton(){
        setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setText(text); 
        
        addActionListener(e -> {
            // Code to be executed when the button is clicked
            if (getText().equals("Stepcount: 1")) {
                setText("Stepcount: 2");
            } else if (getText().equals("Stepcount: 2")){
                setText("Stepcount: 5");
            } else if (getText().equals("Stepcount: 5")){
                setText("Stepcount: 1");
            }
        });
    }
}
