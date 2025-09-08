package Etapa2;
import javax.swing.JOptionPane;
public class C08EX04 {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

//        Cria as variáveis
        String idadeStr, nome;
        int cont1 = 0, cont2 = 0;

//        Cria o laço de repetição
        for (int aux = 1; aux <= 50; aux++){

//        Solicita o valor da variável ao usuário
            nome = JOptionPane.showInputDialog(null,
                    "Insira seu nome:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);

            idadeStr = JOptionPane.showInputDialog(null,
                    "Insira sua idade:",
                    "",
                    JOptionPane.QUESTION_MESSAGE);
            int idade = Integer.valueOf(idadeStr);

            if (idade <= 18){
                cont1++;
            } else {
                cont2++;
            }
        }

//        Imprime os resultados
        JOptionPane.showMessageDialog(null,
                "Até 18: "+cont1+"\nAcima de 18: "+cont2,
                "",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
