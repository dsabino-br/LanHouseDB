/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author Denis
 */

import javax.swing.SwingUtilities;
import view.TelaLogin;

public class Principal {
    public static void main(String[] args) {
        // Cadastro de clientes, registro de gastos pelo MySQL
        SwingUtilities.invokeLater(() -> new TelaLogin().setVisible(true));
    }
}