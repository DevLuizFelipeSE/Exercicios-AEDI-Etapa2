package Etapa2;

import java.util.Scanner;

public class C09EX05 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double num, den, serie=0;
        int i;

        System.out.print("Insira a quantidade de termos: ");
        i = teclado.nextInt();

        for (int aux=1; aux<=i; aux++) {
            num = (2*aux-2) + (3*aux);
            den = 6*aux+1;
            serie += num / den;
        }
        serie *= 5;
        System.out.print("Valor da Série = "+serie);

    }
}
