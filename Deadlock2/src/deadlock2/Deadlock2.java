package deadlock2;

class Condivisa {

private int valore = 0;

synchronized void prova1(Condivisa s2) {
System.out.println("Inizia il test1...");
valore = (int) Math.floor(Math.random() * 101);
System.out.println("Numero prodotto dal test1: " + valore);
System.out.println("Finisce il test1");
}

synchronized void prova2(Condivisa s1) {
System.out.println("Inizia il test2...");
valore = (int) Math.floor(Math.random() * 101);
System.out.println("Numero prodotto dal test2: " + valore);
System.out.println("Finisce il test2");
}
}
/*class Condivisa {

private int valore = 0;

void prova1(Condivisa s2) {
Condivisa c1 = this.hashCode() < s2.hashCode() ? this : s2;
Condivisa c2 = this.hashCode() < s2.hashCode() ? s2 : this;

synchronized (c1) {
synchronized (c2) {
System.out.println("Inizia il test1...");
valore = (int) Math.floor(Math.random() * 101);
System.out.println("Numero prodotto dal test1: " + valore);
System.out.println("Finisce il test1");
}
}
}

void prova2(Condivisa s1) {
Condivisa c1 = this.hashCode() < s1.hashCode() ? this : s1;
Condivisa c2 = this.hashCode() < s1.hashCode() ? s1 : this;

synchronized (c1) {
synchronized (c2) {
System.out.println("Inizia il test2...");
valore = (int) Math.floor(Math.random() * 101);
System.out.println("Numero prodotto dal test2: " + valore);
System.out.println("Finisce il test2");
}
}
}
}*/

class Thread1 extends Thread {

    private Condivisa s1;

    public Thread1(Condivisa s1) {
        this.s1 = s1;
    }

    @Override
    public void run() {
        s1.prova1(s1);
    }
}

class Thread2 extends Thread {
    private Condivisa s1;

    public Thread2(Condivisa s1) {
        this.s1 = s1;
    }

    @Override
    public void run() {
        s1.prova2(s1);
    }
}

public class Deadlock2 {

    public static void main(String[] args) {

        Condivisa s1 = new Condivisa();

        Thread1 t1 = new Thread1(s1);
        Thread2 t2 = new Thread2(s1);
        
        t1.start();
        t2.start();
    }
}
