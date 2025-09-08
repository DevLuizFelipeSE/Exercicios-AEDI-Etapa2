package Etapa2;

public class C09EX11B {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        double num, den, serie=0;

        for (int aux=1; aux<=100; aux++) {
            num = aux*3-2;
            den = Math.sqrt(aux*3+4);
            serie += num / den;
        }
        serie = (5/3.0) * serie;
        System.out.print("Valor da Série = "+serie);

    }
}
