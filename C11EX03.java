package Etapa2;

import java.util.Scanner;

public class C11EX03 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner arquivo = new Scanner(
                C10EX08.class.getResourceAsStream("c11ex03.txt"));

        double multa = 0, valorT = 0;
        int dia, pontos, contPont = 0;
        String placa;

        do {

            dia = arquivo.nextInt();
            arquivo.nextLine();

            if (dia != 99) {

                placa = arquivo.nextLine();

                pontos = arquivo.nextInt();

                if (pontos == 3) {

                    multa = 42;

                } else if (pontos == 5) {

                    multa = 108;

                } else if (pontos == 8) {

                    multa = 479;

                    if (dia <= 15) {

                        contPont++;

                    }

                }

                valorT += multa;

                System.out.println("Placa: " + placa);
                System.out.println("Valor da multa: " + multa);

            }

        } while (dia != 99);

        System.out.println("Quantidade de multas com pontuação 8 da primeira quinzena do mês: " + contPont);
        System.out.println("Valor total arrecadado com as multas: " + valorT);

        arquivo.close();

    }
}
