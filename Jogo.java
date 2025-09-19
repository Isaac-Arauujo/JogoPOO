public class Jogo {
    public static void main(String[] args) {
        Arma[] armas = { new Faca(), new ArcoEFlecha() };

        System.out.println("Escolha sua arma:");
        Criatura jogador = new Jogador("Chapolin Colorado", new  Arma[] { new Faca(), 
                                                                               new ArcoEFlecha(), new Espada(), new Pistola()}
        );
        Criatura inimigo = new Malignus();

        System.out.println("A BATALHA");
        System.out.println("################\n");
        jogador.fraseDeApresentacao();
        inimigo.fraseDeApresentacao();

        while (true) {

            System.out.println("Vez do Jogador: ");
            jogador.fazAtaque(inimigo);

            if (inimigo.estaVivo()) {
                System.out.println("Vez do Inimigo: ");
                inimigo.fazAtaque(jogador);
            }

            if (!jogador.estaVivo()) {
                jogador.fraseDeMorte();
                System.out.println("Inimigo Venceu");
                break;
            } else if (!inimigo.estaVivo()) {
                inimigo.fraseDeMorte();
                System.out.println("Jogador Venceu");
                break;
            } else {
                jogador.mostraVida();
                inimigo.mostraVida();
            }

        }

    }
}
