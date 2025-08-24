class PoderCura implements PoderEspecial {
    @Override
    public void usarPoder(Personagem inimigo) {
        if (inimigo != null) return;
        System.out.println("Usa Cura: recupera 20 de vida!");
    }
}