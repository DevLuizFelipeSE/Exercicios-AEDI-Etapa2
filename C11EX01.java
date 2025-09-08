package Etapa2;
import java.util.Scanner;
public class C11EX01 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int aux, x=0, cont=0;
        double fX, media;

        System.out.print("Insira a quantidade de repetições a serem executadas: ");
        aux = teclado.nextInt();
        
        for (int i = 1; i <= aux; i+=2){
            fX = Math.pow(i,2) + ((4*i-2)/ 5.0);
            x += fX;
            cont++;
            System.out.println("F(x)= "+fX);
        }

        media = x / (double)cont;

        System.out.println("média = "+String.format("%.0f", media));

        teclado.close();

    }
}
