public class Main {

    public static void main(String[] args) {

        Kolejka k1 = new Kolejka();

     k1.enqueue(7);
        k1.enqueue(5);
        k1.enqueue(3);


        System.out.println(k1.dequeue());
        System.out.println(k1.dequeue());
        System.out.println(k1.dequeue());

        System.out.println(k1.dequeue());

    }
}
