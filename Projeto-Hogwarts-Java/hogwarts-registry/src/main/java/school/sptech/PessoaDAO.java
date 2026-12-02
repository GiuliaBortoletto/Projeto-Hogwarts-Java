package school.sptech;

import java.sql.*;
import java.util.*;
public class PessoaDAO implements RepositorioPessoa {
    @Override
    public void cadastrar(Pessoa pessoa) throws SQLException {
        String sql = "INSERT INTO pessoa (nome, idade, genero, tipo, profissao, saberSobreMagia, hobbie, ceticismo, patrono, casa, nucleoVarinha, sangue, pet, bichoPapao, comensalDaMorte, anoEscolar, disciplina, cargo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 1; i <= 18; i++) ps.setObject(i, null);
            ps.setObject(1, pessoa.getNome());
            ps.setObject(2, pessoa.getIdade());
            ps.setObject(3, pessoa.getGenero());
            ps.setObject(4, pessoa.getTipo());
            if (pessoa instanceof Trouxa trouxa) {
            ps.setObject(5, trouxa.getProfissao());
            ps.setObject(6, trouxa.getSaberSobreMagia());
            ps.setObject(7, trouxa.getHobbie());
            ps.setObject(8, trouxa.getCeticismo());
            }
            if (pessoa instanceof Bruxo bruxo) {
            ps.setObject(9, bruxo.getPatrono());
            ps.setObject(10, bruxo.getCasa().name());
            ps.setObject(11, bruxo.getNucleoVarinha());
            ps.setObject(12, bruxo.getSangue().name());
            ps.setObject(13, bruxo.getPet());
            ps.setObject(14, bruxo.getBichoPapao());
            ps.setObject(15, bruxo.getComensalDaMorte());
            }
            if (pessoa instanceof Aluno aluno) ps.setObject(16, aluno.getAnoEscolar());
            if (pessoa instanceof Professor professor) ps.setObject(17, professor.getDisciplina());
            if (pessoa instanceof Funcionario funcionario) ps.setObject(18, funcionario.getCargo());
            ps.executeUpdate();
        }
    }
    @Override
    public List<String> listar() throws SQLException {
        List<String> pessoas = new ArrayList<>();
        try (Connection c = Conexao.abrir(); PreparedStatement ps = c.prepareStatement("SELECT * FROM pessoa ORDER BY id"); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                StringBuilder linha = new StringBuilder();
                ResultSetMetaData meta = rs.getMetaData();
                for (int i = 1; i <= meta.getColumnCount(); i++) {
                    Object valor = rs.getObject(i);
                    if (valor != null) linha.append(meta.getColumnLabel(i)).append(": ").append(valor).append(" | ");
                }
                pessoas.add(linha.toString());
            }
        }
        return pessoas;
    }
}
