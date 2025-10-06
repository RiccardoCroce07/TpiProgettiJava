package deadlockamicierr;

public class DeadlockAmiciErr {

    static class Amici {

        private final String name;

        public Amici(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        public synchronized void parla(Amici parlo) {
            System.out.println(this.name + ": Ciao " + parlo.getName() + "! Come stai? ");
            System.out.format("""
                              (%s: %s deve rispondere! Finch\u00e8 non risponde io non posso parlare...!)%n
                              """, this.name, parlo.getName());
        }

        public synchronized void risponde(Amici parlo) {
            System.out.format("%s: Ciao %s! Sto bene, e tu? \n", parlo.getName(), this.name);
            System.out.println("(" + parlo.getName() + ": "+ this.name +" deve rispondere! Finchè non risponde io non posso parlare...!)");
        }

        public synchronized void bene(Amici parlo) {
            System.out.println();
            System.out.println(this.name + ": Ciao " + parlo.getName() + "! Sto bene! ");
            System.out.format("""
        (%s: %s deve rispondere! Finch\u00e8 non risponde io non posso parlare...!)%n
        """, this.name, parlo.getName());
        }
    }

    public static void main(String[] args) {
        Amici alfonso = new Amici("Alfonso");
        Amici gastone = new Amici("Gastone");
        new Thread(() -> {
            alfonso.parla(gastone);
            alfonso.risponde(gastone);
            alfonso.bene(gastone);
        }).start();
        new Thread(() -> {
            gastone.parla(alfonso);
            gastone.risponde(alfonso);
            gastone.bene(alfonso);
        }).start();
    }
}
