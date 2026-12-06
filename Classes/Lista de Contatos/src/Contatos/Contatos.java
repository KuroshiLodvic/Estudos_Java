package Contatos;

import javax.swing.*;

class Contatos {
    // Atributos
    String nome;
    String numero;
    String email;

    // Construtores
    public Contatos() {}

    public Contatos(String nome, String numero, String email) {
        this.nome = nome;
        this.numero = numero;
        this.email = email;
    }

    // Métodos
    void exibirNome() {
        String msg = String.format("Nome do contato: %s", this.nome);
        JOptionPane.showMessageDialog(null, msg);
    }
    void exibirDados(){
        String msg = String.format("Nome: %s\nNúmero de telefone: %s\nE-mail: %s", this.nome, this.numero, this.email);
        JOptionPane.showMessageDialog(null, msg);
    }
}
