package GUI;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class Patients extends JPanel{
    JTable table;
    DefaultTableModel model;
    public Patients(){
        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        // TOP PANEL
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(245,245,245));
        JButton addButton = new JButton("Add Patient");
        JButton deleteButton = new JButton("Delete Patient");

        styleButton(addButton);
        styleButton(deleteButton);

        topPanel.add(addButton);
        topPanel.add(deleteButton);

        // TABLE
        String[] columns = {
                "Patient ID",
                "Name",
                "Age",
                "Gender",
                "Phone",
                "Address"
        };

        model = new DefaultTableModel(columns,0);

        table = new JTable(model);

        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN,16));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD,16));

        JScrollPane scrollPane = new JScrollPane(table);

        // ADD SAMPLE DATA
        model.addRow(new Object[]{1,"Ahmed Ali",24,"Male","01012345678","Cairo"});
        model.addRow(new Object[]{2,"Sara Mohamed",22,"Female","01198765432","Giza"});
        model.addRow(new Object[]{3,"Eman Omran",20,"Female","01280431782","Alexandria"});
        model.addRow(new Object[]{4,"Abdelrahman Mohammed",21,"male","01143761892","Marsa Matrouh"});
        add(topPanel,BorderLayout.NORTH);
        add(scrollPane,BorderLayout.CENTER);

        // BUTTON EVENTS
        addButton.addActionListener(e -> openAddPatientDialog());

        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if(selectedRow != -1){
                model.removeRow(selectedRow);
            }else{
                JOptionPane.showMessageDialog(this,
                        "Please select a patient first");
            }

        });

    }

    // STYLE BUTTONS
    private void styleButton(JButton button){

        button.setFocusPainted(false);
        button.setBackground(new Color(24,44,97));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD,15));
        button.setPreferredSize(new Dimension(150,40));

    }

    // ADD PATIENT DIALOG
    private void openAddPatientDialog(){

        JDialog dialog = new JDialog();
        dialog.setTitle("Add Patient");
        dialog.setSize(400,400);
        dialog.setLocationRelativeTo(null);
        dialog.setLayout(new GridLayout(6,2,10,10));

        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField addressField = new JTextField();

        JButton saveButton = new JButton("Save");

        dialog.add(new JLabel("Name"));
        dialog.add(nameField);

        dialog.add(new JLabel("Age"));
        dialog.add(ageField);

        dialog.add(new JLabel("Gender"));
        dialog.add(genderField);

        dialog.add(new JLabel("Phone"));
        dialog.add(phoneField);

        dialog.add(new JLabel("Address"));
        dialog.add(addressField);

        dialog.add(new JLabel(""));
        dialog.add(saveButton);

        saveButton.addActionListener(e -> {

            model.addRow(new Object[]{
                    model.getRowCount()+1,
                    nameField.getText(),
                    ageField.getText(),
                    genderField.getText(),
                    phoneField.getText(),
                    addressField.getText()
            });

            dialog.dispose();

        });

        dialog.setVisible(true);

    }
}