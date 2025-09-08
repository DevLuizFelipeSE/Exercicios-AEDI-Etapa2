package Etapa2;
import java.util.Scanner;
public class C09EX09 {

//    Aluno = Luiz Felipe Schuvarz Eleutério


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double num, den, serie=0;
        int i;

        System.out.print("Insira a quantidade de termos a serem calculados: ");
        i = teclado.nextInt();

        for (int aux=1; aux<=i; aux++) {
            num = Math.pow(3, aux+1);
            den = (aux+9) * Math.pow(aux, 2);
            serie += num / den;
        }
        serie = 100-Math.pow(serie, 3);
        System.out.print("Valor da Série = "+serie);

    }
}
