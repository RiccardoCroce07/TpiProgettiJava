package panificiomainerrato;

public class ConsumatoreErrato extends Thread{
    CellaErrata cella;
    
    public ConsumatoreErrato(CellaErrata cella) {
        this.cella = cella;
    }
    
    @Override
    public void run() {
        int valoreletto;
        for (int i = 0; i < 10; ++i) {
            synchronized (cella) {
                valoreletto = cella.valore;
                System.out.println ("Consumato: " + valoreletto);
            }
        }
    }
}