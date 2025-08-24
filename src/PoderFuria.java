class PoderFuria implements PoderEspecial {
    @Override
    public void usarPoder(Personagem inimigo) {
        inimigo.receberDano(10);
        System.out.println("Entra em fúria, golpe poderoso: +10 dano!");
    }
}