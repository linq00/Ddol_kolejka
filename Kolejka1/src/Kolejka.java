import java.util.ArrayList;

public class Kolejka {

    ArrayList<Integer> queue = new ArrayList();


    public void enqueue(int wartosc){
        queue.add(wartosc);
    }

    public int dequeue(){

        if(queue.isEmpty()){
//            throw new RuntimeException("kolejka jest pusta");
//
            System.out
        }



       return queue.remove(0);
    }





}
