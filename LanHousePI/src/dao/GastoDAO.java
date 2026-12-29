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
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Gasto;

public class GastoDAO {

    public List<Gasto> listar(String categoriaFiltro) throws SQLException {
        boolean filtrar = categoriaFiltro != null && !categoriaFiltro.equalsIgnoreCase("TODAS");
        String sql = filtrar
            ? "SELECT id_Gastos, Descricao, Valor, Data, Categoria FROM Gastos WHERE Categoria = ? ORDER BY id_Gastos DESC"
            : "SELECT id_Gastos, Descricao, Valor, Data, Categoria FROM Gastos ORDER BY id_Gastos DESC";

        List<Gasto> lista = new ArrayList<>();
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (filtrar) {
                stmt.setString(1, categoriaFiltro);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                        Gasto g = new Gasto();
                        g.setIdGasto(rs.getInt("id_Gastos"));
                        g.setDescricao(rs.getString("Descricao"));
                        g.setValor(rs.getDouble("Valor"));

                        java.sql.Date sqlDate = rs.getDate("Data");
                        g.setData(sqlDate != null ? sqlDate.toLocalDate() : null);

                        g.setCategoria(rs.getString("Categoria"));
                        lista.add(g);
                }
            }
        }
        return lista;
    }

    public boolean inserir(Gasto gasto) throws SQLException {
        String sql = "INSERT INTO Gastos (Descricao, Valor, Data, Categoria) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, gasto.getDescricao());
            stmt.setDouble(2, gasto.getValor());
            stmt.setDate(3, Date.valueOf(gasto.getData()));
            stmt.setString(4, gasto.getCategoria());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean excluir(int idGasto) throws SQLException {
        String sql = "DELETE FROM Gastos WHERE id_Gastos = ?";
        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idGasto);
            return stmt.executeUpdate() > 0;
        }
    }
}