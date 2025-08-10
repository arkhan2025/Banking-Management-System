package com.bankingsystem.GeneralManager;

import com.bankingsystem.auth.LoginPage;
import javax.swing.*;
import java.sql.*;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class GMHome extends javax.swing.JFrame {

    private Connection Con;
    private String userId;

    public GMHome(Connection con, String userId) {

    initComponents();  

    this.Con = con;
    this.userId = userId;

    loadAdminName(userId);
    loadDashboardStats();
    loadTotalNotificationCount();

    setVisible(true); 
}
    public GMHome() {
        initComponents();
    }

    private void loadAdminName(String userId) {
    try {
        String query = "SELECT Name, balance FROM Admin WHERE ID = ?";
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, userId); 
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) 
            Name.setText(rs.getString("Name"));
            Balance.setText(rs.getString("balance"));
        
        int cworkedcount = 0;
            int cabsentcount = 0;
            int today = LocalDate.now().getDayOfMonth();

            StringBuilder presentBuilder = new StringBuilder();
            StringBuilder absentBuilder = new StringBuilder();

            for (int i = 1; i <= 31; i++) {
                String col = "`" + i + "`";
                presentBuilder.append("CASE WHEN ").append(col).append(" = 'P' THEN 1 ELSE 0 END");
                if (i < 31) presentBuilder.append(" + ");

                if (i <= today) {
                    absentBuilder.append("CASE WHEN ").append(col).append(" = 'A' THEN 1 ELSE 0 END");
                    if (i < today) absentBuilder.append(" + ");
                }
            }

            String presentCountSQL = presentBuilder.toString();
            String absentCountSQL = absentBuilder.toString();

            String query1 = "SELECT (" + presentCountSQL + ") AS present_count, (" + absentCountSQL + ") AS past_absent_count " +
                           "FROM admin WHERE ID = ?";

            PreparedStatement pst1 = Con.prepareStatement(query1);
            pst1.setString(1, userId);
            ResultSet rs1 = pst1.executeQuery();

            if (rs1.next()) {
                cworkedcount = rs1.getInt("present_count");
                cabsentcount = rs1.getInt("past_absent_count");
            }

            CWDays.setText(String.valueOf(cworkedcount));
            CADays.setText(String.valueOf(cabsentcount));
        
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading name: " + e.getMessage());
        SoundPlayer soundPlayer = new SoundPlayer();
soundPlayer.playErrorSound(Con, userId);
    }
    
    
            
    
}
    private void loadTotalNotificationCount() {
    try {
        int totalCount = 0;

        // Count all 'Pending' from request table
        String requestQuery = "SELECT COUNT(*) FROM request WHERE request_status = 'Pending' AND request_type != 'Salary'";

        PreparedStatement pst1 = Con.prepareStatement(requestQuery);
        ResultSet rs1 = pst1.executeQuery();
        if (rs1.next()) {
            totalCount += rs1.getInt(1);
        }
        // Set the label
        TotalNotificationCount.setText(String.valueOf("Notification("+totalCount+")"));

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading notification count: " + e.getMessage());
        SoundPlayer soundPlayer = new SoundPlayer();
soundPlayer.playErrorSound(Con, userId);
    }
}
    
    private void loadDashboardStats() {
        try {
            // New User Requests
            String newUserQuery = "SELECT COUNT(*) FROM request WHERE request_type = 'New User'";
            PreparedStatement pst1 = Con.prepareStatement(newUserQuery);
            ResultSet rs1 = pst1.executeQuery();
            if (rs1.next()) {
                PendingNewUserApprovals.setText(rs1.getString(1));
            }

            // Pending Transaction Approvals
            String transactionQuery = "SELECT COUNT(*) FROM transaction WHERE transaction_approval = 'pending'";
            PreparedStatement pst2 = Con.prepareStatement(transactionQuery);
            ResultSet rs2 = pst2.executeQuery();
            if (rs2.next()) {
                PendingTransactionApprovals.setText(rs2.getString(1));
            }

            // Pending Account Reactivation Requests
            String reactivateQuery = "SELECT COUNT(*) FROM request WHERE request_type = 'Reactivate'";
            PreparedStatement pst3 = Con.prepareStatement(reactivateQuery);
            ResultSet rs3 = pst3.executeQuery();
            if (rs3.next()) {
                PendingAccountReactivationApprovals.setText(rs3.getString(1));
            }

            // Unopened Feedback
            String feedbackQuery = "SELECT COUNT(*) FROM feedback WHERE status = 'unopened'";
            PreparedStatement pst4 = Con.prepareStatement(feedbackQuery);
            ResultSet rs4 = pst4.executeQuery();
            if (rs4.next()) {
                UserFeedback.setText(rs4.getString(1));
            }

            // Total Deposit
            String depositQuery = "SELECT IFNULL(SUM(amount), 0.00) FROM transaction WHERE transaction_type = 'deposit' AND DATE(transaction_date) = CURDATE()";
            PreparedStatement pst5 = Con.prepareStatement(depositQuery);
            ResultSet rs5 = pst5.executeQuery();
            if (rs5.next()) {
                TotalDeposit.setText(String.format("%.2f", rs5.getDouble(1)));
            }

            // Total Withdraw
            String withdrawQuery = "SELECT IFNULL(SUM(amount), 0.00) FROM transaction WHERE transaction_type = 'withdraw' AND DATE(transaction_date) = CURDATE()";
            PreparedStatement pst6 = Con.prepareStatement(withdrawQuery);
            ResultSet rs6 = pst6.executeQuery();
            if (rs6.next()) {
                TotalWithdraw.setText(String.format("%.2f", rs6.getDouble(1)));
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading dashboard stats: " + e.getMessage());
            SoundPlayer soundPlayer = new SoundPlayer();
soundPlayer.playErrorSound(Con, userId);
        }
    }
    
    public class SoundPlayer {
        public void playSuccessSound(Connection con, String userId) {
    try {
        // Check the 'sound' column in the 'admin' table for the specific user
        String query = "SELECT sound FROM admin WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setString(1, userId);  // Use userId as parameter
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            String soundStatus = rs.getString("sound");

            // If the sound is 'On', play the success sound
            if ("On".equalsIgnoreCase(soundStatus)) {
                URL soundURL = getClass().getClassLoader().getResource("success.wav");
                if (soundURL != null) {
                    AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundURL);
                    Clip clip = AudioSystem.getClip();
                    clip.open(audioIn);
                    clip.start();
                } else {
                    System.out.println("Success sound file not found!");
                }
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

        public void playErrorSound(Connection con, String userId) {
    try {
        // Check the 'sound' column in the 'admin' table for the specific user
        String query = "SELECT sound FROM admin WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setString(1, userId);  // Use userId as parameter
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            String soundStatus = rs.getString("sound");

            // If the sound is 'On', play the error sound
            if ("On".equalsIgnoreCase(soundStatus)) {
                URL soundURL = getClass().getClassLoader().getResource("error.wav");
                if (soundURL != null) {
                    AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundURL);
                    Clip clip = AudioSystem.getClip();
                    clip.open(audioIn);
                    clip.start();
                } else {
                    System.out.println("Error sound file not found!");
                }
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        PendingTransactionApprovals = new javax.swing.JLabel();
        PendingNewUserApprovals = new javax.swing.JLabel();
        PendingAccountReactivationApprovals = new javax.swing.JLabel();
        UserFeedback = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        TotalDeposit = new javax.swing.JLabel();
        TotalWithdraw = new javax.swing.JLabel();
        PendingTransactionApprovalView = new javax.swing.JButton();
        PendingNEwUserApprovalView = new javax.swing.JButton();
        PendingAccountReactivationView = new javax.swing.JButton();
        USerFeedbackView = new javax.swing.JButton();
        EmployeeListVview = new javax.swing.JButton();
        WithdrawSalary = new javax.swing.JButton();
        InitiateSalary = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        CADays = new javax.swing.JLabel();
        CWDays = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        Balance = new javax.swing.JLabel();
        LogoutButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        Home = new javax.swing.JButton();
        TotalNotificationCount = new javax.swing.JLabel();
        UserManagement = new javax.swing.JLabel();
        Transactions = new javax.swing.JLabel();
        AccountApproval = new javax.swing.JLabel();
        Settings = new javax.swing.JLabel();
        NewEmployeeButton = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(153, 173, 180));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel9.setText("User Feedback");

        jLabel4.setText("Pending Transaction Approvals");

        jLabel6.setText("Pending New User Approval");

        jLabel7.setText("Employee List");

        jLabel8.setText("Pending Account Reactivation Request");

        PendingTransactionApprovals.setText(":");

        PendingNewUserApprovals.setText(":");

        PendingAccountReactivationApprovals.setText(":");

        UserFeedback.setText(":");

        jLabel3.setText("Total Deposit");

        jLabel5.setText("Total Withdraw");

        TotalDeposit.setText(":");

        TotalWithdraw.setText(":");

        PendingTransactionApprovalView.setText("View");
        PendingTransactionApprovalView.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PendingTransactionApprovalViewMouseClicked(evt);
            }
        });

        PendingNEwUserApprovalView.setText("View");
        PendingNEwUserApprovalView.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PendingNEwUserApprovalViewMouseClicked(evt);
            }
        });

        PendingAccountReactivationView.setText("View");
        PendingAccountReactivationView.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PendingAccountReactivationViewMouseClicked(evt);
            }
        });

        USerFeedbackView.setText("View");
        USerFeedbackView.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                USerFeedbackViewMouseClicked(evt);
            }
        });

        EmployeeListVview.setText("View");
        EmployeeListVview.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EmployeeListVviewMouseClicked(evt);
            }
        });

        WithdrawSalary.setText("Withdraw");
        WithdrawSalary.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                WithdrawSalaryMouseClicked(evt);
            }
        });

        InitiateSalary.setText("Initiate Salary");
        InitiateSalary.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                InitiateSalaryMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                InitiateSalaryMouseEntered(evt);
            }
        });
        InitiateSalary.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InitiateSalaryActionPerformed(evt);
            }
        });

        jLabel10.setText("Current Month Absent Days");

        jLabel11.setText("Current Month Working days");

        CADays.setText(":");

        CWDays.setText(":");

        jLabel12.setText("Current balance :");

        Balance.setText(":");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CWDays))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TotalDeposit)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(InitiateSalary)
                        .addGap(104, 104, 104)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(TotalWithdraw))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CADays)))
                        .addGap(137, 137, 137))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(215, 215, 215)
                        .addComponent(jLabel12)
                        .addGap(18, 18, 18)
                        .addComponent(Balance)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(WithdrawSalary)
                        .addGap(216, 216, 216))))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(213, 213, 213)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PendingTransactionApprovals, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(PendingNewUserApprovals, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(PendingAccountReactivationApprovals, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(UserFeedback, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(45, 45, 45))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PendingTransactionApprovalView, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PendingNEwUserApprovalView, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PendingAccountReactivationView, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(USerFeedbackView, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(EmployeeListVview))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(WithdrawSalary)
                    .addComponent(Balance))
                .addGap(41, 41, 41)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(PendingTransactionApprovalView)
                    .addComponent(PendingTransactionApprovals))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(PendingNEwUserApprovalView)
                    .addComponent(PendingNewUserApprovals))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(PendingAccountReactivationView)
                    .addComponent(PendingAccountReactivationApprovals))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(USerFeedbackView)
                    .addComponent(UserFeedback))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(EmployeeListVview))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(CWDays)
                            .addComponent(InitiateSalary))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TotalDeposit)
                            .addComponent(jLabel3)
                            .addComponent(TotalWithdraw)
                            .addComponent(jLabel5)))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel10)
                        .addComponent(CADays)))
                .addGap(13, 13, 13))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        LogoutButton.setText("Log out");
        LogoutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogoutButtonMouseClicked(evt);
            }
        });
        LogoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutButtonActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("General Manager Dashboard");

        jLabel2.setText("Name");

        Name.setText(":");

        Home.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Home.setForeground(new java.awt.Color(153, 173, 180));
        Home.setText("Home");
        Home.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Home.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HomeMouseClicked(evt);
            }
        });
        Home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HomeActionPerformed(evt);
            }
        });

        TotalNotificationCount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TotalNotificationCount.setForeground(new java.awt.Color(255, 51, 51));
        TotalNotificationCount.setText(":");

        UserManagement.setBackground(new java.awt.Color(255, 255, 255));
        UserManagement.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        UserManagement.setText("Management");
        UserManagement.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        UserManagement.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UserManagementMouseClicked(evt);
            }
        });

        Transactions.setBackground(new java.awt.Color(255, 255, 255));
        Transactions.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transactions.setText("Transactions");
        Transactions.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Transactions.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionsMouseClicked(evt);
            }
        });

        AccountApproval.setBackground(new java.awt.Color(255, 255, 255));
        AccountApproval.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AccountApproval.setText("Account Approvals");
        AccountApproval.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        AccountApproval.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AccountApprovalMouseClicked(evt);
            }
        });

        Settings.setBackground(new java.awt.Color(255, 255, 255));
        Settings.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Settings.setText("Settings");
        Settings.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Settings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SettingsMouseClicked(evt);
            }
        });

        NewEmployeeButton.setText("Create Employee");
        NewEmployeeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NewEmployeeButtonMouseClicked(evt);
            }
        });
        NewEmployeeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewEmployeeButtonActionPerformed(evt);
            }
        });

        jButton1.setText("Create User");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NewEmployeeButton, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE))
                .addGap(234, 234, 234)
                .addComponent(LogoutButton)
                .addGap(70, 70, 70))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Name))
                            .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(60, 60, 60)
                        .addComponent(UserManagement)
                        .addGap(49, 49, 49)
                        .addComponent(Transactions)
                        .addGap(59, 59, 59)
                        .addComponent(AccountApproval)
                        .addGap(64, 64, 64)
                        .addComponent(Settings))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(248, 248, 248)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(351, 351, 351)
                        .addComponent(TotalNotificationCount)))
                .addContainerGap(101, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(Name))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TotalNotificationCount)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Home)
                    .addComponent(UserManagement)
                    .addComponent(AccountApproval)
                    .addComponent(Settings)
                    .addComponent(Transactions))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LogoutButton)
                    .addComponent(NewEmployeeButton))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void LogoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LogoutButtonActionPerformed

    private void HomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HomeActionPerformed

    private void NewEmployeeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewEmployeeButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NewEmployeeButtonActionPerformed

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
            // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void LogoutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutButtonMouseClicked
    new LoginPage().setVisible(true);
    this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_LogoutButtonMouseClicked

    private void UserManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserManagementMouseClicked
    new GMUserManagement(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_UserManagementMouseClicked

    private void TransactionsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionsMouseClicked
    new GMTransactionsList(Con, userId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_TransactionsMouseClicked

    private void SettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsMouseClicked
    
        new GMSettings(Con, userId).setVisible(true);
    this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_SettingsMouseClicked

    private void AccountApprovalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountApprovalMouseClicked
    new GMAccountApproval(Con, userId).setVisible(true);
    this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_AccountApprovalMouseClicked

    private void PendingTransactionApprovalViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PendingTransactionApprovalViewMouseClicked
       new TransactionReqList(Con, userId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_PendingTransactionApprovalViewMouseClicked

    private void NewEmployeeButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NewEmployeeButtonMouseClicked
    new EmployeeRegistration(Con, userId).setVisible(true);
    this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_NewEmployeeButtonMouseClicked

    private void USerFeedbackViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_USerFeedbackViewMouseClicked
    new FeedbackList(Con, userId).setVisible(true);
    this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_USerFeedbackViewMouseClicked

    private void EmployeeListVviewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EmployeeListVviewMouseClicked
    new GMEmpManagement(Con, userId).setVisible(true);
    this.dispose();            // TODO add your handling code here:
    }//GEN-LAST:event_EmployeeListVviewMouseClicked

    private void PendingAccountReactivationViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PendingAccountReactivationViewMouseClicked
    new AccountReactivationReqList(Con, userId, GMHome.this).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_PendingAccountReactivationViewMouseClicked

    private void PendingNEwUserApprovalViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PendingNEwUserApprovalViewMouseClicked
    new NewUserReqList(Con, userId, GMHome.this).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_PendingNEwUserApprovalViewMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
    new GMUserRegistration(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void WithdrawSalaryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_WithdrawSalaryMouseClicked
try {
    
    // Generate request ID
    String prefixRq = "RQ";
    String time = new SimpleDateFormat("HHmmss").format(new java.util.Date());
    String last4UserId = userId.length() >= 4 ? userId.substring(userId.length() - 4) : userId;
    String hexRq = String.format("%04X", (int) (Math.random() * 0x10000));
    String requestId = prefixRq + time + last4UserId + hexRq;

    // Get full name from admin table
    String fullName = "";
    String nameQuery = "SELECT first_name, last_name FROM admin WHERE ID = ?";
    PreparedStatement nameStmt = Con.prepareStatement(nameQuery);
    nameStmt.setString(1, userId);
    ResultSet rs = nameStmt.executeQuery();
    if (rs.next()) {
        fullName = rs.getString("first_name") + " " + rs.getString("last_name");
    } else {
        JOptionPane.showMessageDialog(this, "Admin acount not found.", "Error", JOptionPane.ERROR_MESSAGE);
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        return;
    }

    // Get current date and time
    java.util.Date now = new java.util.Date();
    String currentDate = new SimpleDateFormat("yyyy-MM-dd").format(now);
    String currentTime = new SimpleDateFormat("HH:mm:ss").format(now);
    String currentYearMonth = new SimpleDateFormat("yyyy-MM").format(now);

    // Check if request already exists this month for this user
    String checkSQL = "SELECT 1 FROM request WHERE user_id = ? AND request_type = 'Salary' AND DATE_FORMAT(request_date, '%Y-%m') = ?";
    PreparedStatement checkStmt = Con.prepareStatement(checkSQL);
    checkStmt.setString(1, userId);
    checkStmt.setString(2, currentYearMonth);
    ResultSet checkRs = checkStmt.executeQuery();

    if (checkRs.next()) {
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Salary request for this month already exists.", "Duplicate Request", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Insert into request table
    String insertRequestSQL = "INSERT INTO request (request_id, request_type, request_date, request_time, user_id) VALUES (?, ?, ?, ?, ?)";
    PreparedStatement requestStmt = Con.prepareStatement(insertRequestSQL);
    requestStmt.setString(1, requestId);
    requestStmt.setString(2, "Salary");
    requestStmt.setString(3, currentDate);
    requestStmt.setString(4, currentTime);
    requestStmt.setString(5, userId);
    requestStmt.executeUpdate();

    SoundPlayer soundPlayer = new SoundPlayer();
    soundPlayer.playSuccessSound(Con, userId);
    JOptionPane.showMessageDialog(this, "Salary request has been sent.");


} catch (NumberFormatException ex) {
    // Optional handling
} catch (SQLException ex) {
    JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    SoundPlayer soundPlayer = new SoundPlayer();
soundPlayer.playErrorSound(Con, userId);
    ex.printStackTrace();
} catch (Exception ex) {
    JOptionPane.showMessageDialog(this, "Unexpected error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    SoundPlayer soundPlayer = new SoundPlayer();
soundPlayer.playErrorSound(Con, userId);
    ex.printStackTrace();
}        // TODO add your handling code here:
    }//GEN-LAST:event_WithdrawSalaryMouseClicked

    private void InitiateSalaryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InitiateSalaryMouseClicked

    try {
    Con.setAutoCommit(false); // Begin transaction

    LocalDate today = LocalDate.now();
    int currentMonth = today.getMonthValue();
    int currentYear = today.getYear();

    // First, check if salary already issued this month for any employee or admin
    String checkEmployeeSalarySQL = "SELECT COUNT(*) AS cnt FROM employees WHERE salary_date IS NOT NULL AND YEAR(salary_date) = ? AND MONTH(salary_date) = ?";
    PreparedStatement checkEmployeeStmt = Con.prepareStatement(checkEmployeeSalarySQL);
    checkEmployeeStmt.setInt(1, currentYear);
    checkEmployeeStmt.setInt(2, currentMonth);
    ResultSet employeeCheckRs = checkEmployeeStmt.executeQuery();

    boolean salaryAlreadyPaid = false;
    if (employeeCheckRs.next()) {
        if (employeeCheckRs.getInt("cnt") > 0) {
            salaryAlreadyPaid = true;
        }
    }
    employeeCheckRs.close();
    checkEmployeeStmt.close();

    if (!salaryAlreadyPaid) {
        // Check admin salary_date too
        String checkAdminSalarySQL = "SELECT salary_date FROM admin LIMIT 1";
        PreparedStatement checkAdminStmt = Con.prepareStatement(checkAdminSalarySQL);
        ResultSet adminRs = checkAdminStmt.executeQuery();

        if (adminRs.next()) {
            Date adminSalaryDate = adminRs.getDate("salary_date");
            if (adminSalaryDate != null) {
                LocalDate adminSalaryLocalDate = adminSalaryDate.toLocalDate();
                if (adminSalaryLocalDate.getYear() == currentYear && adminSalaryLocalDate.getMonthValue() == currentMonth) {
                    salaryAlreadyPaid = true;
                }
            }
        }

        adminRs.close();
        checkAdminStmt.close();
    }

    if (salaryAlreadyPaid) {
        // Salary already paid this month - do NOT initiate again
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(null, "Salary has already been issued for this month.");
        Con.rollback();
        return;
    }

    // ========================
    // Process Employee Salary
    // ========================
    String employeeQuery = "SELECT employee_id FROM employee_attendance";
    PreparedStatement empStmt = Con.prepareStatement(employeeQuery);
    ResultSet empRs = empStmt.executeQuery();

    while (empRs.next()) {
        String employeeId = empRs.getString("employee_id");

        // Get working days count from previous_working_days column
        String countQuery = "SELECT previous_working_days FROM employee_attendance WHERE employee_id = ?";
        PreparedStatement countStmt = Con.prepareStatement(countQuery);
        countStmt.setString(1, employeeId);
        ResultSet countRs = countStmt.executeQuery();

        int workingDays = 0;
        if (countRs.next()) {
            String daysStr = countRs.getString("previous_working_days");
            workingDays = (daysStr != null && !daysStr.isEmpty()) ? Integer.parseInt(daysStr) : 0;
        }
        countRs.close();
        countStmt.close();

        // Retrieve employee salary data
        PreparedStatement detailStmt = Con.prepareStatement(
            "SELECT salary, balance FROM employees WHERE employee_id = ?"
        );
        detailStmt.setString(1, employeeId);
        ResultSet detailRs = detailStmt.executeQuery();

        if (detailRs.next()) {
            double salary = detailRs.getDouble("salary");
            double balance = detailRs.getDouble("balance");
            double updatedBalance;

            if (workingDays > 20) {
                updatedBalance = balance + salary;
            } else {
                double dailyRate = salary / 30.0;
                double deductedAmount = (26 - workingDays) * dailyRate;
                double issuedSalary = salary - deductedAmount;
                updatedBalance = balance + issuedSalary;
            }

            PreparedStatement updateStmt = Con.prepareStatement(
                "UPDATE employees SET balance = ?, salary_date = ? WHERE employee_id = ?"
            );
            updateStmt.setDouble(1, updatedBalance);
            updateStmt.setDate(2, java.sql.Date.valueOf(today));
            updateStmt.setString(3, employeeId);
            updateStmt.executeUpdate();
            updateStmt.close();
        }

        detailRs.close();
        detailStmt.close();
    }

    empRs.close();
    empStmt.close();

    // =====================
    // Process Admin Salary
    // =====================
    String adminQuery = "SELECT salary, balance FROM admin LIMIT 1";
    PreparedStatement adminStmt = Con.prepareStatement(adminQuery);
    ResultSet adminRs = adminStmt.executeQuery();

    if (adminRs.next()) {
        double salary = adminRs.getDouble("salary");
        double balance = adminRs.getDouble("balance");
        double updatedBalance = balance + salary;

        PreparedStatement updateAdmin = Con.prepareStatement(
            "UPDATE admin SET balance = ?, salary_date = ?"
        );
        updateAdmin.setDouble(1, updatedBalance);
        updateAdmin.setDate(2, java.sql.Date.valueOf(today));
        updateAdmin.executeUpdate();
        updateAdmin.close();
    }

    adminRs.close();
    adminStmt.close();

    Con.commit(); // Commit all changes
       SoundPlayer soundPlayer = new SoundPlayer();
    soundPlayer.playSuccessSound(Con, userId);
    JOptionPane.showMessageDialog(null, "Salary initiated successfully.");
    soundPlayer.playSuccessSound(Con, "all");

} catch (SQLException ex) {
    try {
        Con.rollback(); // Rollback if error
    } catch (SQLException rollbackEx) {
        rollbackEx.printStackTrace();
    }

    SoundPlayer soundPlayer = new SoundPlayer();
    soundPlayer.playErrorSound(Con, "error");

    JOptionPane.showMessageDialog(null, "Error processing salary: " + ex.getMessage());
    ex.printStackTrace();
}
        // TODO add your handling code here:
    }//GEN-LAST:event_InitiateSalaryMouseClicked

    private void InitiateSalaryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InitiateSalaryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_InitiateSalaryActionPerformed

    private void InitiateSalaryMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_InitiateSalaryMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_InitiateSalaryMouseEntered

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GMHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GMHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GMHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GMHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GMHome().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AccountApproval;
    private javax.swing.JLabel Balance;
    private javax.swing.JLabel CADays;
    private javax.swing.JLabel CWDays;
    private javax.swing.JButton EmployeeListVview;
    private javax.swing.JButton Home;
    private javax.swing.JButton InitiateSalary;
    private javax.swing.JButton LogoutButton;
    private javax.swing.JLabel Name;
    private javax.swing.JButton NewEmployeeButton;
    private javax.swing.JLabel PendingAccountReactivationApprovals;
    private javax.swing.JButton PendingAccountReactivationView;
    private javax.swing.JButton PendingNEwUserApprovalView;
    private javax.swing.JLabel PendingNewUserApprovals;
    private javax.swing.JButton PendingTransactionApprovalView;
    private javax.swing.JLabel PendingTransactionApprovals;
    private javax.swing.JLabel Settings;
    private javax.swing.JLabel TotalDeposit;
    private javax.swing.JLabel TotalNotificationCount;
    private javax.swing.JLabel TotalWithdraw;
    private javax.swing.JLabel Transactions;
    private javax.swing.JButton USerFeedbackView;
    private javax.swing.JLabel UserFeedback;
    private javax.swing.JLabel UserManagement;
    private javax.swing.JButton WithdrawSalary;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
