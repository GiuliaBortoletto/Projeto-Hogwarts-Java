package school.sptech;

import java.sql.SQLException;
import java.util.List;

public interface RepositorioPessoa {
    void cadastrar(Pessoa pessoa) throws SQLException;
    List<String> listar() throws SQLException;
}
