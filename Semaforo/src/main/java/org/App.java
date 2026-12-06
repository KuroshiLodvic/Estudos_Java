package org;

public class App {
    public static void main(String[] args) {
        System.out.println(Semaforo.getEstado());
        Semaforo.transicao();

        System.out.println(Semaforo.getEstado());
        Semaforo.transicao();

        System.out.println(Semaforo.getEstado());
        Semaforo.transicao();

        System.out.println(Semaforo.getEstado());
    }
}
