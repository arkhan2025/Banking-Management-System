/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bankingsystem.employee.Auditor;

import com.bankingsystem.auth.LoginPage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
/**
 *
 * @author User
 */
public class AuditorTransactionReq extends javax.swing.JFrame {

    private Connection Con;
    private String userId;
    private JFrame previousPage;
    private String clickedTransactionId;

    /**
     * Creates new form AdminDashboard
     */
    public AuditorTransactionReq(Connection con, String userId, String clickedTransactionId) {
        this.userId = userId;
        this.Con = con;
        this.previousPage = previousPage;
        this.clickedTransactionId = clickedTransactionId;
        
        initComponents();
        loadEmployeeDetails(userId);
        loadUserId();
        loadTransactionInfo(clickedTransactionId);
    }
    
        private void loadEmployeeDetails(String userId) {
    try {
        
        PreparedStatement pst = Con.prepareStatement("SELECT first_name, last_name FROM employees WHERE employee_id = ?");
        pst.setString(1, userId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
            Name.setText(fullName); // 👈 Make sure this matches your JLabel name
        } else {
            System.out.println("No user found for ID: " + userId);
        }
    } catch (Exception e) {
        e.printStackTrace();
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
        Transaction = new javax.swing.JLabel();
        PasswordChange = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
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
        SName = new javax.swing.JLabel();
        SId = new javax.swing.JLabel();
        RName = new javax.swing.JLabel();
        RId = new javax.swing.JLabel();
        Amount = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        Transactions1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Auditor Dashboard");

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

        Transaction.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transaction.setForeground(new java.awt.Color(153, 173, 180));
        Transaction.setText("Transactions");
        Transaction.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Transaction.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionMouseClicked(evt);
            }
        });

        PasswordChange.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PasswordChange.setText("Password Reset");
        PasswordChange.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        PasswordChange.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PasswordChangeMouseClicked(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(153, 173, 180));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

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

        SName.setText(":");

        SId.setText(":");

        RName.setText(":");

        RId.setText(":");

        Amount.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Amount.setForeground(new java.awt.Color(255, 51, 51));
        Amount.setText(":");

        jLabel5.setText("Transaction Request");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(346, 346, 346))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(ApproveButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(RejectButton)
                .addGap(177, 177, 177))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(101, 101, 101)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel8)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addGap(91, 91, 91)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TransactionFlag)
                    .addComponent(SName)
                    .addComponent(SId)
                    .addComponent(RName)
                    .addComponent(RId)
                    .addComponent(Amount)
                    .addComponent(Note, javax.swing.GroupLayout.PREFERRED_SIZE, 399, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(111, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel5)
                .addGap(31, 31, 31)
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
                .addGap(18, 18, 18)
                .addComponent(TransactionFlag)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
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

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        Transactions1.setBackground(new java.awt.Color(255, 255, 255));
        Transactions1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transactions1.setText("Profile");
        Transactions1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Transactions1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Transactions1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LogOutButton))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(80, 80, 80)
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Name))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(71, 71, 71)
                                .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(104, 104, 104)
                                .addComponent(Transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(316, 316, 316)
                                .addComponent(PasswordChange)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(281, 281, 281)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Transactions1)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Name)
                    .addComponent(jLabel11))
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Transaction)
                    .addComponent(PasswordChange)
                    .addComponent(Home)
                    .addComponent(Transactions1))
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

    private void RejectButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RejectButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_RejectButtonActionPerformed

    private void ApproveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ApproveButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ApproveButtonActionPerformed

    private void PasswordChangeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordChangeMouseClicked
    new AuditorPasswordChange(Con, userId).setVisible(true);
     this.dispose();     // TODO add your handling code here:
    }//GEN-LAST:event_PasswordChangeMouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
    new AuditorHome(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void TransactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionMouseClicked
new AuditorTransactionReqList(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_TransactionMouseClicked

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        new AuditorTransactionReqList(Con, userId).setVisible(true);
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
                String userId = rs.getString("user_id");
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

            JOptionPane.showMessageDialog(this, "Transaction rejected successfully.");
            
            String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, fetchedUserId);
            pstmt.setString(2, "Your transaction request has been rejected.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }

            // Step 4: Return to previous page
            if (previousPage != null) {
                previousPage.setVisible(true);
                this.dispose();
            }

        } else {
            JOptionPane.showMessageDialog(this, "Transaction rejection failed. Transaction not found.");
        }

        pstTransaction.close();

    } catch (SQLException e) {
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

            JOptionPane.showMessageDialog(this, "Transaction approved successfully.");
            
            String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, fetchedUserId);
            pstmt.setString(2, "Your transaction request has been accepted.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }

            // Step 6: Return to previous page
            if (previousPage != null) {
                previousPage.setVisible(true);
                this.dispose();
            }

        } else {
            JOptionPane.showMessageDialog(this, "Transaction approval failed. Transaction not found.");
        }

        pstTransaction.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error approving transaction: " + e.getMessage());
        e.printStackTrace();
    }     // TODO add your handling code here:
    }//GEN-LAST:event_ApproveButtonMouseClicked

    private void Transactions1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Transactions1MouseClicked
        new AuditorProfile(Con, userId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Transactions1MouseClicked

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
            java.util.logging.Logger.getLogger(AuditorTransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AuditorTransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AuditorTransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AuditorTransactionReq.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JLabel Amount;
    private javax.swing.JButton ApproveButton;
    private javax.swing.JLabel Home;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JLabel Name;
    private javax.swing.JTextField Note;
    private javax.swing.JLabel PasswordChange;
    private javax.swing.JLabel RId;
    private javax.swing.JLabel RName;
    private javax.swing.JButton RejectButton;
    private javax.swing.JLabel SId;
    private javax.swing.JLabel SName;
    private javax.swing.JLabel Transaction;
    private javax.swing.JCheckBox TransactionFlag;
    private javax.swing.JLabel Transactions1;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
