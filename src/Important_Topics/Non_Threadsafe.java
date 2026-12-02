package Important_Topics;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Non_Threadsafe {

    public static void main(String[] args) {

        List<String> list=new CopyOnWriteArrayList<>();
        list.add("first");
        list.add("Second");
        list.add("Third");
        list.add("forth");
        list.add("fifth");
        list.add("six");

        Runnable t1=() ->{
            // thread 1- task
         for(String str :list) {
             System.out.println(str);
             try {
                 Thread.sleep(1000);
             } catch (InterruptedException e) {
                e.printStackTrace();
             }
         }
        };

        Runnable t2=() -> {
            // thread 2-task
            list.add("new item");
            list.add("new item");
            list.add("new item");
        };

        //starting thread

        new Thread(t1).start();
        new Thread(t2).start();



    }
}
