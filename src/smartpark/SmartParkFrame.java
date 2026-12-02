package smartpark;

public class SmartParkFrame extends javax.swing.JFrame {
    private final Accounts accounts = new Accounts();

    public SmartParkFrame() {
        initComponents();
        loginButton.addActionListener(event -> logIn());
        clearButton.addActionListener(event -> clearForm());
        exitButton.addActionListener(event -> dispose());
        getRootPane().setDefaultButton(loginButton);
        setMinimumSize(getMinimumSize());
        setLocationRelativeTo(null);
        javax.swing.SwingUtilities.invokeLater(usernameField::requestFocusInWindow);
    }

    private void logIn() {
        String personnel = personnelField.getText().strip();
        if (personnel.isEmpty()) {
            messageLabel.setText("Enter the Personnel on Duty.");
            personnelField.requestFocusInWindow();
            return;
        }

        char[] entered = passwordField.getPassword();
        try {
            if (accounts.matches(usernameField.getText(), entered)) {
                SmartParkSession session = new SmartParkSession(personnel);
                session.open(this, new ParkingDeskForm(session));
            } else {
                messageLabel.setText("Username or Password is Incorrect.");
                passwordField.selectAll();
                passwordField.requestFocusInWindow();
            }
        } catch (java.io.IOException ex) {
            messageLabel.setText("Could not read the local accounts. Try again.");
        } finally {
            java.util.Arrays.fill(entered, '\0');
        }
    }

    private void clearForm() {
        usernameField.setText("");
        passwordField.setText("");
        personnelField.setText("");
        messageLabel.setText(" ");
        usernameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new SmartParkFrame().setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        loginCard = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        personnelLabel = new javax.swing.JLabel();
        personnelField = new javax.swing.JTextField();
        messageLabel = new javax.swing.JLabel();
        loginButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        exitButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SmartPark Management");
        loginCard.setBackground(new java.awt.Color(230, 231, 235));
        headingLabel.setText("SmartPark Management");
        headingLabel.setFont(new java.awt.Font("Serif", 1, 31));
        usernameLabel.setText("Username:");
        usernameLabel.setFont(new java.awt.Font("Serif", 1, 18));
        usernameLabel.setLabelFor(usernameField);
        passwordLabel.setText("Password:");
        passwordLabel.setFont(new java.awt.Font("Serif", 1, 18));
        passwordLabel.setLabelFor(passwordField);
        personnelLabel.setText("Personnel on Duty:");
        personnelLabel.setFont(new java.awt.Font("Serif", 1, 18));
        personnelLabel.setLabelFor(personnelField);
        messageLabel.setText(" ");
        messageLabel.setForeground(new java.awt.Color(155, 38, 44));
        loginButton.setText("LOGIN");
        clearButton.setText("CLEAR");
        exitButton.setText("EXIT");

        javax.swing.GroupLayout cardLayout = new javax.swing.GroupLayout(loginCard);
        loginCard.setLayout(cardLayout);
        cardLayout.setHorizontalGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(cardLayout.createSequentialGroup()
                        .addGap(0, 0, 32767)
                        .addComponent(headingLabel)
                        .addGap(0, 0, 32767))
                    .addGroup(cardLayout.createSequentialGroup()
                        .addComponent(usernameLabel, 166, 166, 166)
                        .addGap(12, 12, 12)
                        .addComponent(usernameField, 100, 360, 32767))
                    .addGroup(cardLayout.createSequentialGroup()
                        .addComponent(passwordLabel, 166, 166, 166)
                        .addGap(12, 12, 12)
                        .addComponent(passwordField, 100, 360, 32767))
                    .addGroup(cardLayout.createSequentialGroup()
                        .addComponent(personnelLabel, 166, 166, 166)
                        .addGap(12, 12, 12)
                        .addComponent(personnelField, 100, 360, 32767))
                    .addComponent(messageLabel, 0, 360, 32767)
                    .addGroup(cardLayout.createSequentialGroup()
                        .addComponent(loginButton, 100, 100, 100)
                        .addGap(10, 20, 32767)
                        .addComponent(clearButton, 100, 100, 100)
                        .addGap(10, 20, 32767)
                        .addComponent(exitButton, 100, 100, 100)))
                .addGap(30, 30, 30)));
        cardLayout.setVerticalGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(headingLabel)
                .addGap(25, 25, 25)
                .addGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(usernameLabel)
                    .addComponent(usernameField, 34, 36, 36))
                .addGap(18, 18, 18)
                .addGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField, 34, 36, 36))
                .addGap(18, 18, 18)
                .addGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(personnelLabel)
                    .addComponent(personnelField, 34, 36, 36))
                .addGap(7, 7, 7)
                .addComponent(messageLabel)
                .addGap(8, 8, 8)
                .addGroup(cardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(loginButton, 34, 34, 34)
                    .addComponent(clearButton, 34, 34, 34)
                    .addComponent(exitButton, 34, 34, 34))
                .addGap(24, 24, 24)));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 30, 32767)
                .addComponent(loginCard, -2, 600, 650)
                .addGap(16, 30, 32767)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 25, 32767)
                .addComponent(loginCard, -2, -1, -2)
                .addGap(16, 25, 32767)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel loginCard;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel personnelLabel;
    private javax.swing.JTextField personnelField;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JButton loginButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton exitButton;
    // End of variables declaration//GEN-END:variables
}
