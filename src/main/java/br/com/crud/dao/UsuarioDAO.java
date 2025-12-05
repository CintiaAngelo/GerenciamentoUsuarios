package br.com.crud.dao;
import br.com.crud.model.Usuarios;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private final String url = "jdbc:mysql://localhost:3306/users";
    private final String usuario = "CintiaAngelo";
    private final String senha = "1234567";

    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, senha);
    }

    // Post
    public void inserir(Usuarios u) {
        String sql = "INSERT INTO usuarios (nome) VALUES (?)";
        try (Connection connection = conectar();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, u.getNome());
            statement.executeUpdate();
            System.out.println("Usuário inserido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    // Get
    public List<Usuarios> listar() {
        List<Usuarios> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Connection connection = conectar();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                Usuarios u = new Usuarios(rs.getInt("id"), rs.getString("nome"));
                usuarios.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
        return usuarios;
    }

    // Update
    public void atualizar(Usuarios u) {
        String sql = "UPDATE usuarios SET nome=? WHERE id=?";
        try (Connection connection = conectar();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, u.getNome());
            statement.setInt(2, u.getId());
            statement.executeUpdate();
            System.out.println("Usuário atualizado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    // Delete
    public void deletar(int id) {
        String sql = "DELETE FROM usuarios WHERE id=?";
        try (Connection connection = conectar();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
            System.out.println("Usuário deletado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }
    }
}
