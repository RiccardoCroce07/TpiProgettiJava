package panificiomain;

public class PanificioMain {
    public static void main(String[] args) {
        Cella cella = new Cella();
        Produttore produttore = new Produttore(cella);
        Consumatore consumatore = new Consumatore(cella);
        
        produttore.start();
        consumatore.start();
    }
}