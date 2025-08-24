class Mago extends Personagem {
    public Mago(Arma arma) {
        super("Mago", 80, 8, arma, new PoderFogo());
    }
}