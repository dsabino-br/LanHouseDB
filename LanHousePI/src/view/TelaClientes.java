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
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Cliente;


public class TelaClientes extends JDialog {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"ID", "Nome", "E-mail", "Telefone"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTextField txtNome = new JTextField(16);
    private final JTextField txtEmail = new JTextField(16);
    private final JTextField txtTelefone = new JTextField(12);

    public TelaClientes(Frame owner) {
        super(owner, "Clientes", true);
        initComponents();
        atualizarTabela();
    }

    private void initComponents() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(640, 420);
        setLocationRelativeTo(getOwner());

        JPanel form = new JPanel(new GridLayout(2, 4, 8, 6));
        form.setBorder(BorderFactory.createTitledBorder("Novo Cliente"));

        form.add(new JLabel("Nome"));
        form.add(new JLabel("E-mail"));
        form.add(new JLabel("Telefone"));
        form.add(new JLabel(""));

        form.add(txtNome);
        form.add(txtEmail);
        form.add(txtTelefone);

        JButton btnSalvar = new JButton("Adicionar");
        btnSalvar.addActionListener(e -> salvarCliente());
        form.add(btnSalvar);

        JTable tabela = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(tabela);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());
        rodape.add(btnFechar);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);
    }

    private void salvarCliente() {
        String nome = txtNome.getText().trim();
        String email = txtEmail.getText().trim();
        String telefone = txtTelefone.getText().trim();

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do cliente.");
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);

        try {
            boolean ok = clienteDAO.inserir(cliente);
            if (ok) {
                atualizarTabela();
                limparCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum registro foi inserido.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao guardar cliente: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtNome.requestFocusInWindow();
    }

    private void atualizarTabela() {
        tableModel.setRowCount(0);
        try {
            List<Cliente> clientes = clienteDAO.listar();
            for (Cliente c : clientes) {
                tableModel.addRow(new Object[]{
                    c.getIdCliente(),
                    c.getNome(),
                    c.getEmail(),
                    c.getTelefone()
                });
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
}