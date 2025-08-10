package com.bankingsystem.employee.Cashier;
import com.bankingsystem.auth.LoginPage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class Salary extends javax.swing.JFrame {
    private Connection Con;
    private String userId;
    private String clickedEmpId;

    /**
     * Creates new form Transaction
     */
    public Salary(Connection Con, String userId, String clickedEmpId) {
        this.Con = Con;
        this.userId = userId;
        this.clickedEmpId = clickedEmpId;
        initComponents();
        loadClickedEmployeeDetails(clickedEmpId);
    }
   
    

   private boolean isCashierSuspended(Connection con, String senderId) throws SQLException {
    PreparedStatement empCheck = con.prepareStatement("SELECT status FROM employees WHERE employee_id = ?");
    empCheck.setString(1, senderId);
    ResultSet empRs = empCheck.executeQuery();
    if (empRs.next() && "Suspended".equalsIgnoreCase(empRs.getString("status"))) {
        return true;
    }
    return false;
}


   private boolean hasSufficientAdminBalance(Connection con, String clickedEmpId, double amount) throws SQLException {
    PreparedStatement balanceCheck = con.prepareStatement("SELECT balance FROM admin WHERE user_id = ?");
    balanceCheck.setString(1, clickedEmpId);
    ResultSet balanceRs = balanceCheck.executeQuery();
    if (balanceRs.next()) {
        if (balanceRs.getDouble("balance") >= amount) {
            return true;
        }
    }
    return false;
}
        
        private void handleAdminWithdraw(Connection con, String clickedEmpId, double amount) throws SQLException {
    PreparedStatement withdrawStmt = con.prepareStatement("UPDATE admin SET balance = balance - ? WHERE user_id = ?");
    withdrawStmt.setDouble(1, amount);
    withdrawStmt.setString(2, clickedEmpId);
    withdrawStmt.executeUpdate();
}
   
        private boolean hasSufficientBalance(Connection con, String clickedEmpId, double amount) throws SQLException {
    PreparedStatement balanceCheck = con.prepareStatement("SELECT balance FROM employees WHERE employee_id = ?");
    balanceCheck.setString(1, clickedEmpId);
    ResultSet balanceRs = balanceCheck.executeQuery();
    if (balanceRs.next()) {
        if (balanceRs.getDouble("balance") >= amount) {
            return true;
        }
    }
    return false;
}
        
        private void handleWithdraw(Connection con, String clickedEmpId, double amount) throws SQLException {
    PreparedStatement withdrawStmt = con.prepareStatement("UPDATE employees SET balance = balance - ? WHERE employee_id = ?");
    withdrawStmt.setDouble(1, amount);
    withdrawStmt.setString(2, clickedEmpId);
    withdrawStmt.executeUpdate();
}

        
                private boolean isEmployeeValid(Connection con, String employeeId) throws SQLException {
            String query = "SELECT status FROM employees WHERE employee_id = ?";

            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, employeeId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String status = rs.getString("status");
                    if ("Regular".equalsIgnoreCase(status != null ? status.trim() : "")) {
                        return true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Employee status is not regular. Current status: " + status);
                        return false;
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Employee not found.");
                    return false;
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
                e.printStackTrace();
                return false;
            }
        }


        private void loadClickedEmployeeDetails(String clickedEmpId) {
    try {
        if(("admin".equals(clickedEmpId))){
            
            String query = "SELECT first_name, last_name, user_id, balance FROM admin WHERE user_id = ?";
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, clickedEmpId);
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
            String id = rs.getString("user_id");
            String balance = rs.getString("balance");

            // Assuming these are your UI fields:
            Name.setText(fullName);
            Id.setText(id);
            Designation.setText("General Manager");
            Balance.setText(balance);
            Status.setText("Regular");
            
            rs.close();
            pst.close();
        } else {
            JOptionPane.showMessageDialog(null, "Admin not found.");
        }
        
        }
        else{
                String query = "SELECT first_name, last_name, employee_id, designation, balance, status FROM employees WHERE employee_id = ?";
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, clickedEmpId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
            String id = rs.getString("employee_id");
            String designation = rs.getString("designation");
            String balance = rs.getString("balance");
            String status = rs.getString("status");

            // Assuming these are your UI fields:
            Name.setText(fullName);
            Id.setText(id);
            Designation.setText(designation);
            Balance.setText(balance);
            Status.setText(status);
            
            rs.close();
            pst.close();
        } else {
            JOptionPane.showMessageDialog(null, "Employee not found.");
        }}

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error retrieving employee data: " + e.getMessage());
        e.printStackTrace();
    }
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
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        Amount = new javax.swing.JTextField();
        WithdrawButton = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        Balance = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Status = new javax.swing.JLabel();
        Designation = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        Id = new javax.swing.JLabel();
        LogOutButton = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(153, 173, 180));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setText("Employee Name");

        jLabel5.setText("Employee Id");

        jLabel7.setText("Amount");

        jLabel8.setText("Designation");

        WithdrawButton.setText("Withdraw");
        WithdrawButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                WithdrawButtonMouseClicked(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(153, 173, 180));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setText("Salary");

        jButton2.setText("Transaction");
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });

        jLabel1.setText("Account Balance");

        Balance.setText(":");

        jLabel3.setText("Status");

        Status.setText(":");

        Designation.setText(":");

        Name.setText(":");

        Id.setText(":");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(279, 279, 279)
                        .addComponent(jButton2)
                        .addGap(56, 56, 56)
                        .addComponent(jButton3))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(203, 203, 203)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel2)
                            .addComponent(jLabel8)
                            .addComponent(jLabel1)
                            .addComponent(jLabel7)
                            .addComponent(jLabel3))
                        .addGap(60, 60, 60)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Status)
                            .addComponent(Balance)
                            .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Designation)
                            .addComponent(Name)
                            .addComponent(Id)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(361, 361, 361)
                        .addComponent(WithdrawButton)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addGap(68, 68, 68)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(Name))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Id))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(Designation))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(Balance))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(Status))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57)
                .addComponent(WithdrawButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        LogOutButton.setText("Log Out");
        LogOutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogOutButtonMouseClicked(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Cashier Dashboard");

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LogOutButton)
                .addGap(26, 26, 26))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(jLabel9)
                .addContainerGap(326, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LogOutButton)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1)
                        .addGap(14, 14, 14))))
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

    private void WithdrawButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_WithdrawButtonMouseClicked
    try {
    // Step 1: Get and validate amount input
    String amountStr = Amount.getText().trim();
    if (amountStr.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please fill all required fields.");
        return;
    }

    double transactionAmount;
    try {
        transactionAmount = Double.parseDouble(amountStr);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Invalid amount entered.");
        return;
    }

    // Step 2: Validate cashier account
    if (isCashierSuspended(Con, userId)) {
        JOptionPane.showMessageDialog(null, "This employee is suspended.");
        return;
    }
    
    if("admin".equals(clickedEmpId)){
        // Step 4: Check sufficient balance
        if (hasSufficientAdminBalance(Con, clickedEmpId, transactionAmount)) {
        // Step 5: Deduct balance
        handleAdminWithdraw(Con, clickedEmpId, transactionAmount);
        JOptionPane.showMessageDialog(null, "Withdrawal successful.");
        String deleteRequestSQL = "DELETE FROM request WHERE user_id = ? AND request_type = 'Salary'";
        try (PreparedStatement deleteStmt = Con.prepareStatement(deleteRequestSQL)) {
            deleteStmt.setString(1, clickedEmpId);
            deleteStmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Failed to delete request: " + e.getMessage());
            e.printStackTrace();
        }
    } else {
        JOptionPane.showMessageDialog(null, "Insufficient balance.");
    }
        
    }
    
    else
    {// Step 3: Validate recipient account (clickedEmpId)
    if (!isEmployeeValid(Con, clickedEmpId)) {
        JOptionPane.showMessageDialog(null, "Recipient employee account is not valid.");
        return;
    }

    // Step 4: Check sufficient balance
    if (hasSufficientBalance(Con, clickedEmpId, transactionAmount)) {
        // Step 5: Deduct balance
        handleWithdraw(Con, clickedEmpId, transactionAmount);
        JOptionPane.showMessageDialog(null, "Withdrawal successful.");
        String deleteRequestSQL = "DELETE FROM request WHERE user_id = ? AND request_type = 'Salary'";
        try (PreparedStatement deleteStmt = Con.prepareStatement(deleteRequestSQL)) {
            deleteStmt.setString(1, clickedEmpId);
            deleteStmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Failed to delete request: " + e.getMessage());
            e.printStackTrace();
        }
    } else {
        JOptionPane.showMessageDialog(null, "Insufficient balance.");
    }}

} catch (SQLException e) {
    JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    e.printStackTrace();
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Unexpected Error: " + e.getMessage());
    e.printStackTrace();
}

  // TODO add your handling code here:
    }//GEN-LAST:event_WithdrawButtonMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
    new LoginPage().setVisible(true);
        this.dispose();            // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
    new Transaction(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2MouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
    new SalaryTable(Con, userId).setVisible(true);
        this.dispose();             // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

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
            java.util.logging.Logger.getLogger(Salary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Salary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Salary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Salary.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new Transaction(Con, userId).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Amount;
    private javax.swing.JLabel Balance;
    private javax.swing.JLabel Designation;
    private javax.swing.JLabel Id;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JLabel Name;
    private javax.swing.JLabel Status;
    private javax.swing.JButton WithdrawButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
