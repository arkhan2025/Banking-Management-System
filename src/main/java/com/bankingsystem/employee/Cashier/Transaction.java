package com.bankingsystem.employee.Cashier;
import com.bankingsystem.auth.LoginPage;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import javax.swing.JOptionPane;

public class Transaction extends javax.swing.JFrame {
    private Connection Con;
    private String userId;

    public Transaction(Connection Con, String userId) {
        this.Con = Con;
        this.userId = userId;
        initComponents();
    }
    public static String generateTransactionId(String senderId) {
    String prefix = "TX";
    String date = new SimpleDateFormat("ddMMyyyy").format(new Date());
    String time = new SimpleDateFormat("HHmmss").format(new Date());
    int random = (int) (Math.random() * 9000) + 1000; 
    return prefix + date + time + random;
}
    public static String generateRequestId(String userId) {
    String prefix = "RQ";
    String time = new SimpleDateFormat("HHmmss").format(new Date());
    String last4 = userId.length() >= 4 ? userId.substring(userId.length() - 4) : userId;
    String hex = String.format("%04X", (int) (Math.random() * 0x10000));
    return prefix + time + last4 + hex;
}
   private boolean isEmployeeSuspended(Connection con, String senderId) throws SQLException {
    PreparedStatement empCheck = con.prepareStatement("SELECT status FROM employees WHERE employee_id = ?");
    empCheck.setString(1, senderId);
    ResultSet empRs = empCheck.executeQuery();
    if (empRs.next() && "Suspended".equalsIgnoreCase(empRs.getString("status"))) {
        return true;
    }
    return false;
}
    private boolean isCheckbookPageValid(Connection con, String checkbookPageNumber) throws SQLException {
    PreparedStatement checkbookCheck = con.prepareStatement("SELECT pages, used_pages FROM card_checkbook WHERE checkbook_number = ?");
    checkbookCheck.setString(1, checkbookPageNumber);
    ResultSet checkbookRs = checkbookCheck.executeQuery();
    if (checkbookRs.next()) {
        if (checkbookRs.getString("pages").contains(checkbookPageNumber) &&
            !checkbookRs.getString("used_pages").contains(checkbookPageNumber)) {
            return true;
        }
    }
    return false;
}

private boolean isCheckbookPageValid(Connection con, String senderId, String checkbookPageNumber) {
    String query = "SELECT pages, used_pages FROM card_checkbook WHERE user_id = ?";

    try (PreparedStatement stmt = con.prepareStatement(query)) {
        stmt.setString(1, senderId);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String pages = rs.getString("pages");
                String usedPages = rs.getString("used_pages");
                String pageToCheck = checkbookPageNumber.trim();

                // 1. Check if page is already used
                if (usedPages != null && !usedPages.isBlank()) {
                    for (String used : usedPages.split(",")) {
                        if (pageToCheck.equalsIgnoreCase(used.trim())) {
                            return false; // Already used
                        }
                    }
                }

                // 2. Check if page exists in pages
                if (pages != null && !pages.isBlank()) {
                    for (String page : pages.split(",")) {
                        if (pageToCheck.equalsIgnoreCase(page.trim())) {
                            return true; // Found and not used
                        }
                    }
                }

                // Page not found in valid pages
                return false;
            } else {
                return false; // No checkbook for this user
            }
        }
    } catch (SQLException e) {
        System.err.println("SQL Error checking checkbook page validity: " + e.getMessage());
        return false;
    }
}

    private boolean updateCheckbookPageUsage(Connection con, String senderId, String checkbookPageNumber) {
    String updateQuery =
        "UPDATE card_checkbook " +
        "SET used_pages = CASE " +
        "WHEN used_pages IS NULL OR used_pages = '' THEN ? " +
        "ELSE CONCAT(used_pages, ',', ?) END, " +
        "remaining_checkbook_pages = remaining_checkbook_pages - 1 " +
        "WHERE user_id = ?";

    try (PreparedStatement stmt = con.prepareStatement(updateQuery)) {
        stmt.setString(1, checkbookPageNumber); // when used_pages is null or ''
        stmt.setString(2, checkbookPageNumber); // to append
        stmt.setString(3, senderId);

        int rows = stmt.executeUpdate();
        return rows > 0;
    } catch (SQLException e) {
        System.err.println("SQL Error updating checkbook page usage: " + e.getMessage());
        return false;
    }
}



        private boolean hasSufficientBalance(Connection con, String senderId, double amount) throws SQLException {
    PreparedStatement balanceCheck = con.prepareStatement("SELECT balance FROM users WHERE user_id = ?");
    balanceCheck.setString(1, senderId);
    ResultSet balanceRs = balanceCheck.executeQuery();
    if (balanceRs.next()) {
        if (balanceRs.getDouble("balance") >= amount) {
            return true;
        }
    }
    return false;
}
        private void handleDeposit(Connection con, String senderId, double amount) throws SQLException {
    PreparedStatement depositStmt = con.prepareStatement("UPDATE users SET balance = balance + ? WHERE user_id = ?");
    depositStmt.setDouble(1, amount);
    depositStmt.setString(2, senderId);
    depositStmt.executeUpdate();
}
        private void handleWithdraw(Connection con, String senderId, double amount) throws SQLException {
    PreparedStatement withdrawStmt = con.prepareStatement("UPDATE users SET balance = balance - ? WHERE user_id = ?");
    withdrawStmt.setDouble(1, amount);
    withdrawStmt.setString(2, senderId);
    withdrawStmt.executeUpdate();
}

        private void handleTransfer(Connection con, String senderId, String receiverId, double amount) throws SQLException {
    // Decrease sender's balance
    PreparedStatement updateSenderBalance = con.prepareStatement("UPDATE users SET balance = balance - ? WHERE user_id = ?");
    updateSenderBalance.setDouble(1, amount);
    updateSenderBalance.setString(2, senderId);
    updateSenderBalance.executeUpdate();

    // Increase receiver's balance
    PreparedStatement updateReceiverBalance = con.prepareStatement("UPDATE users SET balance = balance + ? WHERE user_id = ?");
    updateReceiverBalance.setDouble(1, amount);
    updateReceiverBalance.setString(2, receiverId);
    updateReceiverBalance.executeUpdate();
}
        private boolean isSenderValid(Connection con, String sendrId) throws SQLException {
       System.out.println("User ID being checked: " + sendrId);
    String query = "SELECT status FROM users WHERE user_id = ?";
    try (PreparedStatement ps = con.prepareStatement(query)) {
        ps.setString(1, sendrId);  // Bind the userId
        ResultSet rs = ps.executeQuery();

        // If result is found
        if (rs.next()) {
            String status = rs.getString("status");  // Get the status of the user
            System.out.println("Retrieved status for user " + sendrId + ": " + status);  // Debugging log

            if (status != null) {
                // Trim spaces and compare case-insensitively
                String statusTrimmed = status.trim();
                if (statusTrimmed.equalsIgnoreCase("Accepted") || statusTrimmed.equalsIgnoreCase("Reactivated")) {
                    return true;  // Account is valid for transaction
                } else {
                    // Return false if the account status is neither "Accepted" nor "Reactivated"
                    JOptionPane.showMessageDialog(null, "Sender account not valid or suspended. Current status: " + statusTrimmed);
                    return false;  // Prevent further checks and terminate process
                }
            } else {
                JOptionPane.showMessageDialog(null, "Sender account status is null or not found.");
                return false;  // Handle the case where status is null
            }
        } else {
            JOptionPane.showMessageDialog(null, "Sender account not valid.");
            return false;  // If no matching user is found
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        e.printStackTrace();
        return false;  // Return false on database error
    }
}


private void insertTransactionReq(Connection con, String transactionId, java.sql.Date date, java.sql.Time time, double amount,
                               String senderName, String senderId, String receiverName, String receiverId,
                               String transactionType, String checkbookPageNumber) throws SQLException {

    PreparedStatement insertTransaction = con.prepareStatement(
        "INSERT INTO transaction (transaction_id, transaction_date, transaction_time, amount, sender_name, sender_id, receiver_name, receiver_id, transaction_type, medium, medium_number, transaction_approval, transaction_status, flag) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
    );

    insertTransaction.setString(1, transactionId);
    insertTransaction.setDate(2, date);
    insertTransaction.setTime(3, time);
    insertTransaction.setDouble(4, amount);
    insertTransaction.setString(5, senderName);
    insertTransaction.setString(6, senderId);
    insertTransaction.setString(7, receiverName);
    insertTransaction.setString(8, receiverId);
    insertTransaction.setString(9, transactionType);
    insertTransaction.setString(10, "Checkbook");              // medium
    insertTransaction.setString(11, checkbookPageNumber);      // medium_number
    insertTransaction.setString(12, "Pending");                // transaction_approval
    insertTransaction.setString(13, "Processing");             // transaction_status
    insertTransaction.setString(14, "Normal");                 // flag

    insertTransaction.executeUpdate();
}



private void insertTransaction(Connection con, String transactionId, java.sql.Date date, java.sql.Time time, double amount,
                               String senderName, String senderId, String receiverName, String receiverId, String transactionType, String pageNumber) throws SQLException {
    PreparedStatement insertTransaction = con.prepareStatement(
    "INSERT INTO transaction (transaction_id, transaction_date, transaction_time, amount, sender_name, sender_id, receiver_name, receiver_id, transaction_type, medium, medium_number, transaction_approval, transaction_status, flag) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
);

    insertTransaction.setString(1, transactionId);
    insertTransaction.setDate(2, date);
    insertTransaction.setTime(3, time);
    insertTransaction.setDouble(4, amount);
    insertTransaction.setString(5, senderName);
    insertTransaction.setString(6, senderId);
    insertTransaction.setString(7, receiverName);
    insertTransaction.setString(8, receiverId);
    insertTransaction.setString(9, transactionType);
    insertTransaction.setString(10, "Checkbook"); // medium is fixed
    insertTransaction.setString(11, pageNumber);
    insertTransaction.setString(12, "Complete");                // transaction_approval
    insertTransaction.setString(13, "Success");             // transaction_status
    insertTransaction.setString(14, "Normal");                 // flag
    insertTransaction.executeUpdate();
}




     private void insertRequest(Connection con, String requestId,
             String senderId, String note) throws SQLException {
    PreparedStatement insertRequest = con.prepareStatement("INSERT INTO request (request_id, request_type, additional_note, request_date, request_time, user_id) VALUES (?, ?, ?, ?, ?, ?)");
    insertRequest.setString(1, requestId);
    insertRequest.setString(2, "transaction");
    insertRequest.setString(3, note.isEmpty() ? null : note);
    insertRequest.setDate(4, new java.sql.Date(System.currentTimeMillis()));
    insertRequest.setTime(5, new java.sql.Time(System.currentTimeMillis()));
    insertRequest.setString(6, senderId);
    insertRequest.executeUpdate();
}

 private String generateTransactionId(String senderUsername, String senderId) {
    // Get current time in HHMMSS format
    LocalTime now = LocalTime.now();
    String timePart = now.format(DateTimeFormatter.ofPattern("HHmmss"));

    // Get last letter of sender's username
    String lastLetter = senderUsername.substring(senderUsername.length() - 1).toUpperCase();

    // Get last 4 digits of sender ID
    String last4Digits = senderId.length() >= 4 ? senderId.substring(senderId.length() - 4) : String.format("%04d", 0);

    // Generate 4-digit hexadecimal number
    String randomHex = String.format("%04X", (int) (Math.random() * 0xFFFF));

    // Combine all parts
    return "TX" + timePart + lastLetter + last4Digits + randomHex;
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
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        CheckbookPageNo = new javax.swing.JTextField();
        Amount = new javax.swing.JTextField();
        TransactionType = new javax.swing.JComboBox<>();
        ReceiverUserId = new javax.swing.JTextField();
        ReceiverName = new javax.swing.JTextField();
        SenderUserId = new javax.swing.JTextField();
        SenderName = new javax.swing.JTextField();
        TransactionButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Note = new javax.swing.JTextArea();
        jLabel10 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        LogOutButton = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(153, 173, 180));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setText("Sender Name :");

        jLabel3.setText("Receiver Name :");

        jLabel4.setText("Checkbook page no.:");

        jLabel5.setText("Sender User Id");

        jLabel6.setText("Receiver User Id");

        jLabel7.setText("Amount");

        jLabel8.setText("Transaction Type");

        CheckbookPageNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckbookPageNoActionPerformed(evt);
            }
        });

        TransactionType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Deposit", "Withdraw", "Transfer" }));

        TransactionButton.setText("Transact");
        TransactionButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionButtonMouseClicked(evt);
            }
        });

        Note.setColumns(20);
        Note.setRows(5);
        jScrollPane1.setViewportView(Note);

        jLabel10.setText("Additionsal Note");

        jButton2.setBackground(new java.awt.Color(153, 173, 180));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setText("Transaction");

        jButton3.setText("Salary");
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(278, 278, 278)
                .addComponent(jButton2)
                .addGap(56, 56, 56)
                .addComponent(jButton3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(125, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel8))
                                .addGap(29, 29, 29)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(TransactionType, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(SenderUserId, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(SenderName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel3))
                                .addGap(33, 33, 33)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(ReceiverName)
                                    .addComponent(ReceiverUserId, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel7)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel10))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(Amount, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CheckbookPageNo, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 457, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(108, 108, 108))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(TransactionButton)
                        .addGap(352, 352, 352))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(SenderName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SenderUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(TransactionType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(ReceiverName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(ReceiverUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(CheckbookPageNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addComponent(TransactionButton)
                .addGap(19, 19, 19))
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
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addGap(36, 36, 36)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LogOutButton)
                .addGap(26, 26, 26))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LogOutButton)
                    .addComponent(jButton1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void CheckbookPageNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckbookPageNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CheckbookPageNoActionPerformed

    private void TransactionButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionButtonMouseClicked
    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:"
            + "3306/bankingsystem", "root", "2024")) {
    String senderName = SenderName.getText().trim();
    String senderId = SenderUserId.getText().trim();
    String receiverName = ReceiverName.getText().trim();
    String receiverId = ReceiverUserId.getText().trim();
    String amount = Amount.getText().trim();
    String checkbookPageNumber = CheckbookPageNo.getText().trim();
    String transactionType = (String) TransactionType.getSelectedItem();
    String note = Note.getText().trim();

    if (senderName.isEmpty() || senderId.isEmpty() || amount.isEmpty() ||
            checkbookPageNumber.isEmpty() || transactionType == null) {
        JOptionPane.showMessageDialog(null, "Please fill all required fields.");
        return;
    }

    double transactionAmount;
    try {
        transactionAmount = Double.parseDouble(amount);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Invalid amount entered.");
        return;
    }

    if (isEmployeeSuspended(con, senderId)) {
        JOptionPane.showMessageDialog(null, "This employee is suspended.");
        return;
    }

    if (!isSenderValid(con, senderId)) {
    JOptionPane.showMessageDialog(null, "Sender account not"
            + " valid or suspended.");
    return;
    }

    if (!isCheckbookPageValid(con, senderId, checkbookPageNumber)) {
        JOptionPane.showMessageDialog(null, "Checkbook page "
                + "number is invalid.");
        return;
    }

if ("Transfer".equals(transactionType)) {
if (receiverName.isEmpty() || receiverId.isEmpty()) {
JOptionPane.showMessageDialog(null, "Receiver information is "
        + "required for a transfer.");
return;
    }

    if (!hasSufficientBalance(con, senderId, transactionAmount)) {
        JOptionPane.showMessageDialog(null, "Insufficient balance"
                + " for the transaction.");
        return;
    }

    if (transactionAmount > 250000) {
        String requestId = generateRequestId(senderId);
        insertRequest(con, requestId, senderId, note);

        // Step 2: Insert pending transaction
        String transactionId = generateTransactionId(senderName, senderId);
        java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());
        java.sql.Time currentTime = new java.sql.Time(System.currentTimeMillis());

        insertTransactionReq(con, transactionId, currentDate, currentTime, transactionAmount,
                     senderName, senderId, receiverName, receiverId,
                     transactionType, checkbookPageNumber);

              boolean updated = updateCheckbookPageUsage(con, senderId, checkbookPageNumber);
         if (updated) {
            JOptionPane.showMessageDialog(null, "Transaction is pending approval.");
            
            String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, fetchedUserId);
            pstmt.setString(2, "Your transaction request is pending.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
            
             }

        // Step 3: Notify user
        
        return; // Don't update balances or checkbook
    }

    // Proceed with regular transfer (≤ 250,000)
    handleTransfer(con, senderId, receiverId, transactionAmount);
    
    String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, fetchedUserId);
            pstmt.setString(2, "Your transaction is performed.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
    
}
 else if ("Withdraw".equals(transactionType)) {
    // For Withdraw, check balance
    if (!hasSufficientBalance(con, senderId, transactionAmount)) {
        JOptionPane.showMessageDialog(null, "Insufficient balance for the transaction.");
        return;
    }

    handleWithdraw(con, senderId, transactionAmount);
    JOptionPane.showMessageDialog(null, "Withdraw successful.");

} else if ("Deposit".equals(transactionType)) {
    // For Deposit, no need to check balance
    handleDeposit(con, senderId, transactionAmount); // Only call once here
    JOptionPane.showMessageDialog(null, "Deposit successful.");
}


    // Generate transaction ID and insert transaction record
    String transactionId = generateTransactionId(senderName, senderId);
    java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());
    java.sql.Time currentTime = new java.sql.Time(System.currentTimeMillis());
    insertTransaction(con, transactionId, currentDate, currentTime, transactionAmount, senderName, senderId, receiverName, receiverId, transactionType,checkbookPageNumber);

    // Check if the checkbook page is valid before updating
