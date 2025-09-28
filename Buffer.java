public class Buffer {
        private int[] buffer;
        private int capacity;
        private int count=0;
        private  int in =0;
        private int ou=0;

    public Buffer(int size) {
        capacity = size;
        buffer = new int[capacity];
    }


    public  synchronized  void produce(int item) throws InterruptedException{
            while(count==capacity){
                wait();
            }
            buffer[in]=item;
            in=(in+1)%capacity;
            count++;
            System.out.println("produced " + item);
            notify();
        }

        public  synchronized  int consume()throws  InterruptedException
        {
            while(count ==0){
                wait();
            }
            int item=buffer[ou];
            ou=(ou+1)%capacity;
            count--;
            System.out.println("consumed" +item);
            notify();
            return item;
        }
    }

