package Etapa2;

import javax.swing.JOptionPane;
import java.util.Scanner;
public class C08EX13 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        String nomeCidade, nomMenorPop = "";
        int populacao, qtdEleitor, qtdHomem, qtdMulher, somaHM, contPop = 0, contMul = 0, menorPop = 0;
        double pctgEleitor;

        Scanner arquivo = new Scanner(
                C08EX13.class.getResourceAsStream("c08ex13.txt"));

        for (int i = 1; i <= 5; i++){


            nomeCidade = arquivo.nextLine();

            populacao = arquivo.nextInt();

            qtdEleitor = arquivo.nextInt();

            qtdHomem = arquivo.nextInt();

            qtdMulher = arquivo.nextInt();
            arquivo.nextLine();

            pctgEleitor = ((float) qtdEleitor / populacao) * 100;

            JOptionPane.showMessageDialog(null,
                    "A porcentagem de eleitores dessa cidade é: "+String.format("%1.2f",pctgEleitor)+"%",
                    "",
                    JOptionPane.INFORMATION_MESSAGE);

            somaHM = qtdMulher + qtdHomem;

            if (somaHM != populacao){
                JOptionPane.showMessageDialog(null,
                        "A soma de homens e mulheres difere da população. Reveja os valores.",
                        "",
                        JOptionPane.INFORMATION_MESSAGE);
            }
            if (populacao >= 1000000) {
                contPop++;
            }
            if (qtdMulher > qtdHomem){
                contMul++;
            }
            if (i == 1 || populacao < menorPop) {
                menorPop = populacao;
                nomMenorPop = nomeCidade;
            }
        }

        JOptionPane.showMessageDialog(null,
                "O total de cidades com a população acima de 1 milhão de habitantes é "+contPop+"\n\nO total de cidades com população feminina maior que masculina é "+contMul+
                "\n\nO nome da cidade com menor população é :"+nomMenorPop+" com população de "+menorPop+" habitantes.",
                "",
                JOptionPane.INFORMATION_MESSAGE);

    }
}
