
package progama;

import java.util.Scanner;

class Funcionario{
    String nome;
    double ValorPorHora;
    int horasTrabalhadas;
    
    double calcularSalario(){
        return ValorPorHora * horasTrabalhadas;
    }
}

public class POO {
    
    public static void main(String[] args) {
        Scanner leitura = new Scanner (System.in);
        
         //F1
        Funcionario funcionario1 = new Funcionario ();
        System.out.println("Informe os dados do primeiro funcionario:");
        System.out.print("Nome:");
        funcionario1.nome = leitura.nextLine();
        System.out.print("Valor por hora:");
        funcionario1.ValorPorHora = leitura.nextDouble();
        System.out.print("Horas trabalhadas:");
        funcionario1.horasTrabalhadas = leitura.nextInt();
        
        leitura.nextLine();
        
         //F2
        Funcionario funcionario2 = new Funcionario ();
        System.out.println("Informe os dados do segundo funcionario:");
        System.out.print("Nome:");
        funcionario2.nome = leitura.nextLine();
        System.out.print("Valor por hora:");
        funcionario2.ValorPorHora = leitura.nextDouble();
        System.out.print("Horas trabalhadas:");
        funcionario2.horasTrabalhadas = leitura.nextInt();
        
        //calculando e exibindo valor total pago
        
        double totalPago = funcionario1.calcularSalario() + funcionario2.calcularSalario();
        System.out.println("\nValor total pago aos funcionarios: " + totalPago);
        
        //exibindo 
        System.out.println("\nHoras trabalhadas por funcionarios:");
        System.out.println(funcionario1.nome +" : " + funcionario1.horasTrabalhadas +"horas");
        System.out.println(funcionario2.nome + " : " + funcionario2.horasTrabalhadas+ "horas");
        
        leitura.close();
        
        
        
        
        
        
        
    }
    
}
