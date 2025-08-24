class Arqueiro extends Personagem {
    public Arqueiro(Arma arma) {
        super("Arqueiro", 90, 9, arma, new PoderCura());
    }
}