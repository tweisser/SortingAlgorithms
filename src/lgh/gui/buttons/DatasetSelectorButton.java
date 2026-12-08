package lgh.gui.buttons;

import lgh.Settings.GUISettings;

public class DatasetSelectorButton extends MyButton {
    private String text = "DataSet: "; 
    
    public DatasetSelectorButton(){
        setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setText(text); 
        
        addActionListener(e -> {
            // Code to be executed when the button is clicked
        });
    }
}
