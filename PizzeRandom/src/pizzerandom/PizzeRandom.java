package pizzerandom;

public class PizzeRandom {
    public static void main(String[] args) {
        CellePizze pizze = new CellePizze();
        ProduttorePizze produttore = new ProduttorePizze(pizze);
        Consumatore1Pizze consumatore1 = new Consumatore1Pizze(pizze);
        Consumatore2Pizze consumatore2 = new Consumatore2Pizze(pizze);
        
        produttore.start();
        consumatore1.start();
        consumatore2.start();
    }
    
}
