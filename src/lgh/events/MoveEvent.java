package lgh.events;
import lgh.model.DataSet;
import lgh.events.CompareEvent;

public class MoveEvent extends SortEvent{
    int i;
    int j;

  public MoveEvent(int i, int j){
    this.i=i;
    this.j=j;
  }
  public DataSet apply(DataSet data){
  data.move(i,j);
  return data;
}
}
