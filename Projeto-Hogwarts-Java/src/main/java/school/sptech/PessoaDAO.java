package school.sptech;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaDAO implements RepositorioPessoa {

    @Override
    public void cadastrar(Pessoa pessoa) throws SQLException {

        try (Connection conexao = Conexao.abrir()) {
            conexao.setAutoCommit(false);

            try {
                int id = cadastrarPessoa(conexao, pessoa);

                if (pessoa instanceof Trouxa trouxa) {
                    cadastrarTrouxa(conexao, id, trouxa);

                } else if (pessoa instanceof Bruxo bruxo) {
                    cadastrarBruxo(conexao, id, bruxo);

                    if (bruxo instanceof Aluno aluno) {
                        cadastrarAluno(conexao, id, aluno);

                    } else if (bruxo instanceof Professor professor) {
                        cadastrarProfessor(conexao, id, professor);

                    } else if (bruxo instanceof Funcionario funcionario) {
                        cadastrarFuncionario(conexao, id, funcionario);

                    } else {
                        throw new IllegalArgumentException("Bruxo inválido");
                    }
                } else {
                    throw new IllegalArgumentException("Pessoa inválida");
                }

                conexao.commit();

            } catch (SQLException | RuntimeException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    private int cadastrarPessoa(Connection conexao, Pessoa pessoa)
            throws SQLException {

        String sql = """
                INSERT INTO pessoa (nome, idade, genero)
                VALUES (?, ?, ?)
                """;

        try (PreparedStatement ps = conexao.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pessoa.getNome());
            ps.setInt(2, pessoa.getIdade());
            ps.setString(3, pessoa.getGenero());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }

                throw new SQLException("Erro ao recuperar o id");
            }
        }
    }

    private void cadastrarTrouxa(Connection conexao, int id, Trouxa trouxa)
            throws SQLException {

        String sql = """
                INSERT INTO trouxa
                (id, profissao, saberSobreMagia, hobbie, ceticismo)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, trouxa.getProfissao());
            ps.setBoolean(3, trouxa.getSaberSobreMagia());
            ps.setString(4, trouxa.getHobbie());
            ps.setInt(5, trouxa.getCeticismo());

            ps.executeUpdate();
        }
    }

    private void cadastrarBruxo(Connection conexao, int id, Bruxo bruxo)
            throws SQLException {

        String sql = """
                INSERT INTO bruxo
                (id, patrono, casa, nucleoVarinha, sangue,
                pet, bichoPapao, comensalDaMorte)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, bruxo.getPatrono());
            ps.setString(3, bruxo.getCasa().name());
            ps.setString(4, bruxo.getNucleoVarinha());
            ps.setString(5, bruxo.getSangue().name());
            ps.setString(6, bruxo.getPet());
            ps.setString(7, bruxo.getBichoPapao());
            ps.setBoolean(8, bruxo.getComensalDaMorte());

            ps.executeUpdate();
        }
    }

    private void cadastrarAluno(Connection conexao, int id, Aluno aluno)
            throws SQLException {

        String sql = """
                INSERT INTO aluno (id, anoEscolar)
                VALUES (?, ?)
                """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, aluno.getAnoEscolar());

            ps.executeUpdate();
        }
    }

    private void cadastrarProfessor(Connection conexao, int id,
                                    Professor professor)
            throws SQLException {

        String sql = """
                INSERT INTO professor (id, disciplina)
                VALUES (?, ?)
                """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, professor.getDisciplina());

            ps.executeUpdate();
        }
    }

    private void cadastrarFuncionario(Connection conexao, int id,
                                      Funcionario funcionario)
            throws SQLException {

        String sql = """
                INSERT INTO funcionario (id, cargo)
                VALUES (?, ?)
                """;

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, funcionario.getCargo());

            ps.executeUpdate();
        }
    }

    @Override
    public List<String> listar() throws SQLException {

        List<String> pessoas = new ArrayList<>();

        String sql = """
                SELECT
                    p.id,
                    p.nome,
                    p.idade,
                    p.genero,
                    CASE
                        WHEN t.id IS NOT NULL THEN 'Trouxa'
                        WHEN a.id IS NOT NULL THEN 'Aluno'
                        WHEN pr.id IS NOT NULL THEN 'Professor'
                        WHEN f.id IS NOT NULL THEN 'Funcionario'
                        ELSE 'Desconhecido'
                    END AS tipo,
                    t.profissao,
                    t.saberSobreMagia,
                    t.hobbie,
                    t.ceticismo,
                    b.patrono,
                    b.casa,
                    b.nucleoVarinha,
                    b.sangue,
                    b.pet,
                    b.bichoPapao,
                    b.comensalDaMorte,
                    a.anoEscolar,
                    pr.disciplina,
                    f.cargo
                FROM pessoa AS p
                LEFT JOIN trouxa AS t ON p.id = t.id
                LEFT JOIN bruxo AS b ON p.id = b.id
                LEFT JOIN aluno AS a ON b.id = a.id
                LEFT JOIN professor AS pr ON b.id = pr.id
                LEFT JOIN funcionario AS f ON b.id = f.id
                ORDER BY p.id
                """;

        try (Connection conexao = Conexao.abrir();
             PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                StringBuilder linha = new StringBuilder();
                ResultSetMetaData meta = rs.getMetaData();

                for (int i = 1; i <= meta.getColumnCount(); i++) {
                    Object valor = rs.getObject(i);

                    if (valor != null) {
                        linha.append(meta.getColumnLabel(i))
                                .append(": ")
                                .append(valor)
                                .append(" | ");
                    }
                }

                pessoas.add(linha.toString());
            }
        }

        return pessoas;
    }
}