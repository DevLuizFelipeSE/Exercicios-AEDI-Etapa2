package Etapa2;
import java.util.Scanner;
public class C10EX03 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double alfa, raio, area, pi=3.1416;

        System.out.print("Insira o vaor do ângulo do setor: ");
        alfa = teclado.nextDouble();

        do {

            System.out.print("Insira o raio do setor: ");
            raio = teclado.nextDouble();

            if (raio != -1){
                area = (alfa * pi * Math.pow(raio, 2)) / 360;
                System.out.println(area);
            }


        }while (raio != -1);

        teclado.close();
    }
}
