import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // MENU DE PERSONAGENS
        System.out.println("Escolha seu personagem:");
        System.out.println("1. Guerreiro");
        System.out.println("2. Mago");
        System.out.println("3. Arqueiro");
        int escolhaPersonagem = sc.nextInt();

        // MENU DE ARMAS
        System.out.println("Escolha sua arma:");
        System.out.println("1. Espada");
        System.out.println("2. Arco");
        System.out.println("3. Cajado");
        int escolhaArma = sc.nextInt();

        Arma arma = switch (escolhaArma) {
            case 1 -> new Espada();
            case 2 -> new Arco();
            case 3 -> new Cajado();
            default -> new Espada();
        };

        Personagem jogador = switch (escolhaPersonagem) {
            case 1 -> new Guerreiro(arma);
            case 2 -> new Mago(arma);
            case 3 -> new Arqueiro(arma);
            default -> new Guerreiro(arma);
        };

        // INIMIGO FIXO
        Personagem inimigo = new Guerreiro(new Espada());

        System.out.println("Você escolheu: " + jogador.getNome() + " com " + arma.getNome());

        // LOOP DE BATALHA
        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\nSua vida: " + jogador.getVida() + " | Vida inimigo: " + inimigo.getVida());
            System.out.println("1. Atacar");
            System.out.println("2. Usar Poder Especial");
            int acao = sc.nextInt();

            if (acao == 1) jogador.atacar(inimigo);
            else jogador.usarPoder(inimigo);

            if (inimigo.estaVivo()) {
                inimigo.atacar(jogador);
            }
        }

        if (jogador.estaVivo()) System.out.println("Você venceu!");
        else System.out.println("Você perdeu!");
    }
}
