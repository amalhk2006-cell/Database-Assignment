package GUI;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainDashboard extends JFrame {

    JPanel sidebar, contentPanel;
    Patients patients;
    Doctors doctors;
    Appointments appointments;

    public MainDashboard() {
        // FRAME
        setTitle("Healthcare Management System");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // SIDEBAR
        sidebar = new JPanel();
        sidebar.setBackground(new Color(24, 44, 97));
        sidebar.setPreferredSize(new Dimension(280, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        // LOGO/TITLE
        JLabel title = new JLabel(" Hospital System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        title.setBorder(new EmptyBorder(30,1,20,15));

        sidebar.add(title);

        // BUTTONS
        sidebar.add(createMenuButton("Dashboard"));
        //-------------------PATIENTS----------------------//
        JButton patientsButton = createMenuButton("Patients");

        patientsButton.addActionListener(e -> {

            contentPanel.removeAll();

            JLabel header = new JLabel("Patients Management");
            header.setFont(new Font("Segoe UI", Font.BOLD, 30));
            header.setBorder(new EmptyBorder(20,20,20,20));

            contentPanel.add(header, BorderLayout.NORTH);
            contentPanel.add(patients, BorderLayout.CENTER);

            contentPanel.revalidate();
            contentPanel.repaint();

        });

        sidebar.add(patientsButton);
        //===============================================//
        //-----------------DOCTORS----------------------//
        JButton doctorsButton = createMenuButton("Doctors");

        doctorsButton.addActionListener(e -> {

            contentPanel.removeAll();

            JLabel header = new JLabel("Doctors Management");
            header.setFont(new Font("Segoe UI", Font.BOLD, 30));
            header.setBorder(new EmptyBorder(20,20,20,20));

            contentPanel.add(header, BorderLayout.NORTH);
            contentPanel.add(doctors, BorderLayout.CENTER);

            contentPanel.revalidate();
            contentPanel.repaint();

        });
        sidebar.add(doctorsButton);
        //=================================================//
        //-----------------Appointments--------------------//
        JButton appointmentsButton = createMenuButton("Appointments");

        appointmentsButton.addActionListener(e -> {

            contentPanel.removeAll();

            JLabel header = new JLabel("Appointments Management");
            header.setFont(new Font("Segoe UI", Font.BOLD, 30));
            header.setBorder(new EmptyBorder(20,20,20,20));

            contentPanel.add(header, BorderLayout.NORTH);
            contentPanel.add(appointments, BorderLayout.CENTER);

            contentPanel.revalidate();
            contentPanel.repaint();

        });

        sidebar.add(appointmentsButton);
        //=================================================//
        sidebar.add(createMenuButton("Prescriptions"));
        sidebar.add(createMenuButton("Search"));
        sidebar.add(createMenuButton("Reports"));
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(createMenuButton("Logout"));

        // CONTENT PANEL
        contentPanel = new JPanel();
        patients=new Patients();
        doctors=new Doctors();
        appointments= new Appointments();
        contentPanel.setBackground(new Color(245,245,245));
        contentPanel.setLayout(new BorderLayout());

        // HEADER
        JLabel header = new JLabel("Dashboard");
        header.setFont(new Font("Segoe UI", Font.BOLD, 30));
        header.setBorder(new EmptyBorder(20,20,20,20));

        contentPanel.add(header, BorderLayout.NORTH);

        // CARDS PANEL
        JPanel cardsPanel = new JPanel();
        cardsPanel.setBackground(new Color(245,245,245));
        cardsPanel.setLayout(new GridLayout(2,2,20,20));
        cardsPanel.setBorder(new EmptyBorder(30,30,30,30));

        cardsPanel.add(createCard("Total Patients", "120"));
        cardsPanel.add(createCard("Total Doctors", "35"));
        cardsPanel.add(createCard("Appointments Today", "18"));
        cardsPanel.add(createCard("Active Prescriptions", "76"));

        contentPanel.add(cardsPanel, BorderLayout.CENTER);

        // ADD PANELS
        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // MENU BUTTON
    private JButton createMenuButton(String text){

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(250,50));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setBackground(new Color(24,44,97));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(0,25,0,0));

        return button;
    }

    // DASHBOARD CARDS
    private JPanel createCard(String title, String value){

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        titleLabel.setBorder(new EmptyBorder(15,15,10,10));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
        valueLabel.setBorder(new EmptyBorder(10,15,15,10));

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);

        return panel;
    }

    public static void main(String[] args) {
        new MainDashboard();
    }
}
