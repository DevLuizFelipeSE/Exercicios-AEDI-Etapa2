package Etapa2;

import java.util.Scanner;

public class C11EX02c {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String nome, classific, nomMenorAp = "";
        double valorApl, somaB = 0, valorTot = 0, menorAp = Double.MAX_VALUE, mediaB;
        int contB = 0, contP = 0, contO = 0;

        do {

            System.out.print("Insira seu nome: ");
            nome = teclado.nextLine();

            if (!nome.equalsIgnoreCase("X")) {

                System.out.print("Insira o valor aplicado: ");
                valorApl = teclado.nextDouble();
                teclado.nextLine();

                valorTot += valorApl;

                if (valorApl <= 1000) {

                    classific = "Bronze";
                    contB++;
                    somaB += valorApl;

                } else if (valorApl <= 5000) {

                    classific = "Prata";
                    contP++;

                } else {

                    classific = "Ouro";
                    contO++;

                }

                if (valorApl < menorAp) {

                    menorAp = valorApl;
                    nomMenorAp = nome;

                }

                System.out.println("Nome: " + nome);
                System.out.println("Classificação: " + classific);

            }

        } while (!nome.equalsIgnoreCase("X"));

        mediaB = somaB / contB;

        System.out.println();
        System.out.println();
        System.out.println("Quantidade de clientes em Bronze:" + contB);
        System.out.println("Quantidade de clientes em Prata:" + contP);
        System.out.println("Quantidade de clientes em Ouro:" + contO);
        System.out.println("Média dos valores aplicados (Bronze): " + mediaB);
        System.out.println("Volume total de aplicações: " + String.format("%.2f", valorTot));
        System.out.println("Menor aplicação: " + nomMenorAp);

        teclado.close();

    }
}
