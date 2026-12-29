/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Denis
 */

import dao.ClienteDAO;
import dao.ComputadorDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Cliente;
import model.Computador;

public class TelaComputadores extends JDialog {

    private final ComputadorDAO computadorDAO = new ComputadorDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"ID", "Número", "Status", "Cliente Atual"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabela = new JTable(tableModel);
    private final JComboBox<ClienteItem> comboClientes = new JComboBox<>();

    public TelaComputadores(Frame owner) {
        super(owner, "Computadores / Estações", true);
        initComponents();
        carregarClientesCombo();
        atualizarTabela();
    }

    private void initComponents() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 420);
        setLocationRelativeTo(getOwner());

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        acoes.setBorder(BorderFactory.createTitledBorder("Controle de Sessão"));

        acoes.add(new JLabel("Cliente:"));
        acoes.add(comboClientes);

        JButton btnAssociar = new JButton("Associar Cliente");
        btnAssociar.addActionListener(e -> associarCliente());

        JButton btnLiberar = new JButton("Liberar PC");
        btnLiberar.addActionListener(e -> liberarPc());

        acoes.add(btnAssociar);
        acoes.add(btnLiberar);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());
        rodape.add(btnFechar);

        add(acoes, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);
    }

    private void carregarClientesCombo() {
        comboClientes.removeAllItems();
        try {
            List<Cliente> clientes = clienteDAO.listar();
            for (Cliente c : clientes) {
                comboClientes.addItem(new ClienteItem(c.getIdCliente(), c.getNome()));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar clientes: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void associarCliente() {
        int row = tabela.getSelectedRow();
        ClienteItem clienteSel = (ClienteItem) comboClientes.getSelectedItem();
        if (row < 0 || clienteSel == null) {
            JOptionPane.showMessageDialog(this, "Selecione um computador na tabela e um cliente.");
            return;
        }

        int idPc = (int) tableModel.getValueAt(row, 0);
        String statusAtual = String.valueOf(tableModel.getValueAt(row, 2));
        if (!"Livre".equalsIgnoreCase(statusAtual)) {
            JOptionPane.showMessageDialog(
                this,
                "Só é possível associar cliente a computadores com status Livre.",
                "Operação não permitida",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            boolean ok = computadorDAO.associarCliente(idPc, clienteSel.id);
            if (!ok) {
                JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível associar o cliente ao computador.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            atualizarTabela();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao associar cliente: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void liberarPc() {
        int row = tabela.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um computador na tabela para liberar.");
            return;
        }

        int idPc = (int) tableModel.getValueAt(row, 0);
        try {
            boolean ok = computadorDAO.liberarComputador(idPc);
            if (!ok) {
                JOptionPane.showMessageDialog(
                    this,
                    "Não foi possível liberar o computador.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            atualizarTabela();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao liberar computador: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void atualizarTabela() {
        tableModel.setRowCount(0);
        try {
            List<Computador> computadores = computadorDAO.listar();
            for (Computador pc : computadores) {
                String nomeCliente = pc.getClienteAtual() != null ? pc.getClienteAtual().getNome() : "-";
                tableModel.addRow(new Object[]{
                    pc.getIdComputador(),
                    pc.getNumero(),
                    pc.getStatus(),
                    nomeCliente
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar computadores: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static class ClienteItem {
        final int id;
        final String nome;

        ClienteItem(int id, String nome) {
            this.id = id;
            this.nome = nome;
        }

        @Override
        public String toString() {
            return id + " - " + nome;
        }
    }
}