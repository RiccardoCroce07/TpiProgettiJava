package panificiomainrandom;

public class ConsumatoreSecondoRandom extends Thread{
    CellaRandom cella;
    
    public ConsumatoreSecondoRandom(CellaRandom cella) {
        this.cella = cella;
    }

    @Override
    public void run() {
    for (int i = 0; i < 10; i++) {
        synchronized (cella) {
        while (cella.scrivibile!=2) {
        try {
            cella.wait();
        } catch (InterruptedException e) {
            return;
        }
    }   
    cella.scrivibile = 0;
    cella.notifyAll(); // notifica il produttore
    System.out.println("Consumato Secondo: " + cella.valore);
    }
    }
    }
}
