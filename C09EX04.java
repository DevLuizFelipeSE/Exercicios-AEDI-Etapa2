package Etapa2;
import java.util.Scanner;
public class C09EX04 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        double num, den, serie=0;
        int i;

        System.out.print("Insira a quantidade de termos: ");
        i = teclado.nextInt();

        for (int aux=1; aux<=i; aux++) {
            num = ((aux*4)-3) * ((aux*4)-2);
            den = ((aux*4)-1) * (aux*4);
            serie += num / den;
        }
        serie = Math.sqrt(serie);
        System.out.print("Valor da Série = "+serie);

    }
}
