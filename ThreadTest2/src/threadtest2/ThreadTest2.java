/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package threadtest2;

/**
 *
 * @author 20213
 */
public class ThreadTest2 {
    public static void main(String args[]) {
        Thread thread1, thread2, thread3, thread4;
        thread1 = new Thread(new EsempioThread2("thread1"));
        thread2 = new Thread(new EsempioThread2("thread2"));
        thread3 = new Thread(new EsempioThread2("thread3"));
        thread4 = new Thread(new EsempioThread2("thread4"));
        System.err.println("\nI thread stanno per partire");
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        System.err.println("I thread sono partiti\n");
    }
}
