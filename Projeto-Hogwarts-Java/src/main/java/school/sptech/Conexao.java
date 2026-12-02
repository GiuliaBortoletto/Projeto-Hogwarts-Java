package school.sptech;

import java.sql.*;
public class Conexao {
    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(
            System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/hogwarts"),
            System.getenv().getOrDefault("DB_USER", "root"),
            System.getenv().getOrDefault("DB_PASSWORD", "M291178g#"));
    }
}
