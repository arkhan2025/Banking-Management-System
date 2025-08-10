/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bankingsystem.GeneralManager;

import com.bankingsystem.auth.LoginPage;
import java.awt.print.PrinterException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author User
 */
public class GMTransactionsList extends javax.swing.JFrame {

    private Connection Con;
    private String userId;

    /**
     * Creates new form AdminDashboard
     */
    public GMTransactionsList(Connection con, String userId) {
    this.Con = con;
    this.userId = userId;
 
    initComponents();
    loadTransactionList();
    loadAdminName(userId);
    loadUserId();
    loadTotalNotificationCount();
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
            Name.setText(rs.getString("Name"));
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

private void loadTransactionList() {
        DefaultTableModel model = (DefaultTableModel) TransactionListTable.getModel();
    model.setRowCount(0);

    try {
        String query = "SELECT transaction_date, transaction_time, sender_name, amount, transaction_status, flag " +
                       "FROM transaction ORDER BY transaction_date DESC, transaction_time DESC";
        PreparedStatement pst = Con.prepareStatement(query);
        ResultSet rs = pst.executeQuery();

        int slNo = 1;
        while (rs.next()) {
            
            String dateTime = rs.getString("transaction_date") + " " + rs.getString("transaction_time");
            String senderName = rs.getString("sender_name");
            double amount = rs.getDouble("amount");
            String status = rs.getString("transaction_status");
            String flag = rs.getString("flag");

            model.addRow(new Object[]{slNo++, dateTime, senderName, amount, status, flag});

        }
        rs.close();
        pst.close();

    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(this, "Error loading transaction list: " + e.getMessage());
        e.printStackTrace();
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
        AdminAction = new javax.swing.JButton();
        TransactionSummary = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TransactionListTable = new javax.swing.JTable();
        LoanReqList = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        Name = new javax.swing.JLabel();
        TotalNotificationCount = new javax.swing.JLabel();
        Print = new javax.swing.JButton();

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
        UserManagement.setText("Management");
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

        TransactionList.setBackground(new java.awt.Color(153, 173, 180));
        TransactionList.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TransactionList.setText("List");

        TransactionDetails.setText("Details");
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

        AdminAction.setText("Transaction Request List");
        AdminAction.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AdminActionMouseClicked(evt);
            }
        });

        TransactionSummary.setText("Summary");
        TransactionSummary.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionSummaryMouseClicked(evt);
            }
        });

        TransactionListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Sl No.", "Date & Time", "Name", "Amount", "Status", "Flag"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TransactionListTable);

        LoanReqList.setText("Loan request List");
        LoanReqList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LoanReqListMouseClicked(evt);
            }
        });
        LoanReqList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoanReqListActionPerformed(evt);
            }
        });

        jButton3.setText("Transactor Finder");
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 808, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(TransactionList)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TransactionDetails)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LoanReqList)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AdminAction, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TransactionSummary)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addGap(66, 66, 66))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TransactionList)
                    .addComponent(TransactionDetails)
                    .addComponent(AdminAction)
                    .addComponent(TransactionSummary)
                    .addComponent(LoanReqList)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        Name.setText(":");

        TotalNotificationCount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TotalNotificationCount.setForeground(new java.awt.Color(255, 51, 51));
        TotalNotificationCount.setText(":");

        Print.setBackground(new java.awt.Color(204, 204, 204));
        Print.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Print.setText("Print");
        Print.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PrintMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(Print)
                        .addGap(301, 301, 301)
                        .addComponent(LogOutButton))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(80, 80, 80)
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Name)
                                .addGap(244, 244, 244)
                                .addComponent(TotalNotificationCount))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(71, 71, 71)
                                .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(UserManagement)
                                .addGap(73, 73, 73)
                                .addComponent(Transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(64, 64, 64)
                                .addComponent(AccountApproval, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(52, 52, 52)
                                .addComponent(Settings, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 64, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Name)
                    .addComponent(jLabel11)
                    .addComponent(TotalNotificationCount))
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
                    .addComponent(Print))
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

    private void LoanReqListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoanReqListActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LoanReqListActionPerformed

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
    new GMHome(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void UserManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserManagementMouseClicked
    new GMUserManagement(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_UserManagementMouseClicked

    private void AccountApprovalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountApprovalMouseClicked
    new GMAccountApproval(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_AccountApprovalMouseClicked

    private void SettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsMouseClicked
    new GMSettings(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_SettingsMouseClicked

    private void TransactionSummaryMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionSummaryMouseClicked
    new TransactionSummary(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionSummaryMouseClicked

    private void AdminActionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AdminActionMouseClicked
    new TransactionReqList(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_AdminActionMouseClicked

    private void LoanReqListMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoanReqListMouseClicked
    new TransactionLoanReqList(Con, userId, GMTransactionsList.this).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LoanReqListMouseClicked

    private void TransactionDetailsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionDetailsMouseClicked
    new TransactionDetails(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionDetailsMouseClicked

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void jButton3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseClicked
    new TransactorFinder(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3MouseClicked

    private void PrintMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintMouseClicked
    try {
        MessageFormat header = new MessageFormat("Transaction List Table");
        MessageFormat footer = new MessageFormat("Page {0}");

        boolean complete = TransactionListTable.print(
            JTable.PrintMode.FIT_WIDTH, header, footer);

        if (complete) {
            JOptionPane.showMessageDialog(null, "Printing Complete", "Print", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Printing Cancelled", "Print", JOptionPane.WARNING_MESSAGE);
        }
    } catch (PrinterException pe) {
        JOptionPane.showMessageDialog(null, "Printing Failed: " + pe.getMessage(), "Print Error", JOptionPane.ERROR_MESSAGE);
        pe.printStackTrace();
    }        // TODO add your handling code here:
    }//GEN-LAST:event_PrintMouseClicked

    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AccountApproval;
    private javax.swing.JButton AdminAction;
    private javax.swing.JLabel Home;
    private javax.swing.JButton LoanReqList;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JLabel Name;
    private javax.swing.JButton Print;
    private javax.swing.JLabel Settings;
    private javax.swing.JLabel TotalNotificationCount;
    private javax.swing.JLabel Transaction;
    private javax.swing.JButton TransactionDetails;
    private javax.swing.JButton TransactionList;
    private javax.swing.JTable TransactionListTable;
    private javax.swing.JButton TransactionSummary;
    private javax.swing.JLabel UserManagement;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
