/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Denis
 */

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TelaPrincipal extends JFrame {

    private final String perfil;
    private final String usuario;

    public TelaPrincipal(String perfil, String login) {
        this.perfil = perfil;
        this.usuario = login;
        initComponents();
    }

    private void initComponents() {
        setTitle("LanHouseDB - Menu Principal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 280);
        setLocationRelativeTo(null);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBorder(BorderFactory.createEmptyBorder(10, 12, 6, 12));
        topo.add(new JLabel("Usuário: " + usuario + " | Perfil: " + perfil));

        JPanel centro = new JPanel(new GridLayout(2, 2, 12, 12));
        centro.setBorder(BorderFactory.createEmptyBorder(12, 16, 16, 16));

        JButton btnClientes = new JButton("Clientes");
        btnClientes.addActionListener(e -> new TelaClientes(this).setVisible(true));

        JButton btnComputadores = new JButton("Computadores (Estações)");
        btnComputadores.addActionListener(e -> new TelaComputadores(this).setVisible(true));

        JButton btnGastos = new JButton("Gastos");
        btnGastos.addActionListener(e -> new TelaGastos(this).setVisible(true));

        JButton btnTrocarUsuario = new JButton("Trocar usuário");
        btnTrocarUsuario.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });

        centro.add(btnClientes);
        centro.add(btnComputadores);
        centro.add(btnGastos);
        centro.add(btnTrocarUsuario);

        add(topo, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }
}