import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) {
        Human vlad = new Human(1, "Vlad", 27);
        Human vlad1 = vlad;
        vlad.setAge(28);

        System.out.println(vlad1.getAge());
        Human vlad2 = (Human) vlad.clone();

        vlad.setAge(29);
        System.out.println(vlad2.getAge());

        Printer printer = new Printer();
       // printer.render("Привет");

        // TODO Разобрать пример с принтером. Придумать что-то свое для многопоточной реализации. Сделать класс для работы со строками - предусмотреть многопоточную и однопоточную реализацию


        Lock lock = new ReentrantLock();


            List<Thread> a = new ArrayList<>(10);
            for (int i = 0; i < 4; i++) {
                String s = "MyThread " + i;
                a.add(new Thread(new Runnable() {
                    @Override
                    public void run() {
                        //   Printer.render("------"+s);
                        try {
                            //    lock.tryLock(10, TimeUnit.SECONDS);
                            printer.render("--------" + s);
                        } catch (Exception ex) {

                        } finally {
                            //  lock.unlock();
                        }


                    }
                }));
            }



        for (int i = 0; i < a.size(); i++) {
            a.get(i).start();
        }
     }
}