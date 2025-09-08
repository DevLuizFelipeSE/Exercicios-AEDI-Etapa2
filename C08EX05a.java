package Etapa2;
import javax.swing.JOptionPane;
public class C08EX05a {

//    Aluno = Luiz Felipe Schuvarz Eleutério

    public static void main(String[] args) {

//        Cria as variáveis
        String votoStr, vencedor = "";
        int contF = 0, contC = 0, contB = 0, contN = 0;



//        Cria o laço de repetição
            for (int aux = 1; aux <= 6; aux++) {

//            Solicita o voto do usuário e transforma em Integer
                votoStr = JOptionPane.showInputDialog(null,
                        "Insira 1 para Fulano, 2 para Ciclano, 3 para Beltrano ou 0 para Nulo:",
                        "",
                        JOptionPane.QUESTION_MESSAGE);
                int voto = Integer.valueOf(votoStr);

//            Cria as condições para os contadores
                switch (voto) {
                    case 1 -> contF++;
                    case 2 -> contC++;
                    case 3 -> contB++;
                    case 0 -> contN++;
                }
            }


//            Calcula o vencedor

//            Se anular
            if (contN > contB && contN > contC && contN > contF){
                JOptionPane.showMessageDialog(null,
                        "A votação foi anulada",
                        "",
                        JOptionPane.ERROR_MESSAGE);
            }
//            Se fulano ganhar
            else if (contF > contC && contF > contB) {
                vencedor = "Fulano";
            }
//            Se ciclano canhar
            else if (contC > contB && contC > contF) {
                vencedor = "Ciclano";
            }
//            Se Beltrano ganhar
            else if (contB > contC && contB > contF) {
                vencedor = "Beltrano";
            } else if (contF == contB && contB == contC) {
                do {
                    for (int aux = 1; aux <= 6; aux++) {

//            Solicita o voto do usuário e transforma em Integer
                        votoStr = JOptionPane.showInputDialog(null,
                                "Insira 1 para Fulano, 2 para Ciclano, 3 para Beltrano ou 0 para Nulo:",
                                "",
                                JOptionPane.QUESTION_MESSAGE);
                        int voto = Integer.valueOf(votoStr);

//            Cria as condições para os contadores
                        switch (voto) {
                            case 1 -> contF++;
                            case 2 -> contC++;
                            case 3 -> contB++;
                            case 0 -> contN++;
                        }
                    }
//                    Se der neutro breaka
                    if (contN > contB && contN > contC && contN > contF){
                        break;
                    }
                } while (contF == contB && contF == contC);
            }
//            Se Fulano e Ciclano empatar
            else if (contF == contC) {
                do {
                    for (int aux = 1; aux <= 6; aux++) {

//            Solicita o voto do usuário e transforma em Integer
                        votoStr = JOptionPane.showInputDialog(null,
                                "Insira 1 para Fulano, 2 para Ciclano ou 0 para Nulo:",
                                "",
                                JOptionPane.QUESTION_MESSAGE);
                        int voto = Integer.valueOf(votoStr);

//            Cria as condições para os contadores
                        switch (voto) {
                            case 1 -> contF++;
                            case 2 -> contC++;
                            case 0 -> contN++;
                        }
                    }
//                    Se der neutro breaka
                    if (contN > contF && contN > contC){
                        break;
                    }
                } while (contF == contC);
            }
//            Se Fulano e Beltrano empatar
            else if (contF == contB) {
                do {
                    for (int aux = 1; aux <= 6; aux++) {

//            Solicita o voto do usuário e transforma em Integer
                        votoStr = JOptionPane.showInputDialog(null,
                                "Insira 1 para Fulano, 3 para Beltrano ou 0 para Nulo:",
                                "",
                                JOptionPane.QUESTION_MESSAGE);
                        int voto = Integer.valueOf(votoStr);

//            Cria as condições para os contadores
                        switch (voto) {
                            case 1 -> contF++;
                            case 3 -> contB++;
                            case 0 -> contN++;
                        }
                    }
//                    Se der neutro breaka
                    if (contN > contF && contN > contB){
                        break;
                    }
                } while (contF == contB);
            }
//            Se Beltrano e Ciclano
            else {
                do {
                    for (int aux = 1; aux <= 6; aux++) {

//            Solicita o voto do usuário e transforma em Integer
                        votoStr = JOptionPane.showInputDialog(null,
                                "Insira 2 para Ciclano, 3 para Beltrano ou 0 para Nulo:",
                                "",
                                JOptionPane.QUESTION_MESSAGE);
                        int voto = Integer.valueOf(votoStr);

//            Cria as condições para os contadores
                        switch (voto) {
                            case 2 -> contC++;
                            case 3 -> contB++;
                            case 0 -> contN++;
                        }
                    }
                    if (contN > contB && contN > contC){
                        break;
                    }
                } while (contB == contC);
            }

//        Condiões para um terceiro turno
        if (vencedor.equalsIgnoreCase("")) {
            JOptionPane.showMessageDialog(null,
                    "A votação foi anulada",
                    "",
                    JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                    "O candidato vencedor foi " + vencedor,
                    "",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
