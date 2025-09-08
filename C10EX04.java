package Etapa2;
import java.util.Scanner;
public class C10EX04 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double bdi, quant, custoU, custoT=0, custoP, precoF, bdiTax;
        String nome;

        System.out.print("Insira a BDI (Bonificação e Despesas Indiretas) em %: ");
        bdi = teclado.nextDouble();
        teclado.nextLine();

        do {

            System.out.print("Insira o nome do produto: ");
            nome = teclado.nextLine();

            if (!nome.equalsIgnoreCase("Fim")){

                System.out.print("Insira a quantidade do produto: ");
                quant = teclado.nextDouble();

                System.out.print("Insira preço unitário do produto: ");
                custoU = teclado.nextDouble();
                teclado.nextLine();

                custoP = quant * custoU;

                System.out.println(String.format("%.2f", custoP));

                custoT += custoP;

            }
        }while (!nome.equalsIgnoreCase("Fim"));

        bdiTax = ((float) bdi /100) * custoT;
        precoF = custoT + bdiTax;

        System.out.println("BDI: "+String.format("%.2f", bdiTax));
        System.out.println("Preço final: "+String.format("%.2f", precoF));


        teclado.close();
    }
}
