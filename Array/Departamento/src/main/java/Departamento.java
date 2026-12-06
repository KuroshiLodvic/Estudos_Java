import java.util.ArrayList;

public class Departamento {
    private String nome;
    private ArrayList<Funcionario> funcionarios;

    public Departamento(String nome) {
        this.nome = nome;
        this.funcionarios = new ArrayList<Funcionario>();
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    public boolean pesquisar(Funcionario f){
        if (this.funcionarios.contains(f)){
            return true;
        }
        return false;
    }

    public Funcionario pesquisarPorNome(String nome){
        for (Funcionario funcionario : this.funcionarios){
            if (funcionario.getNome() == nome){
                return funcionario;

            }
        }
//        return throw new FuncionarioNaoEncontradoException();
        return null;
    }

    public void adcionarFuncionario(Funcionario f){
        this.funcionarios.add(f);
    }

    public void removerrFuncionario(Funcionario f){
        this.funcionarios.remove(f);
    }
}
