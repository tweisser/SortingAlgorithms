package lgh.events;

import lgh.model.DataSet;

public class RecursiveReturnEvent extends SortEvent{
      public DataSet apply(DataSet data){
        System.out.println("Dummy method used!");
        return data;
    }
}
