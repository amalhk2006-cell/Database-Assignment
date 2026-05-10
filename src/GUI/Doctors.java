package GUI;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import javax.swing.table.TableRowSorter;
public class Doctors extends JPanel {

        JTable table;
        DefaultTableModel model;

        public Doctors(){

            setLayout(new BorderLayout());
            setBackground(new Color(245,245,245));

            // TOP PANEL
            JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topPanel.setBackground(new Color(245,245,245));

            JButton addButton = new JButton("Add Doctor");
            JButton searchButton = new JButton("Find Available Doctors");

            styleButton(addButton);
            styleButton(searchButton);

            topPanel.add(addButton);
            topPanel.add(searchButton);

            // TABLE
            String[] columns = {
                    "Doctor ID",
                    "Name",
                    "Specialty",
                    "Branch",
                    "Phone"
            };

            model = new DefaultTableModel(columns,0);

            table = new JTable(model);

            table.setRowHeight(30);
            table.setFont(new Font("Segoe UI", Font.PLAIN,16));
            table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD,16));

            JScrollPane scrollPane = new JScrollPane(table);

            // SAMPLE DATA
            model.addRow(new Object[]{1,"Dr Ahmed","Cardiology","Cairo","010123456"});
            model.addRow(new Object[]{2,"Dr Sara","Neurology","Giza","011987654"});

            add(topPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);

            // EVENTS
            addButton.addActionListener(e -> openAddDoctorDialog());
            searchButton.addActionListener(e -> {

                String specialty = JOptionPane.showInputDialog(
                        this,
                        "Enter Specialty"
                );

                TableRowSorter<DefaultTableModel> sorter =
                        new TableRowSorter<>(model);

                table.setRowSorter(sorter);

                if(specialty.trim().length() == 0){

                    sorter.setRowFilter(null);

                }else{

                    sorter.setRowFilter(RowFilter.regexFilter(
                            "(?i)" + specialty,
                            2
                    ));

                }

            });

        }

        // BUTTON STYLE
        private void styleButton(JButton button){

            button.setFocusPainted(false);
            button.setBackground(new Color(24,44,97));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Segoe UI", Font.BOLD,15));
            button.setPreferredSize(new Dimension(200,40));

        }

        // ADD DOCTOR DIALOG
        private void openAddDoctorDialog(){

            JDialog dialog = new JDialog();

            dialog.setTitle("Add Doctor");
            dialog.setSize(400,400);
            dialog.setLocationRelativeTo(null);
            dialog.setLayout(new GridLayout(5,2,10,10));

            ((JComponent) dialog.getContentPane())
                    .setBorder(new EmptyBorder(20,20,20,20));

            JTextField nameField = new JTextField();
            JTextField specialtyField = new JTextField();
            JTextField branchField = new JTextField();
            JTextField phoneField = new JTextField();

            JButton saveButton = new JButton("Save");

            dialog.add(new JLabel("Name"));
            dialog.add(nameField);

            dialog.add(new JLabel("Specialty"));
            dialog.add(specialtyField);

            dialog.add(new JLabel("Branch"));
            dialog.add(branchField);

            dialog.add(new JLabel("Phone"));
            dialog.add(phoneField);

            dialog.add(new JLabel(""));
            dialog.add(saveButton);

            saveButton.addActionListener(e -> {

                model.addRow(new Object[]{
                        model.getRowCount()+1,
                        nameField.getText(),
                        specialtyField.getText(),
                        branchField.getText(),
                        phoneField.getText()
                });

                dialog.dispose();

            });

            dialog.setVisible(true);

        }
    }

