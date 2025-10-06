package deadlock1;

public class Deadlock1 {

    public static void main(String[] args) {
        final Object risorsa1 = "oggetto-risorsa1";
        final Object risorsa2 = "oggetto-risorsa2";

        class MioThread1 extends Thread {

            @Override
            public void run() {
                synchronized (risorsa1) {
                    System.out.println(getName() + ": oggetto-risorsa 1 bloccata");
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                    }
                    System.out.println(getName() + ": oggetto-risorsa 1 rilasciata");
            }
                synchronized (risorsa2) {
                    System.out.println(getName() + ": oggetto-risorsa 2 bloccata");
                }
                System.out.println(getName() + ": oggetto-risorsa 2 rilasciata");
                }
            
        }

        class MioThread2 extends Thread {

            @Override
            public void run() {
                synchronized (risorsa2) {
                    System.out.println(getName() + ": oggetto-risorsa 2 bloccata");
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                    }
                    System.out.println(getName() + ": oggetto-risorsa 2 rilasciata");
            }
                synchronized (risorsa1) {
                    System.out.println(getName() + ": oggetto-risorsa 1 bloccata");
                }
                System.out.println(getName() + ": oggetto-risorsa 1 rilasciata");
            }
            

        }
        
        MioThread1 t1 = new MioThread1();
        MioThread2 t2 = new MioThread2();
        t1.start();
        t2.start();
        
        /*MioThread1 t1 = new MioThread1();
        MioThread1 t2 = new MioThread1();
        t1.start();
        t2.start();*/
    }
}
