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
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/LanHouseDB?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO =
            System.getenv().getOrDefault("LANHOUSE_DB_USER", "root");
    private static final String SENHA =
            System.getenv().getOrDefault("LANHOUSE_DB_PASS", "");

    private ConexaoBD() {
        // Evita o uso de "new ConexaoBD()"
    }

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}