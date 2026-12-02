package school.sptech;

public class Funcionario extends Bruxo {
    private final String cargo;

    public Funcionario(String nome, int idade, String genero, String patrono, Casa casa, String nucleoVarinha, Sangue sangue, String pet, String bichoPapao, boolean comensalDaMorte, String cargo) {
        super(nome, idade, genero, patrono, casa, nucleoVarinha, sangue, pet, bichoPapao, comensalDaMorte);
        this.cargo = cargo;
    }

    public String getCargo() { return cargo; }
    @Override
    public String getTipo() { return "FUNCIONARIO"; }
}
