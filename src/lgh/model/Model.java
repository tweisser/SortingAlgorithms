package lgh.model;

import lgh.playback.EventPlayer;

public class Model {
    DataSet dataSet;
    EventPlayer eventPlayer;
    
    public Model(DataSet dataSet){
        this.dataSet = dataSet;
    }

    public DataSet getDataSet(){
        return dataSet;
    }

    
}