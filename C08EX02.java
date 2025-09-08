package Etapa2;
import javax.swing.JOptionPane;
public class C08EX02 {

//    Aluno Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

//        Cria as variáveis
        String notaFStr, faltasStr;

//        Cria a repetição
        for (int aux = 1; aux <= 50; aux++){
            notaFStr = JOptionPane.showInputDialog(null,
                    "Insira sua nota final:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double notaF = Double.valueOf(notaFStr);

//            Cria a condição para parar o programa
            if (notaF == -1)
                break;

            faltasStr = JOptionPane.showInputDialog(null,
                    "Insira seu número de faltas:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            double faltas = Double.valueOf(faltasStr);

//            Cria as condições de aprovação ou reprovação
                if (notaF >= 65 && faltas <= 16){
                    JOptionPane.showMessageDialog(null,
                            "APROVADO",
                            "",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "REPROVADO",
                            "",
                            JOptionPane.ERROR_MESSAGE);
                }
        }
    }
}
