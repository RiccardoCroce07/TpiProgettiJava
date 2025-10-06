/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package threadtest2;

/**
 *
 * @author 20213
 */
public class EsempioThread2 implements Runnable {

    String name;
    private int sleepTime;

    public EsempioThread2(String name) {
        this.name = name;
// pausa fra 0 e 5 secondi
        sleepTime = (int) (Math.random() * 5000);
        System.out.println("Name: " + name + "; sleep: " + sleepTime);
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; ++i) {
            System.out.println(name + " : in esecuzione.");
            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
            }
        }
        System.err.println(name + " finito");
    }

}
