package ui;
import model.Patient;
import dao.PatientDAO;
import javax.swing.*;
import java.awt.*;
public class PatientFormDialog extends JDialog {
    private JTextField nameF = new JTextField(20);
    private JTextField ageF = new JTextField(4);
    private JComboBox<String> genderC = new JComboBox<>(new String[]{"Male","Female","Other"});
    private JTextField addressF = new JTextField(30);
    private boolean saved = false;
    private PatientDAO dao = new PatientDAO();
    private Integer editId = null;
    public PatientFormDialog(Frame owner, String title, Patient p) {
        super(owner, title, true);
        if (p != null) {
            editId = p.getId();
            nameF.setText(p.getName()); ageF.setText(String.valueOf(p.getAge())); genderC.setSelectedItem(p.getGender()); addressF.setText(p.getAddress());
        }
        JPanel form = new JPanel(new GridLayout(0,2));
        form.add(new JLabel("Name:")); form.add(nameF);
        form.add(new JLabel("Age:")); form.add(ageF);
        form.add(new JLabel("Gender:")); form.add(genderC);
        form.add(new JLabel("Address:")); form.add(addressF);
        JButton save = new JButton("Save"); JButton cancel = new JButton("Cancel");
        JPanel btnP = new JPanel(); btnP.add(save); btnP.add(cancel);
        save.addActionListener(e -> onSave());
        cancel.addActionListener(e -> dispose());
        add(form, BorderLayout.CENTER); add(btnP, BorderLayout.SOUTH);
        pack(); setLocationRelativeTo(owner);
    }
    private void onSave() {
        try {
            String name = nameF.getText().trim();
            int age = Integer.parseInt(ageF.getText().trim());
            String gender = (String)genderC.getSelectedItem();
            String addr = addressF.getText().trim();
            if (name.isEmpty()) { JOptionPane.showMessageDialog(this, "Name required"); return; }
            if (editId == null) {
                dao.add(new Patient(0, name, age, gender, addr));
            } else {
                dao.update(new Patient(editId, name, age, gender, addr));
            }
            saved = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid age");
        }
    }
    public boolean isSaved() { return saved; }
}
