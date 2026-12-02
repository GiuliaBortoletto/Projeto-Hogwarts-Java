package school.sptech;

public abstract class Bruxo extends Pessoa {
    private final String patrono;
    private final Casa casa;
    private final String nucleoVarinha;
    private final Sangue sangue;
    private final String pet;
    private final String bichoPapao;
    private final boolean comensalDaMorte;

    public Bruxo(String nome, int idade, String genero, String patrono, Casa casa, String nucleoVarinha, Sangue sangue, String pet, String bichoPapao, boolean comensalDaMorte) {
        super(nome, idade, genero);
        this.patrono = patrono;
        this.casa = casa;
        this.nucleoVarinha = nucleoVarinha;
        this.sangue = sangue;
        this.pet = pet;
        this.bichoPapao = bichoPapao;
        this.comensalDaMorte = comensalDaMorte;
    }

    public String getPatrono() { return patrono; }
    public Casa getCasa() { return casa; }
    public String getNucleoVarinha() { return nucleoVarinha; }
    public Sangue getSangue() { return sangue; }
    public String getPet() { return pet; }
    public String getBichoPapao() { return bichoPapao; }
    public boolean getComensalDaMorte() { return comensalDaMorte; }
}
