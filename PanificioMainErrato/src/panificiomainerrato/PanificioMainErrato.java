package panificiomainerrato;

public class PanificioMainErrato {
    public static void main(String[] args) {
        CellaErrata cella = new CellaErrata();
        ProduttoreErrato produttore = new ProduttoreErrato(cella);
        ConsumatoreErrato consumatore = new ConsumatoreErrato(cella);
        
        produttore.start();
        consumatore.start();
    }
}