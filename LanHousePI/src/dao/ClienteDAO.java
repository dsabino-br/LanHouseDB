/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Denis
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import model.Cliente;

public class ClienteDAO {

    public boolean inserir(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO Clientes (Nome, Email, Telefone) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Objects.toString(cliente.getNome(), "").trim());
            stmt.setString(2, Objects.toString(cliente.getEmail(), "").trim());
            stmt.setString(3, Objects.toString(cliente.getTelefone(), "").trim());
            return stmt.executeUpdate() > 0;
        }
    }

    public List<Cliente> listar() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_Clientes, Nome, Email, Telefone FROM Clientes ORDER BY Nome";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("id_Clientes"),
                    rs.getString("Nome"),
                    rs.getString("Email"),
                    rs.getString("Telefone")
                );
                lista.add(c);
            }
        }
        return lista;
    }

    public boolean atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE Clientes SET Nome = ?, Email = ?, Telefone = ? WHERE id_Clientes = ?";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Objects.toString(cliente.getNome(), "").trim());
            stmt.setString(2, Objects.toString(cliente.getEmail(), "").trim());
            stmt.setString(3, Objects.toString(cliente.getTelefone(), "").trim());
            stmt.setInt(4, cliente.getIdCliente());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluir(int idCliente) throws SQLException {
        String sql = "DELETE FROM Clientes WHERE id_Clientes = ?";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCliente);
            return stmt.executeUpdate() > 0;
        }
    }
}