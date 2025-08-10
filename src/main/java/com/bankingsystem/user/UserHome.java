package com.bankingsystem.user;

import com.bankingsystem.auth.LoginPage;
import javax.swing.*;
import java.sql.*;
import java.sql.Connection;

public class UserHome extends javax.swing.JFrame {

    private Connection Con;
    private String userId;

    public UserHome(Connection con, String userId) {
        this.Con = con;            
        this.userId = userId;      

        initComponents();         
        loadUserDetails(userId);
        loadAccountStats(userId);
    }

    private void loadUserDetails(String userId) {
        try {
PreparedStatement pst = Con.prepareStatement("SELECT first_name,"
                    + " last_name FROM users WHERE user_id = ?");
            pst.setString(1, userId);
            ResultSet rs = pst.executeQuery();

if (rs.next()) {
String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
Name.setText(fullName);  
} else {
System.out.println("No user found for ID: " + userId);
}
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        private void loadAccountStats(String userId) {
try {
    String userQuery = "SELECT status, balance FROM users WHERE user_id = ?";
    PreparedStatement pst1 = Con.prepareStatement(userQuery);
    pst1.setString(1, userId);
    ResultSet rs1 = pst1.executeQuery();

        if (rs1.next()) {
            String status = rs1.getString("status");
            double balance = rs1.getDouble("balance");

            Status.setText(status); 
            CurrentBalance.setText(String.format("%.2f", balance)); 
        } else {
            System.out.println("No user found for ID: " + userId);
        }

        rs1.close();
        pst1.close();

        String endorseQuery = "SELECT remaining_endorsement_balance " +
                      "FROM endorsement " +
                      "WHERE user_id = ? " +
                      "ORDER BY endorsement_date DESC, endorsement_time DESC " +
                      "LIMIT 1";

PreparedStatement pst2 = Con.prepareStatement(endorseQuery);
pst2.setString(1, userId);
ResultSet rs2 = pst2.executeQuery();

if (rs2.next()) {
    double remainingEndorsement = rs2.getDouble("remaining_endorsement_balance");
    RemainingEndorsementBalance.setText(String.format("%.2f", remainingEndorsement));
} else {
    RemainingEndorsementBalance.setText("N/A");
}

rs2.close();
pst2.close();

String checkbookQuery = "SELECT remaining_checkbook_pages FROM card_checkbook WHERE user_id = ?";
PreparedStatement pst3 = Con.prepareStatement(checkbookQuery);
        pst3.setString(1, userId);
        ResultSet rs3 = pst3.executeQuery();

        if (rs3.next()) {
            int remainingPages = rs3.getInt("remaining_checkbook_pages");
            RemainingCheckbookPages.setText(String.valueOf(remainingPages));
        } else {
            RemainingCheckbookPages.setText("N/A");
        }

        rs3.close();
        pst3.close();

        String loanQuery = "SELECT due_loan FROM loan WHERE user_id = ?";
        PreparedStatement pst4 = Con.prepareStatement(loanQuery);
        pst4.setString(1, userId);
        ResultSet rs4 = pst4.executeQuery();

        if (rs4.next()) {
            double dueLoan = rs4.getDouble("due_loan");
            DueAmount.setText(String.format("%.2f", dueLoan));
        } else {
            DueAmount.setText("0.00");
        }

        rs4.close();
        pst4.close();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading user stats: " + e.getMessage());
    }
}

public UserHome() {
        initComponents();
                
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        RemainingEndorsementBalance = new javax.swing.JLabel();
        CurrentBalance = new javax.swing.JLabel();
        Status = new javax.swing.JLabel();
        RemainingCheckbookPages = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        Loan = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        DueLoanList = new javax.swing.JButton();
        DueAmount = new javax.swing.JLabel();
        FeedbackButton = new javax.swing.JButton();
        LogoutButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        Home = new javax.swing.JButton();
        Notification = new javax.swing.JLabel();
        Transactions = new javax.swing.JLabel();
        PasswordChange = new javax.swing.JLabel();
        Transactions1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(153, 173, 180));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("Account Status");

        jLabel4.setText("Current balance");

        jLabel5.setText("Remaining Endorsement Balance");

        jLabel6.setText("Remaining Checkbook Pages");

        RemainingEndorsementBalance.setText(":");

        CurrentBalance.setText(":");

        Status.setText(":");

        RemainingCheckbookPages.setText(":");

        jLabel7.setText("Request or Loan");

        Loan.setText("Proceed");
        Loan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LoanMouseClicked(evt);
            }
        });

        jLabel8.setText("Due Loan List");

        jLabel9.setText("Due Loan Amount");

        DueLoanList.setText("View");
        DueLoanList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DueLoanListMouseClicked(evt);
            }
        });

        DueAmount.setText(":");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(96, 96, 96)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Status)
                            .addComponent(CurrentBalance)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(26, 26, 26))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(RemainingCheckbookPages)
                            .addComponent(RemainingEndorsementBalance))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(30, 30, 30)
                        .addComponent(Loan))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(DueLoanList)
                            .addComponent(DueAmount))))
                .addGap(156, 156, 156))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(Status))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(CurrentBalance))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(RemainingEndorsementBalance)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel7)
                            .addComponent(Loan))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(DueLoanList))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(DueAmount))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RemainingCheckbookPages)
                    .addComponent(jLabel6))
                .addContainerGap(76, Short.MAX_VALUE))
        );

        FeedbackButton.setText("Feedback");
        FeedbackButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                FeedbackButtonMouseClicked(evt);
            }
        });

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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(FeedbackButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LogoutButton)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FeedbackButton)
                    .addComponent(LogoutButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("User Dashboard");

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

        Notification.setBackground(new java.awt.Color(255, 255, 255));
        Notification.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Notification.setText("Notifications");
        Notification.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Notification.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NotificationMouseClicked(evt);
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

        PasswordChange.setBackground(new java.awt.Color(255, 255, 255));
        PasswordChange.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PasswordChange.setText("Password Reset");
        PasswordChange.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        PasswordChange.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PasswordChangeMouseClicked(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                        .addGap(54, 54, 54)
                        .addComponent(Notification)
                        .addGap(68, 68, 68)
                        .addComponent(Transactions)
                        .addGap(70, 70, 70)
                        .addComponent(Transactions1)
                        .addGap(53, 53, 53)
                        .addComponent(PasswordChange))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(310, 310, 310)
                        .addComponent(jLabel1)))
                .addContainerGap(122, Short.MAX_VALUE))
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
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Home)
                    .addComponent(Notification)
                    .addComponent(PasswordChange)
                    .addComponent(Transactions)
                    .addComponent(Transactions1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
    new UserHome(Con, userId).setVisible(true);
        this.dispose();            // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void NotificationMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NotificationMouseClicked
       new UserNotification(Con, userId).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_NotificationMouseClicked

    private void LogoutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogoutButtonMouseClicked
    new LoginPage().setVisible(true);
    this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_LogoutButtonMouseClicked

    private void TransactionsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionsMouseClicked
    new UserTransactionHistory(Con, userId).setVisible(true); 
    this.dispose();
    }//GEN-LAST:event_TransactionsMouseClicked

    private void PasswordChangeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordChangeMouseClicked
     new UserPasswordChange(Con, userId).setVisible(true);
     this.dispose();    
    }//GEN-LAST:event_PasswordChangeMouseClicked

    private void Transactions1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Transactions1MouseClicked
    new UserProfile(Con, userId).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_Transactions1MouseClicked

    private void FeedbackButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_FeedbackButtonMouseClicked
    new Feedback(Con, userId).setVisible(true); 
    this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_FeedbackButtonMouseClicked

    private void LoanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoanMouseClicked
    new LoanReq(Con, userId).setVisible(true); 
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LoanMouseClicked

    private void DueLoanListMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DueLoanListMouseClicked
        new UserDueLoanList(Con, userId).setVisible(true); 
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_DueLoanListMouseClicked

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
            java.util.logging.Logger.getLogger(UserHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                new UserHome().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel CurrentBalance;
    private javax.swing.JLabel DueAmount;
    private javax.swing.JButton DueLoanList;
    private javax.swing.JButton FeedbackButton;
    private javax.swing.JButton Home;
    private javax.swing.JButton Loan;
    private javax.swing.JButton LogoutButton;
    private javax.swing.JLabel Name;
    private javax.swing.JLabel Notification;
    private javax.swing.JLabel PasswordChange;
    private javax.swing.JLabel RemainingCheckbookPages;
    private javax.swing.JLabel RemainingEndorsementBalance;
    private javax.swing.JLabel Status;
    private javax.swing.JLabel Transactions;
    private javax.swing.JLabel Transactions1;
    private javax.swing.JLabel jLabel1;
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
