package pizzerandom;

public class Consumatore2Pizze extends Thread{
    CellePizze pizze;

    public Consumatore2Pizze(CellePizze pizze) {
        this.pizze = pizze;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; ++i) {
            synchronized(pizze) {
            while (pizze.scrivibile!=2) {
            try {
                pizze.wait();
            } catch (InterruptedException e) {
                return;
            }
        }
        pizze.scrivibile = 0; // cede il turno
        pizze.notifyAll(); // risveglia il consumatore
        System.out.println("Consumato2: " + pizze.valore/2);
        }
        }
    }
}
