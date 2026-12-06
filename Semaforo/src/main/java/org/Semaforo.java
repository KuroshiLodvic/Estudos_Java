package org;

import java.util.Objects;

public class Semaforo {

    public static final String COR_VERDE = "Verde";
    public static final String COR_VERMELHO = "Vermelho";
    public static final String COR_AMARELO = "Amarelo";

//    "verde" => "amarelo"
//    "amarelo" => "vermelho"
//    "vermelho" => "verde"

    private static String estado;

    public Semaforo(String estado){
        this.estado = Semaforo.COR_VERMELHO;
    }

    public static String getEstado() {
        return estado;
    }

    private void setEstado(String cor){
        if (cor.equals(Semaforo.COR_VERDE) ||
                cor.equals(Semaforo.COR_AMARELO) ||
                cor.equals(Semaforo.COR_VERMELHO)) {
            this.estado = cor;
        }
    }

    public static void transicao(){
        if (estado.equals(Semaforo.COR_VERMELHO)){
            estado = Semaforo.COR_VERDE;
        }
        else if (estado.equals(Semaforo.COR_VERDE)){
            estado = Semaforo.COR_AMARELO;
        }
        else if (estado.equals(Semaforo.COR_AMARELO)){
            estado = Semaforo.COR_VERMELHO;
        }
    }
}
