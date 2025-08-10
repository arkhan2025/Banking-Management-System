/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bankingsystem.GeneralManager;

import com.bankingsystem.auth.LoginPage;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
/**
 *
 * @author User
 */
public class TransactionReq extends javax.swing.JFrame {

    private Connection Con;
    private String userId;
    private JFrame previousPage;
    private String clickedTransactionId;

    /**
     * Creates new form AdminDashboard
     */
    public TransactionReq(Connection con, String userId, String clickedTransactionId, JFrame previousPage) {
        this.userId = userId;
        this.Con = con;
        this.previousPage = previousPage;
        this.clickedTransactionId = clickedTransactionId;
        
        initComponents();
        loadAdminName(userId);
        loadUserId();
        loadTotalNotificationCount();
        loadTransactionInfo(clickedTransactionId);
        getUserIdBytransactionId(Con, clickedTransactionId);
    }
    
    private void loadAdminName(String userId) {
    try {
        // Modify the query to fetch the name from the Admin table where the ID matches userId
        String query = "SELECT Name FROM Admin WHERE ID = ?";
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, userId); // Use the provided userId as the parameter
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            // Set the Name field to the value retrieved from the Admin table
            Name1.setText(rs.getString("Name"));
        } else {
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
            JOptionPane.showMessageDialog(this, "No name found for the given Admin ID.");
        }
    } catch (SQLException e) {
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error loading name: " + e.getMessage());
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
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error loading notification count: " + e.getMessage());
    }
}
    private void loadUserId() {
        System.out.println("User ID: " + userId); // or display in a label
    }
