package school.sptech;

public class Aluno extends Bruxo {
    private final int anoEscolar;

    public Aluno(String nome, int idade, String genero, String patrono, Casa casa, String nucleoVarinha, Sangue sangue, String pet, String bichoPapao, boolean comensalDaMorte, int anoEscolar) {
        super(nome, idade, genero, patrono, casa, nucleoVarinha, sangue, pet, bichoPapao, comensalDaMorte);
        if (anoEscolar < 1 || anoEscolar > 7) throw new IllegalArgumentException("Ano escolar deve estar entre 1 e 7");
        this.anoEscolar = anoEscolar;
    }

    public int getAnoEscolar() { return anoEscolar; }
    @Override
    public String getTipo() { return "ALUNO"; }
}
