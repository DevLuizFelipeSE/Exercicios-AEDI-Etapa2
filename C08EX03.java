package Etapa2;
import javax.swing.JOptionPane;
public class C08EX03 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

//        Cria as variáveis
        String notaFStr, faltasStr;
        int contadorA = 0, contadorR = 0;

//        Cria a repetição
        for (int aux = 1; aux <= 50; aux++){
            notaFStr = JOptionPane.showInputDialog(null,
                    "Insira sua nota final:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double notaF = Double.valueOf(notaFStr);

            faltasStr = JOptionPane.showInputDialog(null,
                    "Insira seu número de faltas:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double faltas = Double.valueOf(faltasStr);

//            Cria as condições de aprovação ou reprovação e adiciona o contador
            if (notaF >= 65 && faltas <= 16){
                contadorA++;

            } else {
                contadorR++;
            }
        }

//        Imprime os resultados
        JOptionPane.showMessageDialog(null,
                "O número de aprovados foi "+contadorA+" e o número de reprovados foi "+contadorR,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
