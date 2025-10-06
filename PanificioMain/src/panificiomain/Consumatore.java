package panificiomain;

public class Consumatore extends Thread {
    Cella cella;

    public Consumatore(Cella cella) {
        this.cella = cella;
    }
    
    
    @Override
    public void run() {
    int valoreletto;
    for (int i = 0; i < 10; ++i) {
        synchronized (cella) {
        while (cella.scrivibile) {
        try {
        cella.wait();
        } catch (InterruptedException e) {
        return;
        }
    }
    valoreletto = cella.valore;
    cella.scrivibile = true; // cede il turno
    cella.notify(); // notifica il produttore
    System.out.println("Consumato: " + valoreletto);
    }
    }
    }
}
