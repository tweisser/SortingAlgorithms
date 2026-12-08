package lgh.playback;
import.lgh.events.CompareEvent;
import lgh.events.CompareEvent;
import lgh.events.SortEvent;
import lgh.model.DataSet;
import lgh.algorithms.Bubblesort;


public class EventPlayer{
    /**
     * This class processes the events from eventrecorder and lets the gui fetch its events 
     * @param events
     */
    private CompareEvent compare;
    private int position = 0; 
    private EventRecorder recorder = new EventRecorder(); 
    private DataSet data = new DataSet(); 
    private Bubblesort bubblesort; 
    public EventPlayer(){
        
        
    }

    public void next(int speed, int stepcount, boolean skipcompare){
        for(int i = 1; i<= stepcount; i++){
            SortEvent event = recorder.get(position); 
            //if(skipcompare = true ){
                //if(event.equals(compare))
            
        data = event.apply(data);}
        try{Thread.sleep(1000/speed);} catch (InterruptedException e){Thread.currentThread().interrupt();
        }
        data.println();}
    
    public void play(){
        recorder = bubblesort.sort();
        for(int i=0; i< data.getLength(); i++){
                next(1,1,false);
            
        }

        
        

    }
    }

        