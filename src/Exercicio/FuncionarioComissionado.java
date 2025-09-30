package Exercicio;

public class FuncionarioComissionado extends Funcionario {

    private double comissao; 

    public FuncionarioComissionado(String nome, String cpf, double salarioBase, double comissao) {
        super(nome, cpf, salarioBase);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    public double calcularSalario() {
        return getSalarioBase() + comissao;
    }
}
