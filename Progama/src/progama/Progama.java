
package progama;

import java.util.Scanner;

public class Progama {
    
    public static void main(String[] args) {
        Scanner leitura = new Scanner (System.in);
        
        //F1
        System.out.println("Informe os dados do primeiro funcionario:");
        System.out.print("Nome:");
        String nome1 = leitura.nextLine();
        System.out.print("Valor por hora:");
        double ValorPorHora1 = leitura.nextDouble();
        System.out.print("Horas trabalhadas:");
        int horasTrabalhadas1 = leitura.nextInt();
        
        leitura.nextLine();
        
        System.out.println("Informe os dados do segundo funcionario:");
        System.out.print("Nome:");
        String nome2 = leitura.nextLine();
        System.out.print("Valor por hora:");
        double ValorPorHora2 = leitura.nextDouble();
        System.out.print("Horas trabalhadas:");
        int horasTrabalhadas2 = leitura.nextInt();
        
        //calculo 
        
        double salario1 = ValorPorHora1 * horasTrabalhadas1;
        double salario2 = ValorPorHora2 * horasTrabalhadas2;
        
        //total
        double totalPago = salario1 + salario2;
        
        //exibir relatorio
        
        System.out.println("\nResumo de pagamento:");
        System.out.println("Funcionario 1 - Nome:" + nome1 + ", Salario: " + salario1);
        System.out.println("Funcionario 2 - Nome:" + nome2 + ", Salario: " + salario2);
        System.out.println("Valor total pago aos funcionarios: " + totalPago);
        leitura.close();




        
    }
    
}
