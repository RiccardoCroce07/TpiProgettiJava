package pizzerandom;

public class ProduttorePizze extends Thread{
    CellePizze pizze;

    public ProduttorePizze(CellePizze pizze) {
        this.pizze = pizze;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; ++i) {
            synchronized(pizze) {
            while (pizze.scrivibile!=0) {
            try {
                pizze.wait();
            } catch (InterruptedException e) {
                return;
            }
        }
        pizze.valore = (int) (Math.random()*101);
        pizze.scrivibile = 1; // cede il turno
        pizze.notifyAll(); // risveglia il consumatore
        System.out.println("Prodotto: " + pizze.valore);
        }
        }
    }
}
