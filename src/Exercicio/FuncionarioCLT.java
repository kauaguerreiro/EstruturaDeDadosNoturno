package Exercicio;

public class FuncionarioCLT extends Funcionario {
	
	public FuncionarioCLT(String nome, String cpf, double salarioBase) {
        super(nome, cpf, salarioBase);
    }
	
    public double calcularSalario() {
        return getSalarioBase() * 1.10;
    }
}


