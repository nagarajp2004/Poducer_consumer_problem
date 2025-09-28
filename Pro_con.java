


public class Pro_con
{
    public static  void main(String[] args){
        Buffer buffer = new Buffer(5); // buffer size 5
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();
    }

}
