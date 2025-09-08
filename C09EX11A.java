package Etapa2;

public class C09EX11A {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double num, den, serie=0;

        for (int aux=1; aux<=100; aux++) {
            num = aux+(aux*7-6);
            den = Math.pow(4, aux-1);
            serie += num / den;
        }
        serie = Math.pow(serie, 1/3.0);
        System.out.print("Valor da Série = "+serie);

    }
}
