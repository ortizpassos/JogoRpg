abstract class Personagem {
    private String nome;
    private int vida;
    private int ataque;
    private Arma arma;
    private PoderEspecial poder;

    public Personagem(String nome, int vida, int ataque, Arma arma, PoderEspecial poder) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.arma = arma;
        this.poder = poder;
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }

    public void atacar(Personagem inimigo) {
        int dano = ataque + arma.getBonusAtaque();
        inimigo.receberDano(dano);
        System.out.println(nome + " ataca com " + arma.getNome() + " causando " + dano + " de dano!");
    }

    public void usarPoder(Personagem inimigo) {
        poder.usarPoder(inimigo);
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
    }

    public boolean estaVivo() { return vida > 0; }
}