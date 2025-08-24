class PoderFogo implements PoderEspecial {
    @Override
    public void usarPoder(Personagem inimigo) {
        inimigo.receberDano(15);
        System.out.println("Lança Bola de Fogo causando 15 de dano!");
    }
}