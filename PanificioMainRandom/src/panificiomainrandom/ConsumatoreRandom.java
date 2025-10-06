package panificiomainrandom;

public class ConsumatoreRandom extends Thread{
    CellaRandom cella;

    public ConsumatoreRandom(CellaRandom cella) {
        this.cella = cella;
    }
    
    
    @Override
    public void run() {
    for (int i = 0; i < 10; i++) {
        synchronized (cella) {
        while (cella.scrivibile!=1) {
        try {
            cella.wait();
        } catch (InterruptedException e) {
            return;
        }
    }
    cella.scrivibile = 2; // cede il turno
    cella.notifyAll(); // notifica il produttore
    System.out.println("Consumato Primo: " + cella.valore);
    }
    }
    }
}
