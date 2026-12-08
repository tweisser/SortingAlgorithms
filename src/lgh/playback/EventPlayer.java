package lgh.playback;

import lgh.events.SortEvent;
import lgh.model.DataSet;

public class EventPlayer{
    /**
     * This class processes the events from eventrecorder and lets the gui fetch its events 
     * @param events
     */
    public int position = 0; 
    public EventRecorder recorder = new EventRecorder(); 
    public DataSet data = new DataSet(); 

    public EventPlayer(EventRecorder events, int stepcount, int speed){
        this.recorder = events; 
        
    }

    public DataSet next(int speed, int stepcount){
        for(int i = 1; i<= stepcount; i++){
        SortEvent event = recorder.get(position); 
        data = event.apply(data.clone());}
        try{Thread.sleep(1000/speed);} catch (InterruptedException e){Thread.currentThread().interrupt();
        }
        return data;}}
