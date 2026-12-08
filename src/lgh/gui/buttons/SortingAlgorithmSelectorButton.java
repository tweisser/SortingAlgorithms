package lgh.gui.buttons;

import lgh.Settings.GUISettings;

public class SortingAlgorithmSelectorButton extends MyButton {
    private String text = "Sorting Algorithm: "; 
    
    public SortingAlgorithmSelectorButton(){
        setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setText(text); 
        
        addActionListener(e -> {
            // Code to be executed when the button is clicked
        });
    }
}
