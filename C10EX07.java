package Etapa2;
import java.util.Scanner;
public class C10EX07 {

//    Aluno = Luiz Felipe Schuvarz Eleutério


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double populacao, taxa=0.003, contaminados=1;
        int dias=0, anos, meses, diasRest;

        System.out.print("Insira a quantidade total da população: ");
        populacao = teclado.nextDouble();

        do {
            contaminados += contaminados * taxa;
            dias++;
        }while (contaminados < populacao);

        anos = dias / 365;
        diasRest = dias % 365;
        meses = diasRest / 30;
        dias = diasRest % 30;

        System.out.println();
        System.out.println("Anos: "+anos);
        System.out.println("Meses: "+meses);
        System.out.println("Diass: "+dias);

        teclado.close();

    }
}
