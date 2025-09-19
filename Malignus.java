public class Malignus extends Inimigo {

    public Malignus() {
        super("Malignus", 1000, 50 , new Bloqueio(10));
    }

    @Override
    public void fraseDeApresentacao() {
        System.out.println("Corre não Rapaz, eu vou te catar!!!!!!");
    }

    @Override
    public void fraseDeMorte() {
        System.out.println("Nãããããããããããooooooooooo");
    }
    
}