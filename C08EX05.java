package Etapa2;
import javax.swing.JOptionPane;
public class C08EX05 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

//        Cria as variáveis
        String votoStr, vencedor;
        int contF = 0, contC = 0, contB = 0;

//        Cria o laço de repetição
        for (int aux = 1; aux <= 100; aux++){

//            Solicita o voto do usuário e transforma em Integer
            votoStr = JOptionPane.showInputDialog(null,
                    "Insira 1 para Fulano, 2 para Ciclano ou 3 para Beltrano:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int voto = Integer.valueOf(votoStr);

//            Cria as condições para os contadores
            switch (voto){
                case 1 -> contF++;
                case 2 -> contC++;
                case 3 -> contB++;
            }
        }
//            Calcula o vencedor
        if (contF > contC && contF > contB){
            vencedor = "Fulano";
        } else if (contC > contB && contC > contF) {
            vencedor = "Ciclano";
        } else{
            vencedor = "Beltrano";
        }
//            Imprime os resultados
        JOptionPane.showMessageDialog(null,
                "O candidato vencedor foi "+vencedor,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
