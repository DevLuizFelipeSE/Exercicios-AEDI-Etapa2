package Etapa2;
import java.util.Scanner;

public class C08EX31 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner arquivo = new Scanner(
                C08EX31.class.getResourceAsStream("c08ex31.txt"));


        double salario, salarioMin, menorSal=0, media, soma=0;
        String nome, cargo, descricao, nomMenSal="", descriMenSal="";
        int contG, contC=0, contP=0, contO=0, contA=0, contX=0, quant=0;


        for (int i=1; i<=7; i++){


            System.out.print("Insira o nome do funcionário: ");
            nome = arquivo.nextLine();

            System.out.print("insira o código do cargo: ");
            cargo = arquivo.nextLine();

            System.out.print("Insira o salário: ");
            salario = arquivo.nextDouble();
            arquivo.nextLine();
            System.out.println();


            if (cargo.equalsIgnoreCase("c")){

                descricao = "Engenheiro Calculista";
                salarioMin = 2500;
                if (salario < salarioMin){
                    System.out.println("ABAIXO DO SALÁRIO MÍNIMO!");
                } else {
                    contC++;
                }

            }else if (cargo.equalsIgnoreCase("p")){

                descricao = "Engenheiro Projetista";
                salarioMin = 4650;
                if (salario < salarioMin){
                    System.out.println("ABAIXO DO SALÁRIO MÍNIMO!");
                } else {
                    contP++;
                }

            } else if (cargo.equalsIgnoreCase("o")){

                descricao = "Engenheiro de Obra";
                salarioMin = 3200;
                if (salario != salarioMin){
                    System.out.println("ABAIXO DO SALÁRIO MÍNIMO!");
                } else {
                    contO++;
                }

            }else if (cargo.equalsIgnoreCase("a")){

                descricao = "Engenheiro Administrador";
                salarioMin = 5100;
                if (salario < salarioMin){
                    System.out.println("ABAIXO DO SALÁRIO MÍNIMO!");
                } else {
                    contA++;
                }
                quant++;
                soma += salario;

            } else {
                descricao = "Outros";
                if (salario >= 5000){
                    contX++;
                }
            }

            if (salario < menorSal || i ==1){
                menorSal = salario;
                nomMenSal = nome;
                descriMenSal = descricao;
            }

        }
        contG = contC+contO+contA+contP;
        media = soma / quant;

        System.out.println();
        System.out.println("Média dos salários dos Administradores: "+String.format("%.2f", media));
        System.out.println("Quantidade de engenheiros com salário igual ou superior ao mínimo: "+contG);
        System.out.println("Quantidade de funcionários de outros cargos com salário maior que 5000: "+contX);
        System.out.println("O funcionário de menor saláro é: "+nomMenSal+" - "+menorSal+" - "+descriMenSal);
    }
}
