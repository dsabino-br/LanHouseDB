/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 * 
 * @author Denis
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Computador;

public class ComputadorDAO {

    public List<Computador> listar() throws SQLException {
        String sql = "SELECT pc.id_Computadores, pc.Número, pc.Status, pc.id_Clientes, "
        + "c.Nome, c.Email, c.Telefone "
        + "FROM Computadores pc "
        + "LEFT JOIN Clientes c ON pc.id_Clientes = c.id_Clientes "
        + "ORDER BY pc.Número";
        List<Computador> lista = new ArrayList<>();
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Computador pc = new Computador();
                pc.setIdComputador(rs.getInt("id_Computadores"));
                pc.setNumero(rs.getInt("Número"));
                pc.setStatus(rs.getString("Status"));

                int idCliente = rs.getInt("id_Clientes");
                if (!rs.wasNull()) {
                    Cliente cliente = new Cliente();
                    cliente.setIdCliente(idCliente);
                    cliente.setNome(rs.getString("Nome"));
                    cliente.setEmail(rs.getString("Email"));
                    cliente.setTelefone(rs.getString("Telefone"));
                    pc.setClienteAtual(cliente);
                }
                lista.add(pc);
            }
        }
        return lista;
    }

    public boolean associarCliente(int idComputador, int idCliente) throws SQLException {
        String sql = "UPDATE Computadores SET id_Clientes = ?, Status = 'Ocupado' WHERE id_Computadores = ?";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idCliente);
            stmt.setInt(2, idComputador);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean liberarComputador(int idComputador) throws SQLException {
        String sql = "UPDATE Computadores SET id_Clientes = NULL, Status = 'Livre' WHERE id_Computadores = ?";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idComputador);
            return stmt.executeUpdate() > 0;
        }
    }
}