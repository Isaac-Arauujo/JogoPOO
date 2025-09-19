import java.util.Random;
import java.util.Scanner;

public class Jogador extends Criatura {

    Arma[] armas;

    public Jogador(String nome, Arma[] armas) {
        super(nome, 1000);
        this.armas = armas;
    }

    @Override
    public void fazAtaque(Criatura criaturaAtacada) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha sua arma: ");
        int n = 1;
        for (Arma arma : armas) {
            System.out.print(n + ")");
            arma.mensagem();
            n++;

        }
        int escolha = sc.nextInt();
        while (escolha < 1 || escolha >= n) {
            System.out.println("Número inválido, digite novamente:");
            escolha = sc.nextInt();
        }

        int danoDaArma = armas[escolha-1].getDano();
        criaturaAtacada.tomaDano(danoDaArma);
        
    } 


      //  if (escolha == 1) {
            //System.out.println("Ataque atingiu o inimigo");
          //  criaturaAtacada.tomaDano(this.ataqueFraco);
        //} else {
            //Random rd = new Random();
            //int sorteio = rd.nextInt(0, 100);
            //if (sorteio < this.chance) {
                // --caso positivo
                //System.out.println("Ataque atingiu o inimigo");
              //  criaturaAtacada.tomaDano(this.ataqueForte);
            //} else {
                // --caso negativo
          //      System.out.println("Ataque não atingiu o inimigo.");
        //    }
      //  }

    //}

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Não contava com minha astúcia!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Pipipipipipipipipi");
    }

}