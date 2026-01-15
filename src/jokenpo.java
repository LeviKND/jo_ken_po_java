import java.util.Random;
import java.util.Scanner;

public class jokenpo {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Random gerador = new Random();

        String[] opcoes = {"Pedra", "Papel", "Tesoura"};

        System.out.println(
                """
                        Escolha uma opçâo
                        0-Pedra
                        1-Papel
                        2-Tesoura
                        """
        );
        int escolhaUsuario = leitor.nextInt();

        if (escolhaUsuario < 0 || escolhaUsuario > 2){
            System.out.println("Opção invalida! Tente novamente.");
        } else {
            int escolhaComputador = gerador.nextInt(3);

            System.out.println("\nVocê escolheu:" + opcoes[escolhaUsuario]);
            System.out.println("O computador escolheu:" + opcoes[escolhaComputador]);

            if (escolhaUsuario == escolhaComputador) {
                System.out.println("Empate");
            } else if ((escolhaUsuario == 0 && escolhaComputador == 2) ||
                       (escolhaUsuario == 1 && escolhaComputador == 0) ||
                       (escolhaUsuario == 2 && escolhaComputador == 1)) {
                System.out.println("Vitoria");
            } else {
                System.out.println("Perdeu");
            }
        }
        leitor.close();
    }

        }


