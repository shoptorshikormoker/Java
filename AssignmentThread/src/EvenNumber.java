public class EvenNumber extends Thread {
    @Override
    public void run(){
        for(int i =1; i<=1000;i++){
            if(i%2 == 0){
                IO.println("Even: " + i);
            }
        }

    }

}
