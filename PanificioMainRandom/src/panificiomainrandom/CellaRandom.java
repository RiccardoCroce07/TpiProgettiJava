package panificiomainrandom;

public class CellaRandom {
    int valore = 0;
    int scrivibile = 0;

    public synchronized void produci(int i) throws InterruptedException {
        while (scrivibile!=0)
            wait();
        valore = i;
        scrivibile = 1;
        notify();
    }
    
    public synchronized int consumaprimo() throws InterruptedException {
        while (scrivibile!=1)
            wait();
        scrivibile=2;
        notify();
        return valore;
    }    
    
    public synchronized int consumasecondo() throws InterruptedException {
        while (scrivibile!=2)
            wait();
        scrivibile=0;
        notify();
        return valore;
    }    
}
