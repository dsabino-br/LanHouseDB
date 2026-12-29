/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Denis
 */

import dao.GastoDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Gasto;

public class TelaGastos extends JDialog {

    private final GastoDAO gastoDAO = new GastoDAO();
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"ID", "Descrição", "Valor (R$)", "Data", "Categoria"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabela = new JTable(tableModel);
    private final JTextField txtDescricao = new JTextField(16);
    private final JTextField txtValor = new JTextField(8);
    private final JTextField txtData = new JTextField(LocalDate.now().toString(), 10);
    private final JComboBox<String> comboCategoriaForm = new JComboBox<>(
        new String[]{"Manutenção", "Software", "Energia", "Outros"}
    );
    private final JComboBox<String> comboFiltro = new JComboBox<>(
        new String[]{"TODAS", "Manutenção", "Software", "Energia", "Outros"}
    );

    public TelaGastos(Frame owner) {
        super(owner, "Gastos", true);
        initComponents();
        atualizarTabela();
    }

    private void initComponents() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(720, 440);
        setLocationRelativeTo(getOwner());

        JPanel norte = new JPanel(new BorderLayout(4, 6));

        JPanel form = new JPanel(new GridLayout(2, 5, 8, 6));
        form.setBorder(BorderFactory.createTitledBorder("Registrar Gasto"));
        form.add(new JLabel("Descrição"));
        form.add(new JLabel("Valor"));
        form.add(new JLabel("Data (AAAA-MM-DD)"));
        form.add(new JLabel("Categoria"));
        form.add(new JLabel(""));

        form.add(txtDescricao);
        form.add(txtValor);
        form.add(txtData);
        form.add(comboCategoriaForm);

        JButton btnAdicionar = new JButton("Adicionar");
        btnAdicionar.addActionListener(e -> adicionarGasto());
        form.add(btnAdicionar);

        JPanel filtro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtro.add(new JLabel("Filtrar categoria:"));
        filtro.add(comboFiltro);
        comboFiltro.addActionListener(e -> atualizarTabela());

        norte.add(form, BorderLayout.NORTH);
        norte.add(filtro, BorderLayout.SOUTH);

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnExcluir = new JButton("Excluir Selecionado");
        btnExcluir.addActionListener(e -> excluirGasto());

        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());

        rodape.add(btnExcluir);
        rodape.add(btnFechar);

        add(norte, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);
    }

    private void adicionarGasto() {
        String descricao = txtDescricao.getText().trim();
        String valorStr = txtValor.getText().trim().replace(",", ".");
        String dataStr = txtData.getText().trim();
        String categoria = (String) comboCategoriaForm.getSelectedItem();

        if (descricao.isEmpty() || valorStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha descrição e valor.");
            return;
        }

        double valor;
        LocalDate data;
        try {
            valor = Double.parseDouble(valorStr);
            data = LocalDate.parse(dataStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor numérico inválido.");
            return;
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Data inválida. Use o formato AAAA-MM-DD.");
            return;
        }

        Gasto gasto = new Gasto();
        gasto.setDescricao(descricao);
        gasto.setValor(valor);
        gasto.setData(data);
        gasto.setCategoria(categoria);

        try {
            boolean ok = gastoDAO.inserir(gasto);
            if (ok) {
                txtDescricao.setText("");
                txtValor.setText("");
                txtDescricao.requestFocusInWindow();
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum gasto foi inserido.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao registrar gasto: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void excluirGasto() {
        int row = tabela.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um gasto na tabela para excluir.");
            return;
        }

        int idGasto = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente excluir o gasto ID " + idGasto + "?",
            "Confirmar exclusão",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean ok = gastoDAO.excluir(idGasto);
                if (ok) {
                    atualizarTabela();
                } else {
                    JOptionPane.showMessageDialog(this, "Nenhum gasto foi excluído.");
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Erro ao excluir gasto: " + ex.getMessage(),
                    "Erro de banco de dados",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void atualizarTabela() {
        String categoria = (String) comboFiltro.getSelectedItem();
        tableModel.setRowCount(0);
        try {
            List<Gasto> gastos = gastoDAO.listar(categoria);
            for (Gasto g : gastos) {
                tableModel.addRow(new Object[]{
                    g.getIdGasto(),
                    g.getDescricao(),
                    String.format("%.2f", g.getValor()),
                    g.getData(),
                    g.getCategoria()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar gastos: " + ex.getMessage(),
                "Erro de banco de dados",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}