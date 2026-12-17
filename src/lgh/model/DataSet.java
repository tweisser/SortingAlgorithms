package lgh.model;

public class DataSet {

    private int[] data;
    private int length;
    private int max;
    private String name;
    
    
    public DataSet(int[] data, String name) {
        this.data = data;
        this.name = name;
        init();
    }
    
    public DataSet() {
        this.data = new int[] {0, 1, 2, 3, 9, 5, 6, 7, 8, 9, 10};
        this.name = "Testset";
        init();
    }

    public void swap(int i, int j) {
        int temporar = data[j];
        data[j] = data[i];
        data[i] = temporar;
    }
    public void move(int i, int j){
        int temporar = data[i];
        for(int a = i; a<j; a++){
            data[a] = data[a+1];}
            data[j] = temporar;

    }
    public DataSet clone(){
        return new DataSet(data.clone(), name);
    }

    public int get(int i){
        return data[i];
    }
    public int[] getData(){
        return data;
    }

    public int getLength(){
        return length;
    }
    public void print(){
        for (int i: data) {
            System.out.print(i);
        }
    }
    public void println(){
        print();
        System.out.println("");
    }

    public int getMax(){
        return max;
    }

    private void init() {
        length = data.length;
        max = 0;
        for (int i = 0; i< length; i++) {
            if (data[i]>max) {
                max = data[i];
            }
        }
    }

}
