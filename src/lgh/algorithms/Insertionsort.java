package lgh.algorithms;
import lgh.events.CompareEvent;
import lgh.events.MoveEvent;
import lgh.model.DataSet;
import lgh.playback.EventRecorder;
public class Insertionsort extends SortingAlgorithm{
    public Insertionsort(DataSet data){
        this.data = data.clone(); 
    }    
    @Override 
    public EventRecorder sort() {      
        int n = data.getLength();   
        for (int i = 1; i <= n; i++){
        for (int j = i; j>=0; j--){
        if(data.get(j)>data.get(i)){
        recorder.add(new CompareEvent(i,j, true));
        recorder.add(new MoveEvent(i,j+1));
        data.move(i,j+1);
        }
        else if (j == 0 && data.get(j) < data.get(i)){
            recorder.add(new MoveEvent(i,0));
            data.move(i,0);
        }
        else{recorder.add(new CompareEvent(i,j,false));}
        }
}
return recorder;
}}