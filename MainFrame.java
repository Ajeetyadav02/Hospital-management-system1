package ui;
import dao.PatientDAO;
import model.Patient;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
public class MainFrame extends JFrame {
    private PatientDAO dao = new PatientDAO();
    private JTable table;
    private DefaultTableModel tableModel;
    public MainFrame() {
        setTitle("Hospital Management — Patient Module (40%)");
        setSize(700,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
        loadPatients();
    }
    private void initUI() {
        tableModel = new DefaultTableModel(new Object[]{"ID","Name","Age","Gender","Address"},0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        JScrollPane sp = new JScrollPane(table);
        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton delBtn = new JButton("Delete");
        JPanel p = new JPanel();
        p.add(addBtn); p.add(editBtn); p.add(delBtn);
        add(sp, BorderLayout.CENTER);
        add(p, BorderLayout.SOUTH);
        addBtn.addActionListener(e -> showAddDialog());
        editBtn.addActionListener(e -> showEditDialog());
        delBtn.addActionListener(e -> deleteSelected());
    }
    private void loadPatients() {
        tableModel.setRowCount(0);
        List<Patient> list = dao.getAll();
        for (Patient p: list) {
            tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getAge(), p.getGender(), p.getAddress()});
        }
    }
    private void showAddDialog() {
        PatientFormDialog dlg = new PatientFormDialog(this, "Add Patient", null);
        dlg.setVisible(true);
        if (dlg.isSaved()) loadPatients();
    }
    private void showEditDialog() {
        int r = table.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this, "Select a row"); return; }
        int id = (int)table.getValueAt(r,0);
        Patient p = new Patient(id, (String)table.getValueAt(r,1), (int)table.getValueAt(r,2), (String)table.getValueAt(r,3), (String)table.getValueAt(r,4));
        PatientFormDialog dlg = new PatientFormDialog(this, "Edit Patient", p);
        dlg.setVisible(true);
        if (dlg.isSaved()) loadPatients();
    }
    private void deleteSelected() {
        int r = table.getSelectedRow();
        if (r == -1) { JOptionPane.showMessageDialog(this, "Select a row"); return; }
        int id = (int)table.getValueAt(r,0);
        if (JOptionPane.showConfirmDialog(this, "Delete selected?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            if (dao.delete(id)) loadPatients();
        }
    }
}
