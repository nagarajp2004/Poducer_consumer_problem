public class Producer extends  Thread{
     private Buffer buffer;

     public Producer(Buffer buffer)
     {
         this.buffer=buffer;
     }

     public void run(){
         for(int i=1;i<=10;i++){
             try{
                 buffer.produce(i);
                 Thread.sleep(500);
             }catch (InterruptedException e){
                 e.printStackTrace();
             }
         }
     }


}
