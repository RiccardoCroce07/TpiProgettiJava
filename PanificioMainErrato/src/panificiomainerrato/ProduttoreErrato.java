package panificiomainerrato;

public class ProduttoreErrato extends Thread{
    CellaErrata cella;
    public ProduttoreErrato(CellaErrata cella) {
        this.cella = cella;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; ++i) {
            synchronized (cella) {
                ++(cella.valore);
                System.out.println ("Prodotto: " + i);
            }
        }
    }
}