private void loadTransactionInfo(String clickedTransactionId) {
    try {
        // Step 1: Fetch transaction details
        String txQuery = "SELECT sender_id, receiver_id, amount, transaction_date, transaction_time " +
                         "FROM transaction WHERE transaction_id = ?";
        PreparedStatement txPst = Con.prepareStatement(txQuery);
        txPst.setString(1, clickedTransactionId);
        ResultSet txRs = txPst.executeQuery();

        if (!txRs.next()) {
            
           SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId); 
        JOptionPane.showMessageDialog(this, "No transaction found with transaction_id: " + clickedTransactionId);
            return;
        }

        String senderId = txRs.getString("sender_id");
        String receiverId = txRs.getString("receiver_id");
        String amount = txRs.getString("amount");
        String transactionDate = txRs.getString("transaction_date");
        String transactionTime = txRs.getString("transaction_time");

        // Step 2: Get sender full name
        String senderQuery = "SELECT first_name, last_name FROM users WHERE user_id = ?";
        PreparedStatement senderPst = Con.prepareStatement(senderQuery);
        senderPst.setString(1, senderId);
        ResultSet senderRs = senderPst.executeQuery();

        if (senderRs.next()) {
            String senderFullName = senderRs.getString("first_name") + " " + senderRs.getString("last_name");
            SName.setText(senderFullName);
            SId.setText(senderId);
        }

        senderRs.close();
        senderPst.close();

        // Step 3: Get receiver full name
        String receiverQuery = "SELECT first_name, last_name FROM users WHERE user_id = ?";
        PreparedStatement receiverPst = Con.prepareStatement(receiverQuery);
        receiverPst.setString(1, receiverId);
        ResultSet receiverRs = receiverPst.executeQuery();

        if (receiverRs.next()) {
            String receiverFullName = receiverRs.getString("first_name") + " " + receiverRs.getString("last_name");
            RName.setText(receiverFullName);
            RId.setText(receiverId);
        }

        receiverRs.close();
        receiverPst.close();

        // Step 4: Set amount
        Amount.setText(amount);

        // Step 5: Find note from request table using sender_id, transaction_date, transaction_time
        String noteQuery = "SELECT additional_note FROM request " +
                           "WHERE user_id = ? AND request_date = ? AND request_time = ?";
        PreparedStatement notePst = Con.prepareStatement(noteQuery);
        notePst.setString(1, senderId);
        notePst.setString(2, transactionDate);
        notePst.setString(3, transactionTime);
        ResultSet noteRs = notePst.executeQuery();

        if (noteRs.next()) {
            String note = noteRs.getString("additional_note");
            Note.setText(note);
        } else {
            Note.setText(""); // Optional: blank if not found
        }

        noteRs.close();
        notePst.close();
        txRs.close();
        txPst.close();

    } catch (SQLException e) {
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error loading transaction info: " + e.getMessage());
    }
}

    private String fetchedUserId;
    public static String getUserIdBytransactionId(Connection Con, String clickedTransactionId) {
        String sql = "SELECT user_id FROM transaction WHERE transaction_id = ?";
        String fetchedUserId = null;

        try (PreparedStatement pstmt = Con.prepareStatement(sql)) {
            pstmt.setString(1, clickedTransactionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    fetchedUserId = rs.getString("user_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fetchedUserId;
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
        jLabel1 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        LogOutButton = new javax.swing.JButton();
        Home = new javax.swing.JLabel();
        UserManagement = new javax.swing.JLabel();
        Transaction = new javax.swing.JLabel();
        AccountApproval = new javax.swing.JLabel();
        Settings = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        TransactionList = new javax.swing.JButton();
        TransactionDetails = new javax.swing.JButton();
        AdminActions = new javax.swing.JButton();
        TransactionSummary = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        ApproveButton = new javax.swing.JButton();
        RejectButton = new javax.swing.JButton();
        Note = new javax.swing.JTextField();
        TransactionFlag = new javax.swing.JCheckBox();
        LoanReqList1 = new javax.swing.JButton();
        SName = new javax.swing.JLabel();
        SId = new javax.swing.JLabel();
        RName = new javax.swing.JLabel();
        RId = new javax.swing.JLabel();
        Amount = new javax.swing.JLabel();
        TotalNotificationCount = new javax.swing.JLabel();
        Name1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("General Manager Dashboard");

        jLabel11.setText("Name");

        LogOutButton.setText("Log Out");
        LogOutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogOutButtonMouseClicked(evt);
            }
        });
        LogOutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogOutButtonActionPerformed(evt);
            }
        });

        Home.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Home.setText("Home");
        Home.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Home.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Home.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HomeMouseClicked(evt);
            }
        });

        UserManagement.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        UserManagement.setText("User Management");
        UserManagement.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        UserManagement.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UserManagementMouseClicked(evt);
            }
        });

        Transaction.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transaction.setForeground(new java.awt.Color(153, 173, 180));
        Transaction.setText("Transactions");
        Transaction.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Transaction.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionMouseClicked(evt);
            }
        });

        AccountApproval.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AccountApproval.setText("Account Approval");
        AccountApproval.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        AccountApproval.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AccountApprovalMouseClicked(evt);
            }
        });

        Settings.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Settings.setText("Settings");
        Settings.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Settings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SettingsMouseClicked(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(153, 173, 180));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        TransactionList.setText("Transaction Table");
        TransactionList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionListMouseClicked(evt);
            }
        });
        TransactionList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TransactionListActionPerformed(evt);
            }
        });

        TransactionDetails.setText("Transaction Details");
        TransactionDetails.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionDetailsMouseClicked(evt);
            }
        });
        TransactionDetails.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TransactionDetailsActionPerformed(evt);
            }
        });

        AdminActions.setBackground(new java.awt.Color(153, 173, 180));
        AdminActions.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        AdminActions.setText("Transaction Request List");

        TransactionSummary.setText("Transaction Stats & Summary");
        TransactionSummary.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionSummaryMouseClicked(evt);
            }
        });

        jLabel3.setText("Sender Name");

        jLabel4.setText("Receiver Name");

        jLabel6.setText("Transaction Amount");

        jLabel7.setText("Additional Note");

        jLabel8.setText("Sender ID");

        jLabel2.setText("Receiver ID");

        ApproveButton.setBackground(new java.awt.Color(51, 255, 51));
        ApproveButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ApproveButton.setText("Approve");
        ApproveButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ApproveButtonMouseClicked(evt);
            }
        });
        ApproveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ApproveButtonActionPerformed(evt);
            }
        });

        RejectButton.setBackground(new java.awt.Color(255, 51, 51));
        RejectButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        RejectButton.setText("Reject");
        RejectButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RejectButtonMouseClicked(evt);
            }
        });
        RejectButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RejectButtonActionPerformed(evt);
            }
        });

        TransactionFlag.setText("Mark as Suspicious Transaction");

        LoanReqList1.setText("Loan request List");
        LoanReqList1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LoanReqList1MouseClicked(evt);
            }
        });

        SName.setText(":");

        SId.setText(":");

        RName.setText(":");

        RId.setText(":");

        Amount.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Amount.setForeground(new java.awt.Color(255, 51, 51));
        Amount.setText(":");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(TransactionList, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20)
                .addComponent(TransactionDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LoanReqList1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AdminActions)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TransactionSummary)
                .addGap(267, 267, 267))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(ApproveButton)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel2)
                        .addComponent(jLabel8)
                        .addComponent(jLabel4)
                        .addComponent(jLabel3)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)))
                .addGap(91, 91, 91)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addComponent(RejectButton)
                        .addGap(42, 42, 42))
                    .addComponent(TransactionFlag)
                    .addComponent(Note, javax.swing.GroupLayout.PREFERRED_SIZE, 399, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SName)
                    .addComponent(SId)
                    .addComponent(RName)
                    .addComponent(RId)
                    .addComponent(Amount))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TransactionList)
                    .addComponent(TransactionDetails)
                    .addComponent(AdminActions)
                    .addComponent(TransactionSummary)
                    .addComponent(LoanReqList1))
                .addGap(42, 42, 42)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(SName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(SId))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(RName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(RId))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(Amount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(Note, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(TransactionFlag)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 85, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ApproveButton)
                    .addComponent(RejectButton))
                .addGap(33, 33, 33))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 810, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        TotalNotificationCount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TotalNotificationCount.setForeground(new java.awt.Color(255, 51, 51));
        TotalNotificationCount.setText(":");

        Name1.setText(":");

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(80, 80, 80)
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Name1))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(71, 71, 71)
                                .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)
                                .addComponent(UserManagement, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(33, 33, 33)
                                .addComponent(Transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(50, 50, 50)
                                .addComponent(AccountApproval, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(64, 64, 64)
                                .addComponent(Settings, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LogOutButton)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(235, 235, 235)
                        .addComponent(jLabel1))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(316, 316, 316)
                .addComponent(TotalNotificationCount)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(21, 21, 21)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Name1)
                    .addComponent(jLabel11))
                .addGap(9, 9, 9)
                .addComponent(TotalNotificationCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(UserManagement)
                    .addComponent(Transaction)
                    .addComponent(AccountApproval)
                    .addComponent(Settings)
                    .addComponent(Home))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LogOutButton)
                    .addComponent(jButton1))
                .addGap(8, 8, 8))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void LogOutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogOutButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonActionPerformed

    private void TransactionDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TransactionDetailsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionDetailsActionPerformed

    private void TransactionListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TransactionListActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionListActionPerformed

    private void RejectButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RejectButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RejectButtonActionPerformed

    private void ApproveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ApproveButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ApproveButtonActionPerformed

    private void TransactionSummaryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionSummaryMouseClicked
    new TransactionSummary(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_TransactionSummaryMouseClicked

    private void LoanReqList1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoanReqList1MouseClicked
    new TransactionLoanReqList(Con, userId,TransactionReq.this).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_LoanReqList1MouseClicked

    private void TransactionDetailsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionDetailsMouseClicked
    new TransactionDetails(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_TransactionDetailsMouseClicked

    private void TransactionListMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionListMouseClicked
    new GMTransactionsList(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_TransactionListMouseClicked

    private void SettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsMouseClicked
    new GMSettings(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_SettingsMouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
    new GMHome(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void TransactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionMouseClicked
new GMTransactionsList(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionMouseClicked

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        new TransactionReqList(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void RejectButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RejectButtonMouseClicked
    try {
        // Step 1: Set flag and update transaction status
        String updateTransactionQuery = "UPDATE transaction SET flag = ?, transaction_status = ?, transaction_approval = ? WHERE transaction_id = ?";
        PreparedStatement pstTransaction = Con.prepareStatement(updateTransactionQuery);

        String flagValue = TransactionFlag.isSelected() ? "Suspicious" : "Normal";

        pstTransaction.setString(1, flagValue);
        pstTransaction.setString(2, "Failed");
        pstTransaction.setString(3, "Rejected");
        pstTransaction.setString(4, clickedTransactionId); // Make sure this variable is set properly

        int rowsAffected = pstTransaction.executeUpdate();

        if (rowsAffected > 0) {
            // Step 2: Get user_id, transaction_date, transaction_time from transaction table
            String fetchDetailsQuery = "SELECT sender_id, transaction_date, transaction_time FROM transaction WHERE transaction_id = ?";
            PreparedStatement pstFetch = Con.prepareStatement(fetchDetailsQuery);
            pstFetch.setString(1, clickedTransactionId);
            ResultSet rs = pstFetch.executeQuery();

            if (rs.next()) {
                
                String fetchedUserId = getUserIdBytransactionId(Con, clickedTransactionId); // Fetch the user ID

if (fetchedUserId != null) {
    String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";

    try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
        pstmt.setString(1, fetchedUserId);
        pstmt.setString(2, "Your transaction request has been rejected.");

        int rowsInserted = pstmt.executeUpdate();
        System.out.println("Notification inserted for user: " + fetchedUserId);
    } catch (SQLException e) {
        e.printStackTrace();
    }
} else {
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
    System.out.println("No user found for loan ID: " + clickedTransactionId);
}
                
                String userId = rs.getString("sender_id");
                String transactionDate = rs.getString("transaction_date");
                String transactionTime = rs.getString("transaction_time");

                // Step 3: Delete matching request row
                String deleteRequestQuery = "DELETE FROM request WHERE user_id = ? AND request_date = ? AND request_time = ?";
                PreparedStatement pstDelete = Con.prepareStatement(deleteRequestQuery);
                pstDelete.setString(1, userId);
                pstDelete.setString(2, transactionDate);
                pstDelete.setString(3, transactionTime);
                pstDelete.executeUpdate();
                pstDelete.close();
            }

            rs.close();
            pstFetch.close();

            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
            JOptionPane.showMessageDialog(this, "Transaction rejected successfully.");
           
            
            

            // Step 4: Return to previous page
            if (previousPage != null) {
                previousPage.setVisible(true);
                this.dispose();
            }

        } else {
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
            JOptionPane.showMessageDialog(this, "Transaction rejection failed. Transaction not found.");

        }

        pstTransaction.close();

    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error rejecting transaction: " + e.getMessage());
        e.printStackTrace();
    }        // TODO add your handling code here:
    }//GEN-LAST:event_RejectButtonMouseClicked

    private void ApproveButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApproveButtonMouseClicked
        try {
        // Step 1: Set flag and update transaction status
        String updateTransactionQuery = "UPDATE transaction SET flag = ?, transaction_status = ?, transaction_approval = ? WHERE transaction_id = ?";
        PreparedStatement pstTransaction = Con.prepareStatement(updateTransactionQuery);

        // Check if the checkbox is selected to set 'Suspicious' or 'Normal'
        String flagValue = TransactionFlag.isSelected() ? "Suspicious" : "Normal";

        pstTransaction.setString(1, flagValue);
        pstTransaction.setString(2, "Success");
        pstTransaction.setString(3, "Approved");
        pstTransaction.setString(4, clickedTransactionId); // Set the transaction_id

        int rowsAffected = pstTransaction.executeUpdate();

        if (rowsAffected > 0) {
            // Step 2: Get sender_id, receiver_id, amount from transaction table
            String fetchTransactionDetailsQuery = "SELECT sender_id, receiver_id, amount FROM transaction WHERE transaction_id = ?";
            PreparedStatement pstFetchDetails = Con.prepareStatement(fetchTransactionDetailsQuery);
            pstFetchDetails.setString(1, clickedTransactionId);
            ResultSet rs = pstFetchDetails.executeQuery();

            if (rs.next()) {
                String senderId = rs.getString("sender_id");
                String receiverId = rs.getString("receiver_id");
                double amount = rs.getDouble("amount");

                // Step 3: Update sender's balance (subtract amount)
                String updateSenderBalanceQuery = "UPDATE users SET balance = balance - ? WHERE user_id = ?";
                PreparedStatement pstSender = Con.prepareStatement(updateSenderBalanceQuery);
                pstSender.setDouble(1, amount);
                pstSender.setString(2, senderId);
                pstSender.executeUpdate();

                // Step 4: Update receiver's balance (add amount)
                String updateReceiverBalanceQuery = "UPDATE users SET balance = balance + ? WHERE user_id = ?";
                PreparedStatement pstReceiver = Con.prepareStatement(updateReceiverBalanceQuery);
                pstReceiver.setDouble(1, amount);
                pstReceiver.setString(2, receiverId);
                pstReceiver.executeUpdate();

                pstSender.close();
                pstReceiver.close();
            }

            rs.close();
            pstFetchDetails.close();

            // Step 5: Delete matching request row
            String fetchDetailsQuery = "SELECT sender_id, transaction_date, transaction_time FROM transaction WHERE transaction_id = ?";
            PreparedStatement pstFetch = Con.prepareStatement(fetchDetailsQuery);
            pstFetch.setString(1, clickedTransactionId);
            ResultSet resultSet = pstFetch.executeQuery();

            if (resultSet.next()) {
                String userId = resultSet.getString("sender_id"); // assuming sender is the requester
                String transactionDate = resultSet.getString("transaction_date");
                String transactionTime = resultSet.getString("transaction_time");

                
                String fetchedUserId = getUserIdBytransactionId(Con, clickedTransactionId); // Fetch the user ID

if (fetchedUserId != null) {
    String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";

    try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
        pstmt.setString(1, fetchedUserId);
        pstmt.setString(2, "Your transaction request has been approved.");

        int rowsInserted = pstmt.executeUpdate();
        System.out.println("Notification inserted for user: " + fetchedUserId);
    } catch (SQLException e) {
        e.printStackTrace();
    }
} else {
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
    System.out.println("No user found for loan ID: " + clickedTransactionId);
}
                
                // Delete from request table
                String deleteRequestQuery = "DELETE FROM request WHERE user_id = ? AND request_date = ? AND request_time = ?";
                PreparedStatement pstDelete = Con.prepareStatement(deleteRequestQuery);
                pstDelete.setString(1, userId);
                pstDelete.setString(2, transactionDate);
                pstDelete.setString(3, transactionTime);
                pstDelete.executeUpdate();
                pstDelete.close();
            }

            resultSet.close();
            pstFetch.close();

          
            SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                  JOptionPane.showMessageDialog(this, "Transaction approved successfully.");
            
        
            // Step 6: Return to previous page
            if (previousPage != null) {
                previousPage.setVisible(true);
                this.dispose();
            }

        } else {
            
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Transaction approval failed. Transaction not found.");
        }

        pstTransaction.close();

    } catch (SQLException e) {
       
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(this, "Error approving transaction: " + e.getMessage());
        e.printStackTrace();
    }     // TODO add your handling code here:
    }//GEN-LAST:event_ApproveButtonMouseClicked

    private void UserManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserManagementMouseClicked
        new GMUserManagement(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_UserManagementMouseClicked

    private void AccountApprovalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountApprovalMouseClicked
        new GMAccountApproval(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_AccountApprovalMouseClicked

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
            java.util.logging.Logger.getLogger(TransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
            //    new TransactionAdminActionRequest().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AccountApproval;
    private javax.swing.JButton AdminActions;
    private javax.swing.JLabel Amount;
    private javax.swing.JButton ApproveButton;
    private javax.swing.JLabel Home;
    private javax.swing.JButton LoanReqList1;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JLabel Name1;
    private javax.swing.JTextField Note;
    private javax.swing.JLabel RId;
    private javax.swing.JLabel RName;
    private javax.swing.JButton RejectButton;
    private javax.swing.JLabel SId;
    private javax.swing.JLabel SName;
    private javax.swing.JLabel Settings;
    private javax.swing.JLabel TotalNotificationCount;
    private javax.swing.JLabel Transaction;
    private javax.swing.JButton TransactionDetails;
    private javax.swing.JCheckBox TransactionFlag;
    private javax.swing.JButton TransactionList;
    private javax.swing.JButton TransactionSummary;
    private javax.swing.JLabel UserManagement;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
