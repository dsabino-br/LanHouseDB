/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Denis
 */

import dao.UsuarioDAO;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;


public class TelaLogin extends JFrame {

    private final JTextField txtLogin = new JTextField(18);
    private final JPasswordField txtSenha = new JPasswordField(18);
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public TelaLogin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("LanHouseDB - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(380, 210);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtLogin.setPreferredSize(new Dimension(180, 26));
        txtSenha.setPreferredSize(new Dimension(180, 26));

        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Usuário:"), gbc);

        gbc.weightx = 1.0;
        gbc.gridx = 1;
        panel.add(txtLogin, gbc);

        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Senha:"), gbc);

        gbc.weightx = 1.0;
        gbc.gridx = 1;
        panel.add(txtSenha, gbc);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.addActionListener(e -> autenticar());

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        panel.add(btnEntrar, gbc);

        add(panel, BorderLayout.CENTER);
        getRootPane().setDefaultButton(btnEntrar);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                txtLogin.requestFocusInWindow();
            }
        });
    }

    private void autenticar() {
        String login = txtLogin.getText().trim();
        String senha = new String(txtSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Informe usuário e senha.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            String perfil = usuarioDAO.autenticarPerfil(login, senha);
            if (perfil == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Usuário ou senha inválidos.",
                    "Falha no login",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            new TelaPrincipal(perfil, login).setVisible(true);
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao autenticar no banco de dados: " + ex.getMessage(),
                "Erro de conexão",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}