package Etapa2;
import javax.swing.JOptionPane;
import java.util.Scanner;

public class C08EX15 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String nome, cargo,nomMaior = "", cargoMaior = "";
        double salario, media = 0, salarioMaior = 0, mediaSalario = 0;
        int idade, cont = 0;

        Scanner arquivo = new Scanner(
                C08EX15.class.getResourceAsStream("c08ex15.txt"));

        for (int i=1; i<=7; i++){
            nome = arquivo.nextLine();
            cargo = arquivo.nextLine();
            salario = arquivo.nextDouble();
            idade = arquivo.nextInt();
            arquivo.nextLine();

            if (salario > 10000 && idade > 50){
                JOptionPane.showMessageDialog(null,
                        "O funcionário é sênior");
            }

            if (idade <= 18){
                cont++;
                mediaSalario += salario;
            }

            if (i == 1 || salario > salarioMaior){
                salarioMaior = salario;
                cargoMaior = cargo;
                nomMaior = nome;
            }
        }

        media = mediaSalario / cont;

        JOptionPane.showMessageDialog(null,
                "A média dos salários dos funcionários com até 18 anos é: R$"+String.format("%.2f", media)+"\n\n o funcionário de maior salário é: "+nomMaior+" ("+cargoMaior+")");
    }
}
