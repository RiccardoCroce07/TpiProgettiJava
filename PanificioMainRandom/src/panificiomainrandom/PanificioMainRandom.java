package panificiomainrandom;

public class PanificioMainRandom {
    public static void main(String[] args) {
        CellaRandom cella = new CellaRandom();
        ProduttoreRandom produttore = new ProduttoreRandom(cella);
        ConsumatoreRandom consumatore = new ConsumatoreRandom(cella);
        ConsumatoreSecondoRandom consumatoresecondo = new ConsumatoreSecondoRandom(cella);
        
        produttore.start();
        consumatore.start();
        consumatoresecondo.start();
    }
    
}
