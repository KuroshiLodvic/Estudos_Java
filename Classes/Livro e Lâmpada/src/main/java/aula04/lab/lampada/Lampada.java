package aula04.lab.lampada;

public class Lampada {
    //Atributos
    public String tipo;
    public boolean estado;
    public String cor;

    //Construtor
    public Lampada(){
        estado = false;
        tipo = "LED";
        cor = "BRANCA";
    }

    public Lampada(String tipo, String cor){
        this.tipo = tipo.toUpperCase();
        this.estado = false;
        this.cor = cor.toUpperCase();
    }

    //Métodos
    public void ligar(){
        estado = true;
    }

    public void desligar(){
        estado = false;
    }

    public void alternarEstado(){
        estado = !estado;
    }

    public String getEstadoTexto(){
        if(estado){
            return "Ligada";
        }
        return "Desligada";
    }

    public String exibirInfo(){
        return String.format("Lâmpada %s - Cor %s - Estado %s", tipo, cor, getEstadoTexto());
    }

    public String toString(){
        return String.format("%s - %s - %s", tipo, cor, getEstadoTexto());
    }
}
