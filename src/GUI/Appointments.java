package GUI;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class Appointments extends JPanel
{
        JTable table;
        DefaultTableModel model;
        public Appointments(){

            setLayout(new BorderLayout());
            setBackground(new Color(245,245,245));

            // TOP PANEL
            JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            topPanel.setBackground(new Color(245,245,245));

            JButton addButton = new JButton("Schedule Appointment");
            JButton updateButton = new JButton("Update Status");

            styleButton(addButton);
            styleButton(updateButton);

            topPanel.add(addButton);
            topPanel.add(updateButton);

            // TABLE
            String[] columns = {
                    "Appointment ID",
                    "Patient",
                    "Doctor",
                    "Date",
                    "Time",
                    "Status"
            };

            model = new DefaultTableModel(columns,0);

            table = new JTable(model);

            table.setRowHeight(30);
            table.setFont(new Font("Segoe UI", Font.PLAIN,16));
            table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD,16));

            JScrollPane scrollPane = new JScrollPane(table);

            // SAMPLE DATA
            model.addRow(new Object[]{
                    1,
                    "Ahmed Ali",
                    "Dr Ahmed",
                    "2026-05-10",
                    "10:00 AM",
                    "Pending"
            });

            model.addRow(new Object[]{
                    2,
                    "Sara Mohamed",
                    "Dr Sara",
                    "2026-05-11",
                    "02:00 PM",
                    "Completed"
            });

            add(topPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);

            // EVENTS
            addButton.addActionListener(e -> openAppointmentDialog());

            updateButton.addActionListener(e -> updateAppointmentStatus());

        }

        // BUTTON STYLE
        private void styleButton(JButton button){

            button.setFocusPainted(false);
            button.setBackground(new Color(24,44,97));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Segoe UI", Font.BOLD,15));
            button.setPreferredSize(new Dimension(220,40));

        }

        // ADD APPOINTMENT
        private void openAppointmentDialog(){

            JDialog dialog = new JDialog();

            dialog.setTitle("Schedule Appointment");
            dialog.setSize(400,450);
            dialog.setLocationRelativeTo(null);
            dialog.setLayout(new GridLayout(6,2,10,10));

            ((JComponent) dialog.getContentPane())
                    .setBorder(new EmptyBorder(20,20,20,20));

            JTextField patientField = new JTextField();
            JTextField doctorField = new JTextField();
            JTextField dateField = new JTextField();
            JTextField timeField = new JTextField();

            String[] statuses = {
                    "Pending",
                    "Completed",
                    "Cancelled"
            };

            JComboBox<String> statusBox =
                    new JComboBox<>(statuses);

            JButton saveButton = new JButton("Save");

            dialog.add(new JLabel("Patient"));
            dialog.add(patientField);

            dialog.add(new JLabel("Doctor"));
            dialog.add(doctorField);

            dialog.add(new JLabel("Date"));
            dialog.add(dateField);

            dialog.add(new JLabel("Time"));
            dialog.add(timeField);

            dialog.add(new JLabel("Status"));
            dialog.add(statusBox);

            dialog.add(new JLabel(""));
            dialog.add(saveButton);

            saveButton.addActionListener(e -> {

                model.addRow(new Object[]{
                        model.getRowCount()+1,
                        patientField.getText(),
                        doctorField.getText(),
                        dateField.getText(),
                        timeField.getText(),
                        statusBox.getSelectedItem()
                });

                dialog.dispose();

            });

            dialog.setVisible(true);

        }

        // UPDATE STATUS
        private void updateAppointmentStatus(){

            int selectedRow = table.getSelectedRow();

            if(selectedRow == -1){

                JOptionPane.showMessageDialog(
                        this,
                        "Please select appointment first"
                );

                return;
            }

            String[] statuses = {
                    "Pending",
                    "Completed",
                    "Cancelled"
            };

            String newStatus = (String) JOptionPane.showInputDialog(
                    this,
                    "Select New Status",
                    "Update Status",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    statuses,
                    statuses[0]
            );

            if(newStatus != null){

                model.setValueAt(newStatus, selectedRow, 5);

            }

        }
    }

