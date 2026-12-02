package school.sptech;

public class Professor extends Bruxo {
    private final String disciplina;

    public Professor(String nome, int idade, String genero, String patrono, Casa casa, String nucleoVarinha, Sangue sangue, String pet, String bichoPapao, boolean comensalDaMorte, String disciplina) {
        super(nome, idade, genero, patrono, casa, nucleoVarinha, sangue, pet, bichoPapao, comensalDaMorte);
        this.disciplina = disciplina;
    }

    public String getDisciplina() { return disciplina; }
    @Override
    public String getTipo() { return "PROFESSOR"; }
}
