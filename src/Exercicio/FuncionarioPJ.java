package Exercicio;

public class FuncionarioPJ extends Funcionario {
	
	public FuncionarioPJ(String nome, String cpf, double salarioBase) {
        super(nome, cpf, salarioBase);
    }
	
	public double calcularSalario() {
        return getSalarioBase();
    }

}
