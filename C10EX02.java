package Etapa2;
import java.util.Scanner;
public class C10EX02 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double valor, media, soma=0;
        int cont=0, contMil=0;

        do {

            System.out.print("Insira o valor recebido: ");
            valor = teclado.nextDouble();

            if (valor != 0){
                cont++;
                soma+=valor;

                if (valor >= 1000){
                    contMil++;
                }
            }
        }while (valor != 0);

        media = soma / cont;

        System.out.println("Valor total recebido: "+soma);
        System.out.println("A média dos valores recebidos é: "+String.format("%.2f", media));
        System.out.println("A quantidade de valores recebidos acima de R$1000: "+contMil);

        teclado.close();
    }
}
