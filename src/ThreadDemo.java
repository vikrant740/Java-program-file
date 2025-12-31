
class Mythread extends Thread
{
    @Override
    public void run() {
        for(int i=0; i<5; i++)
        {
            System.out.println("child thread");
        }
      //  System.out.println("Thread child class");
    }
}





public class ThreadDemo {
    public static void main(String[] args) {
       Mythread t= new Mythread();
       t.start();
for(int i=0;i<5;i++) {

    System.out.println("main");
}




    }
}
