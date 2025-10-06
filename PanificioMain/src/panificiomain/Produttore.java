package panificiomain;

public class Produttore extends Thread{
    Cella cella;

    public Produttore(Cella cella) {
        this.cella = cella;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; ++i) {
            synchronized(cella) {
            while (!cella.scrivibile) {
            try {
                cella.wait();
            } catch (InterruptedException e) {
            return;
            }
        }
        ++(cella.valore);
        cella.scrivibile = false; // cede il turno
        cella.notify(); // risveglia il consumatore
        System.out.println("Prodotto: " + i);
        }
        }
    }
}
