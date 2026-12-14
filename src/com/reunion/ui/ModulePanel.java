package com.reunion.ui;

import com.reunion.model.BaseEntity;
import com.reunion.service.GenericService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ModulePanel<T extends BaseEntity> extends JPanel {
    private GenericService<T> service;
    private DataAccessor<T> accessor;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private String title;

    public ModulePanel(String title, GenericService<T> service, DataAccessor<T> accessor, Runnable printAction) {
        this.title = title;
        this.service = service;
        this.accessor = accessor;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel header = new JLabel(title + " Management");
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(header, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(accessor.getColumns(), 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchField = new JTextField(15);
        JButton btnSearch = new JButton("Search");
        JButton btnAdd = new JButton("Add New");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnRefresh = new JButton("Refresh");

        controls.add(new JLabel("Search:"));
        controls.add(searchField);
        controls.add(btnSearch);
        controls.add(btnAdd);
        controls.add(btnEdit);
        controls.add(btnDelete);
        controls.add(btnRefresh);
        
        if (printAction != null) {
            JButton btnPrint = new JButton("Print Selected");
            controls.add(btnPrint);
            btnPrint.addActionListener(e -> {
                if (table.getSelectedRow() >= 0) printAction.run();
                else JOptionPane.showMessageDialog(this, "Please select a record to print.");
            });
        }

        add(controls, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> refreshTable(null));
        btnSearch.addActionListener(e -> refreshTable(searchField.getText()));
        btnAdd.addActionListener(e -> showForm(null));
        
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String id = (String) tableModel.getValueAt(row, 0);
                showForm(service.get(id));
            } else {
                JOptionPane.showMessageDialog(this, "Please select a record to edit.");
            }
        });
        
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String id = (String) tableModel.getValueAt(row, 0);
                if (JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?") == 0) {
                    service.delete(id);
                    refreshTable(null);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a record to delete.");
            }
        });

        refreshTable(null);
    }

    private void refreshTable(String query) {
        tableModel.setRowCount(0);
        List<T> data = (query != null && !query.trim().isEmpty()) ? service.search(query) : service.getAll();
        for (T item : data) {
            tableModel.addRow(accessor.toRow(item));
        }
    }

    private void showForm(T existing) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), 
                existing == null ? "Add " + title : "Edit " + title, true);
        dialog.setLayout(new GridLayout(accessor.getColumns().length + 1, 2, 10, 10));
        dialog.setSize(450, 350);
        dialog.setLocationRelativeTo(this);

        String[] cols = accessor.getColumns();
        Map<String, JTextField> fields = new LinkedHashMap<>();

        for (int i = 1; i < cols.length; i++) {
            dialog.add(new JLabel(cols[i] + ":"));
            JTextField tf = new JTextField();
            if (existing != null) {
                Object[] row = accessor.toRow(existing);
                tf.setText(row[i] != null ? row[i].toString() : "");
            }
            fields.put(cols[i], tf);
            dialog.add(tf);
        }

        JButton btnSave = new JButton("Save Record");
        dialog.add(new JLabel(""));
        dialog.add(btnSave);

        btnSave.addActionListener(e -> {
            try {
                Map<String, String> values = new HashMap<>();
                for (Map.Entry<String, JTextField> entry : fields.entrySet()) {
                    values.put(entry.getKey(), entry.getValue().getText());
                }

                if (existing == null) {
                    String newId = "ID" + System.currentTimeMillis();
                    T newRecord = accessor.createFromFields(values, newId);
                    service.add(newRecord);
                } else {
                    accessor.updateFromFields(existing, values);
                    service.update(existing);
                }
                dialog.dispose();
                refreshTable(null);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid input. Please check your data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }
}