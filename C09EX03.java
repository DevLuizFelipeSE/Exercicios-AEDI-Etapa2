package Etapa2;
import java.util.Scanner;
public class C09EX03 {

//    Aluno = Luiz Felipe Schuvarz Eleutério


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int i;
        double num, den, serie=0;

        System.out.print("Insira a quantidade de repetições a serem feitas: ");
        i = teclado.nextInt();


        for (int aux=1; aux<=i; aux++) {
            num = 1 + Math.sqrt(4*aux);
            den = aux * 3;
            serie += num / den;
        }
//        serie = ?;
        System.out.print("Valor da Série = "+serie);

    }
}
