package Etapa2;
import java.util.Scanner;
public class C10EX01 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double valor=0, multa, media, soma=0;
        int cont=0;

        do {

            System.out.print("Insira o valor da multa: ");
            valor = teclado.nextDouble();

            if (valor != -1){

                multa = valor * 0.10;

                soma+=multa;
                cont++;

                System.out.println(multa);
            }

        } while (valor != -1);

        media = (float) soma / cont;

        System.out.println("A média foi: "+String.format("%.2f", media));

        teclado.close();
    }
}
