package Etapa2;

public class C08EX23 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

        int n1, n2, n3 ,n4, cont=0, soma=0;
        double media;
        for (int i=1000; i<=9999; i++){
            n1 = i % 10;
            n2 = i / 10 % 10;
            n3 = i / 100 % 10;
            n4 = i / 1000;

            if (n1 == n4 && n2 == n3){
                cont++;
                soma+= i;
                System.out.println(i);
            }
        }
        media = (float) soma / cont;

        System.out.println(media);

    }
}