if (isCheckbookPageValid(con, senderId, checkbookPageNumber)) {
    boolean updated = updateCheckbookPageUsage(con, senderId, checkbookPageNumber);
    if (updated) {
        JOptionPane.showMessageDialog(null, "Transaction successful.");
    } else {
        JOptionPane.showMessageDialog(null, "Trnsaction failed.");
    }
} else {
    JOptionPane.showMessageDialog(null, "Invalid or already used checkbook page.");
}



} catch (SQLException e) {
    JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
    e.printStackTrace();
} catch (Exception e) {
    JOptionPane.showMessageDialog(null, "Unexpected Error: " + e.getMessage());
    e.printStackTrace();
}



  // TODO add your handling code here:
    }//GEN-LAST:event_TransactionButtonMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
    new LoginPage().setVisible(true);
        this.dispose();            // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void jButton3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseClicked
    new SalaryTable(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3MouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
    new CashierHome(Con, userId).setVisible(true);
        this.dispose();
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
            java.util.logging.Logger.getLogger(Transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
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
    private javax.swing.JTextField CheckbookPageNo;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JTextArea Note;
    private javax.swing.JTextField ReceiverName;
    private javax.swing.JTextField ReceiverUserId;
    private javax.swing.JTextField SenderName;
    private javax.swing.JTextField SenderUserId;
    private javax.swing.JButton TransactionButton;
    private javax.swing.JComboBox<String> TransactionType;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel10;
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
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
