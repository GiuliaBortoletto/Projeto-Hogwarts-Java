package school.sptech;

public class Trouxa extends Pessoa {
    private final String profissao;
    private final boolean saberSobreMagia;
    private final String hobbie;
    private final int ceticismo;

    public Trouxa(String nome, int idade, String genero, String profissao, boolean saberSobreMagia, String hobbie, int ceticismo) {
        super(nome, idade, genero);
        if (ceticismo < 1 || ceticismo > 10) throw new IllegalArgumentException("Ceticismo deve estar entre 1 e 10");
        this.profissao = profissao;
        this.saberSobreMagia = saberSobreMagia;
        this.hobbie = hobbie;
        this.ceticismo = ceticismo;
    }

    public String getProfissao() { return profissao; }
    public boolean getSaberSobreMagia() { return saberSobreMagia; }
    public String getHobbie() { return hobbie; }
    public int getCeticismo() { return ceticismo; }
    @Override
    public String getTipo() { return "TROUXA"; }
}
