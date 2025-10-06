package panificiomainrandom;

public class ProduttoreRandom extends Thread{
    CellaRandom cella;

    public ProduttoreRandom(CellaRandom cella) {
        this.cella = cella;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; ++i) {
            synchronized(cella) {
            while (cella.scrivibile!=0) {
            try {
                cella.wait();
            } catch (InterruptedException e) {
                return;
            }
        }
        cella.valore = (int) (Math.random()*101);
        cella.scrivibile = 1; // cede il turno
        cella.notifyAll(); // risveglia il consumatore
        System.out.println("Prodotto: " + cella.valore);
        }
        }
    }
}
