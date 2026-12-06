package lab06;

import lab06.exception.CampoVazioException;
import lab06.exception.NotaInvalidaException;

public class Discente {
    // Atributos
    private String nome;
    private String matricula;
    private float nota1;
    private float nota2;

    // Construtores
    Discente(){}

    Discente(String nome, String matricula){
        if (nome.isEmpty() || matricula.isEmpty()) {
            throw new CampoVazioException();
        }

        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = 0.0f;
        this.nota2 = 0.0f;
    }

    // Métodos
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome.isEmpty()) {
            throw new CampoVazioException();
        } else {
            this.nome = nome;
        }
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        if (matricula.isEmpty()){
            throw new CampoVazioException();
        } else {
            this.matricula = matricula;
        }
    }
    public float getNota1() {
        return nota1;
    }
    public void setNota1(float nota1) {
        if (nota1 < 0.0f || nota1 > 10.0f){
            throw new NotaInvalidaException();
        } else {
            this.nota1 = nota1;
        }
    }
    public float getNota2() {
        return nota2;
    }
    public void setNota2(float nota2) {
        if (nota2 < 0.0f || nota2 > 10.0f){
            throw new NotaInvalidaException();
        } else {
            this.nota2 = nota2;
        }
    }
}
