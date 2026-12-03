package lgh.events;
import lgh.model.DataSet;;

public abstract class SortEvent {
    
    public abstract DataSet apply(DataSet data);
} 