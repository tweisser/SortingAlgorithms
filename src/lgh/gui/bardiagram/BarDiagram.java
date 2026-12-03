package lgh.gui.bardiagram;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import lgh.model.DataSet;

public class BarDiagram extends JPanel{
    private int nBars; 
    private int totalHeight = 400; 
    private int totalWidth; 
    private DataSet data = new DataSet(); 
    private int startingX = 0; 
    private int startingY = 500;

    
    public BarDiagram(){}; 

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g; 
        g2.setColor(Color.BLACK); 
        int height = 0;
        //for (int i=0; i<data.getLength(); i++){
           // g2.fillRect(20*i, 100, data.get(i)*40, 20); 

        //}
    }

    public void paintBars(){
        int height = 0;
        for (int i=0; i<data.getLength(); i++){
            g2.fillRect(30*i, 100, 20, data.get(i)*40); 

        }
    }



}
