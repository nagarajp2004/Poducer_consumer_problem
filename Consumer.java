public class Consumer extends  Thread{

     private  Buffer buffer;

     public Consumer(Buffer buffer){
         this.buffer=buffer;
     }
     public void run(){
         for(int i=1;i<=10;i++){
             try{
                 buffer.consume();
                 Thread.sleep(5000);
             }catch (InterruptedException e){
                 e.printStackTrace();
             }
         }
     }


}
