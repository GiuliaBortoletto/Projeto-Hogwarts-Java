package school.sptech;

public abstract class Pessoa {
    private final String nome;
    private final int idade;
    private final String genero;

    public Pessoa(String nome, int idade, String genero) {
        if (nome == null || nome.isBlank() || idade < 0 || genero == null || genero.isBlank()) throw new IllegalArgumentException("Dados pessoais inválidos");
        this.nome = nome;
        this.idade = idade;
        this.genero = genero;
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getGenero() { return genero; }
    public abstract String getTipo();
    @Override
    public String toString() { return getTipo() + " - " + nome + " (" + idade + " anos)"; }
}
