class Guerreiro extends Personagem {
    public Guerreiro(Arma arma) {
        super("Guerreiro", 100, 10, arma, new PoderFuria());
    }
}