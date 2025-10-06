package pizzerandom;

public class Consumatore1Pizze extends Thread{
    CellePizze pizze;

    public Consumatore1Pizze(CellePizze pizze) {
        this.pizze = pizze;
    }
    @Override
    public void run() {
        int valoretot;
        for (int i = 1; i <= 10; ++i) {
            synchronized(pizze) {
            while (pizze.scrivibile!=1) {
            try {
                pizze.wait();
            } catch (InterruptedException e) {
                return;
            }
        }
        valoretot = pizze.valore/2;
        if(pizze.valore%2==1){
            valoretot++;
        }
        pizze.scrivibile = 2; // cede il turno
        pizze.notifyAll(); // risveglia il consumatore
        System.out.println("Consumato1: " + valoretot);
        }
        }
    }
}
