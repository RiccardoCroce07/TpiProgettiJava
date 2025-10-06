package panificiomainerrato;

public class CellaErrata {
    int valore = 0;
    boolean scrivibile = true;

    public synchronized void produci(int i) throws InterruptedException {
        while (! scrivibile)
            wait();
        valore = i;
        scrivibile = false;
        notify();
    }
    
    public synchronized int consuma() throws InterruptedException {
        while (scrivibile)
            wait();
        scrivibile = true;
        notify();
        return valore;
    }    
}