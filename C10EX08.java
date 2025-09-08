package Etapa2;
import java.util.Scanner;
public class C10EX08 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner arquivo = new Scanner(
                C10EX08.class.getResourceAsStream("c10ex08.txt"));

        String nome, nomMenorPop="";
        double populacao, eleitores, mulheres, homens, somaHeM, pctgEleitor, mediaHomem, menorPop=Double.MAX_VALUE, somapop=0, somaEleitor=0, somaHomens=0;
        int contCidades=0, contMulher=0;

        do {

            nome = arquivo.nextLine();

            if (!nome.equalsIgnoreCase("")){
                contCidades++;
            }

            populacao = arquivo.nextDouble();

            somapop += populacao;

            eleitores = arquivo.nextDouble();

            somaEleitor += eleitores;

            homens = arquivo.nextDouble();

            somaHomens += homens;

            mulheres = arquivo.nextDouble();
            arquivo.nextLine();

            somaHeM = homens + mulheres;
            if (somaHeM != populacao){
                System.out.println("A soma de Homens e Mulheres difere da população!");
            }

            if (mulheres > homens){
                contMulher++;
            }

            if (populacao < menorPop){
                menorPop = populacao;
                nomMenorPop = nome;
            }

        }while (!nome.equalsIgnoreCase("Zimbabue de Minas"));

        pctgEleitor = ((double) somaEleitor/somapop) * 100;
        mediaHomem = (double) somaHomens/ contCidades;

        System.out.println();
        System.out.println("A quantidade de cidades registradas no estado é: "+contCidades);
        System.out.println("A população total do estado é: "+somapop);
        System.out.println("A porgentagem de eleitores é: "+String.format("%.2f", pctgEleitor));
        System.out.println("A quantidade de cidades que a população feminina é maior que a população masculina é: "+contMulher);
        System.out.println("A média de homens é: "+mediaHomem);
        System.out.println("A cidade com menor população é: "+nomMenorPop);

        arquivo.close();

    }
}
