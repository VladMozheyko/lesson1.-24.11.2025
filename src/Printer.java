import java.util.concurrent.TimeUnit;

// Каждый объект имеет монитор
public class Printer {

    /**
     * Метод для вывода на консоль
     * @param text то что выводим
     */
    public synchronized void render(String text){
        try {
            TimeUnit.MILLISECONDS.sleep((long)(Math.random()*200));          // Засыпаем в диапазоне до 200 миллисекунд
            System.out.println("");
            TimeUnit.MILLISECONDS.sleep((long)(Math.random()*200));
            System.out.print("{ " +Thread.currentThread().getName() + " ");
            TimeUnit.MILLISECONDS.sleep((long)(Math.random()*200));
            System.out.print(text + " " + Thread.currentThread().getName());
            TimeUnit.MILLISECONDS.sleep((long)(Math.random()*200));
            System.out.print(" } " + Thread.currentThread().getName());
        }
        catch (Exception ex){

        }
    }


    public synchronized void example(){

    }

}