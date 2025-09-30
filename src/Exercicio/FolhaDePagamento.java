package Exercicio;

import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

public class FolhaDePagamento {
    public static void main(String[] args) {
       
        DecimalFormat df = new DecimalFormat("#,##0.00");

       
        List<Funcionario> funcionarios = new ArrayList<>();
        
        
        funcionarios.add(new FuncionarioCLT("Ana Souza", "111.111.111-11", 3000.00));
        funcionarios.add(new FuncionarioPJ("Beto Costa", "222.222.222-22", 5000.00));
        funcionarios.add(new FuncionarioComissionado("Caio Lima", "333.333.333-33", 1500.00, 850.00));
        funcionarios.add(new FuncionarioCLT("Dora Reis", "444.444.444-44", 4500.00));
        
        System.out.println("--- Geração da Folha de Pagamento ---");
        System.out.println();

       
        for (Funcionario f : funcionarios) {
            String tipoFuncionario = f.getClass().getSimpleName();
            double salarioCalculado = f.calcularSalario(); 
            
            System.out.println("Funcionário: " + f.getNome());
            System.out.println("  Tipo: " + tipoFuncionario);
            System.out.println("  Salário Base: R$ " + df.format(f.getSalarioBase()));
            
            
            if (f instanceof FuncionarioComissionado) {
                 FuncionarioComissionado fc = (FuncionarioComissionado) f;
                 System.out.println("  Comissão: R$ " + df.format(fc.getComissao()));
            }

            System.out.println("  Salário Final: R$ " + df.format(salarioCalculado));
            System.out.println("-------------------------------------");
        }
        
        System.out.println("\n--- Fim da Folha de Pagamento ---");
    }
}
