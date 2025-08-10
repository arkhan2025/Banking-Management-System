package com.bankingsystem.user;
import com.bankingsystem.auth.LoginPage;
import com.bankingsystem.auth.PasswordChange;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class UserTransaction extends javax.swing.JFrame {
    private Connection Con;
    private String userId;

    /**
     * Creates new form Transaction
     */
    public UserTransaction(Connection Con, String userId) {
        this.Con = Con;
        this.userId = userId;
        
        initComponents();
        loadUserName(userId);
        
    }
    
        private void loadUserName(String userId) {
    try {
            PreparedStatement pst = Con.prepareStatement("SELECT first_name, last_name FROM users WHERE user_id = ?");
            pst.setString(1, userId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
                Name.setText(fullName);  // Ensure 'Name' is your JLabel variable name
            } else {
                System.out.println("No user found for ID: " + userId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String generateTransactionId(String userId) {
    String prefix = "TX";
    String date = new SimpleDateFormat("ddMMyyyy").format(new Date());
    String time = new SimpleDateFormat("HHmmss").format(new Date());
    int random = (int) (Math.random() * 9000) + 1000; // 4-digit random number
    return prefix + date + time + random;
}
    public static String generateRequestId(String userId) {
    String prefix = "RQ";
    String time = new SimpleDateFormat("HHmmss").format(new Date());
    String last4 = userId.length() >= 4 ? userId.substring(userId.length() - 4) : userId;
    String hex = String.format("%04X", (int) (Math.random() * 0x10000));
    return prefix + time + last4 + hex;
}


private boolean isCheckbookPageValid(Connection con, String userId, String checkbookPageNumber) {
    String query = "SELECT pages, used_pages FROM card_checkbook WHERE user_id = ?";

    try (PreparedStatement stmt = con.prepareStatement(query)) {
        stmt.setString(1, userId);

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


        private boolean hasSufficientBalance(Connection con, String userId, double transactionAmount) throws SQLException {
    String query = "SELECT balance FROM users WHERE user_id = ?";
    PreparedStatement ps = con.prepareStatement(query);
    ps.setString(1, userId);
    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
        double balance = rs.getDouble("balance");
        //System.out.println("Your Balance: " + balance + ", Transaction Amount: " + transactionAmount); // DEBUG
        return balance >= transactionAmount;
    }

    System.out.println("User not found for ID: " + userId); // DEBUG
    return false; // user not found
}





        private void handleTransfer(Connection con, String userId, String receiverId, double amount) throws SQLException {
    // Decrease user's balance
    PreparedStatement updateuserBalance = con.prepareStatement("UPDATE users SET balance = balance - ? WHERE user_id = ?");
    updateuserBalance.setDouble(1, amount);
    updateuserBalance.setString(2, userId);
    updateuserBalance.executeUpdate();

    // Increase receiver's balance
    PreparedStatement updateReceiverBalance = con.prepareStatement("UPDATE users SET balance = balance + ? WHERE user_id = ?");
    updateReceiverBalance.setDouble(1, amount);
    updateReceiverBalance.setString(2, receiverId);
    updateReceiverBalance.executeUpdate();
}
private boolean isuserValid(Connection con, String userId, String userName) throws SQLException {
    String query = "SELECT status FROM users WHERE user_id = ? AND username = ?";
    try (PreparedStatement ps = con.prepareStatement(query)) {
        ps.setString(1, userId);  // Bind the userId
        ps.setString(2, userName); // Bind the userName
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            String status = rs.getString("status");
            return status != null && !status.equalsIgnoreCase("Suspended");
        }
    }
    return false;
}


    private void insertTransactionReq(Connection con, String transactionId, java.sql.Date date, java.sql.Time time, double amount,
                                   String userName, String userId, String receiverName, String receiverId,
                                   String transactionType) throws SQLException {

    PreparedStatement insertTransaction = con.prepareStatement(
        "INSERT INTO transaction (transaction_id, transaction_date, transaction_time, amount, sender_name, sender_id, receiver_name, receiver_id, transaction_type, medium, medium_number, transaction_approval, transaction_status, flag) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
    );

    insertTransaction.setString(1, transactionId);
    insertTransaction.setDate(2, date);
    insertTransaction.setTime(3, time);
    insertTransaction.setDouble(4, amount);
    insertTransaction.setString(5, userName);
    insertTransaction.setString(6, userId);
    insertTransaction.setString(7, receiverName);
    insertTransaction.setString(8, receiverId);
    insertTransaction.setString(9, transactionType);
    insertTransaction.setString(10, "App");              // medium
    insertTransaction.setString(11, "N/A");      // medium_number
    insertTransaction.setString(12, "Pending");                // transaction_approval
    insertTransaction.setString(13, "Processing");             // transaction_status
    insertTransaction.setString(14, "Normal");                 // flag

    insertTransaction.executeUpdate();
}




    private void insertTransaction(Connection con, String transactionId, java.sql.Date date, java.sql.Time time, double amount,
                               String userName, String userId, String receiverName, String receiverId, String transactionType) throws SQLException {
    
    PreparedStatement insertTransaction = con.prepareStatement(
        "INSERT INTO transaction (transaction_id, transaction_date, transaction_time, amount, sender_name, sender_id, receiver_name, receiver_id, transaction_type, medium, medium_number, transaction_approval, transaction_status, flag) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
    );

    insertTransaction.setString(1, transactionId);
    insertTransaction.setDate(2, date);
    insertTransaction.setTime(3, time);
    insertTransaction.setDouble(4, amount);
    insertTransaction.setString(5, userName);
    insertTransaction.setString(6, userId);
    insertTransaction.setString(7, receiverName);
    insertTransaction.setString(8, receiverId);
    insertTransaction.setString(9, transactionType);
    insertTransaction.setString(10, "App"); // medium is fixed
    insertTransaction.setString(11, "N/A"); // medium_number
    insertTransaction.setString(12, "Complete"); // transaction_approval
    insertTransaction.setString(13, "Success"); // transaction_status
    insertTransaction.setString(14, "Normal"); // flag

    insertTransaction.executeUpdate();
}


    private String fetchUserName(Connection con, String userId) throws SQLException {
    String username = "";
    String query = "SELECT username FROM users WHERE user_id = ?";
    PreparedStatement pst = con.prepareStatement(query);
    pst.setString(1, userId);
    ResultSet rs = pst.executeQuery();
    if (rs.next()) {
        username = rs.getString("username");
    }
    rs.close();
    pst.close();
    return username;
}

    private String fetchReceiverName(Connection con, String recieverUserId) throws SQLException {
    String username = "";
    String query = "SELECT username FROM users WHERE user_id = ?";
    PreparedStatement pst = con.prepareStatement(query);
    pst.setString(1, userId);
    ResultSet rs = pst.executeQuery();
    if (rs.next()) {
        username = rs.getString("username");
    }
    rs.close();
    pst.close();
    return username;
}




     private void insertRequest(Connection con, String requestId, String userId, String note) throws SQLException {
    PreparedStatement insertRequest = con.prepareStatement("INSERT INTO request (request_id, request_type, additional_note, request_date, request_time, user_id) VALUES (?, ?, ?, ?, ?, ?)");
    insertRequest.setString(1, requestId);
    insertRequest.setString(2, "transaction");
    insertRequest.setString(3, note.isEmpty() ? null : note);
    insertRequest.setDate(4, new java.sql.Date(System.currentTimeMillis()));
    insertRequest.setTime(5, new java.sql.Time(System.currentTimeMillis()));
    insertRequest.setString(6, userId);
    insertRequest.executeUpdate();
}

   private String generateTransactionId(Connection con, String userId) {
    String lastName = "";
    
    try {
        // Step 1: Fetch last_name from users table
        String query = "SELECT last_name FROM users WHERE user_id = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, userId);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            lastName = rs.getString("last_name");
        }
        pst.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error fetching last name: " + e.getMessage());
        return null;
    }

    // Step 2: Use last letter of last name
    String lastLetter = (lastName != null && lastName.length() > 0)
            ? lastName.substring(lastName.length() - 1).toUpperCase()
            : "X";  // fallback if last name is empty

    // Step 3: Generate transaction ID
    LocalTime now = LocalTime.now();
    String timePart = now.format(DateTimeFormatter.ofPattern("HHmmss"));
    String last4Digits = userId.length() >= 4 ? userId.substring(userId.length() - 4) : String.format("%04d", 0);
    String randomHex = String.format("%04X", (int) (Math.random() * 0xFFFF));

    return "TX" + timePart + lastLetter + last4Digits + randomHex;
}
      
   private String fetchUserLastName(Connection con, String userId) throws SQLException {
    String lastName = "";
    String query = "SELECT last_name FROM users WHERE user_id = ?";
    PreparedStatement pst = con.prepareStatement(query);
    pst.setString(1, userId);
    ResultSet rs = pst.executeQuery();
    if (rs.next()) {
        lastName = rs.getString("last_name");
    }
    rs.close();
    pst.close();
    return lastName;
}

   
   private boolean isReceiverValid(Connection con, String receiverId, String receiverName) throws SQLException { 
    // Query to fetch receiver's username and status from the users table
    String query = "SELECT user_id, username, status FROM users WHERE user_id = ?";
    
    try (PreparedStatement ps = con.prepareStatement(query)) {
        ps.setString(1, receiverId);  // Bind the receiverId
        ResultSet rs = ps.executeQuery();
        
        // If a result is found
        if (rs.next()) {
            String fetchedUserId = rs.getString("user_id");  // Get user_id from the result
            String fetchedUsername = rs.getString("username");  // Get username from the result
            String status = rs.getString("status");  // Get account status from the result
            
            // Check if both user_id and username match
            if (receiverId.equals(fetchedUserId) && receiverName.equalsIgnoreCase(fetchedUsername)) {
                // If both user_id and username match, check if the account status is 'accepted' or 'reactivated'
                if ("accepted".equalsIgnoreCase(status) || "reactivated".equalsIgnoreCase(status)) {
                    return true;  // Transaction can proceed
                } else {
                    JOptionPane.showMessageDialog(null, "Receiver account is not active. Status: " + status);
                    return false;  // Terminate the process
                }
            } else {
                // If either user_id or username does not match
                JOptionPane.showMessageDialog(null, "Receiver account mismatched.");
                return false;  // Terminate the process
            }
        }
    }
    // If receiver ID does not exist in the database
    JOptionPane.showMessageDialog(null, "Receiver account not valid.");
    return false;
}

   
   private boolean isSenderValid(Connection con, String userId) throws SQLException {
       System.out.println("User ID being checked: " + userId);
    String query = "SELECT status FROM users WHERE user_id = ?";
    try (PreparedStatement ps = con.prepareStatement(query)) {
        ps.setString(1, userId);  // Bind the userId
        ResultSet rs = ps.executeQuery();

        // If result is found
        if (rs.next()) {
            String status = rs.getString("status");  // Get the status of the user
            System.out.println("Retrieved status for user " + userId + ": " + status);  // Debugging log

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
   
   
   public void handleEndorsement(Connection con, String senderUserId, String receiverUserId, double inputAmount) throws SQLException {
    double endorsementMultiplier = 125.0;

    // Step 1: Check if sender has endorsement
    PreparedStatement endorsementCheck = con.prepareStatement(
        "SELECT expire_date, used_amount, remaining_endorsement_balance " +
        "FROM endorsement " +
        "WHERE user_id = ? " +
        "ORDER BY endorsement_date DESC, endorsement_time DESC " +
        "LIMIT 1"
    );
    endorsementCheck.setString(1, senderUserId);
    ResultSet rs = endorsementCheck.executeQuery();

    if (!rs.next()) {
        JOptionPane.showMessageDialog(null, "No endorsement found.");
        return;
    }

    Date expireDate = rs.getDate("expire_date");
    double usedAmount = rs.getDouble("used_amount");
    double remainingBalance = rs.getDouble("remaining_endorsement_balance");

    // Step 2: Check if endorsement expired
    java.util.Date currentDate = new java.util.Date();
    if (expireDate.before(currentDate)) {
        JOptionPane.showMessageDialog(null, "Your endorsement has expired.");
        return;
    }

    // Step 3: Check if remainingBalance is negative or inputAmount exceeds it
if (remainingBalance < 0) {
    JOptionPane.showMessageDialog(null, "Your remaining endorsement balance is invalid (negative).");
    return;
}

if (inputAmount > remainingBalance) {
    JOptionPane.showMessageDialog(null, "This amount exceeds your remaining endorsement balance.");
    return;
}


    // Step 4: Multiply amount
    double requiredBalance = inputAmount * endorsementMultiplier;

    // Step 5: Get sender's balance
    PreparedStatement senderBalanceStmt = con.prepareStatement("SELECT balance FROM users WHERE user_id = ?");
    senderBalanceStmt.setString(1, senderUserId);
    ResultSet senderRs = senderBalanceStmt.executeQuery();

    if (!senderRs.next()) {
        JOptionPane.showMessageDialog(null, "Sender user not found.");
        return;
    }

    double senderBalance = senderRs.getDouble("balance");

    if (requiredBalance > senderBalance) {
        JOptionPane.showMessageDialog(null, "You currently don't have the balance.");
        return;
    }

    // Step 6: Get receiver's balance
    PreparedStatement receiverBalanceStmt = con.prepareStatement("SELECT balance FROM users WHERE user_id = ?");
    receiverBalanceStmt.setString(1, receiverUserId);
    ResultSet receiverRs = receiverBalanceStmt.executeQuery();

    if (!receiverRs.next()) {
        JOptionPane.showMessageDialog(null, "Receiver user not found.");
        return;
    }

    double receiverBalance = receiverRs.getDouble("balance");

    // Step 7: Perform updates
    con.setAutoCommit(false); // Start transaction

    try {
        if (requiredBalance <= 250000) {
            // Update sender balance
            PreparedStatement updateSenderBalance = con.prepareStatement("UPDATE users SET balance = ? WHERE user_id = ?");
            updateSenderBalance.setDouble(1, senderBalance - requiredBalance);
            updateSenderBalance.setString(2, senderUserId);
            updateSenderBalance.executeUpdate();

            // Update receiver balance
            PreparedStatement updateReceiverBalance = con.prepareStatement("UPDATE users SET balance = ? WHERE user_id = ?");
            updateReceiverBalance.setDouble(1, receiverBalance + requiredBalance);
            updateReceiverBalance.setString(2, receiverUserId);
            updateReceiverBalance.executeUpdate();
            JOptionPane.showMessageDialog(null, "Endorsement successful.");
        } else {
        JOptionPane.showMessageDialog(null, "Endorse requested successfully.");
        }

        // Update endorsement
        PreparedStatement updateEndorsement = con.prepareStatement(
            "UPDATE endorsement SET used_amount = used_amount + ?, remaining_endorsement_balance = remaining_endorsement_balance - ? WHERE user_id = ?"
        );
        updateEndorsement.setDouble(1, inputAmount);
        updateEndorsement.setDouble(2, inputAmount);
        updateEndorsement.setString(3, senderUserId);
        updateEndorsement.executeUpdate();

        con.commit(); // Commit if everything is fine
        
    } catch (SQLException ex) {
        con.rollback(); // Rollback on failure
        JOptionPane.showMessageDialog(null, "Endorsement failed: " + ex.getMessage());
    } finally {
        con.setAutoCommit(true);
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
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        Amount = new javax.swing.JTextField();
        ReceiverUserId = new javax.swing.JTextField();
        ReceiverName = new javax.swing.JTextField();
        TransactionButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Note = new javax.swing.JTextArea();
        jLabel10 = new javax.swing.JLabel();
        End = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        LogOutButton = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Transactions = new javax.swing.JLabel();
        Notification = new javax.swing.JLabel();
        Transactions1 = new javax.swing.JLabel();
        PasswordChange = new javax.swing.JLabel();
        Home = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(153, 173, 180));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Transaction");

        jLabel3.setText("Receiver Name :");

        jLabel6.setText("Receiver User Id");

        jLabel7.setText("Amount");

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

        End.setText("Endorse");
        End.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EndMouseClicked(evt);
            }
        });
        End.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EndActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel3))
                        .addGap(36, 36, 36)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ReceiverUserId, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ReceiverName, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(193, 193, 193))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(32, 32, 32)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(TransactionButton)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(End))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(169, Short.MAX_VALUE))))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(366, 366, 366)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel1)
                .addGap(41, 41, 41)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(ReceiverName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(ReceiverUserId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TransactionButton)
                    .addComponent(End))
                .addGap(110, 110, 110))
        );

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

        LogOutButton.setText("Log Out");
        LogOutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogOutButtonMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LogOutButton)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(LogOutButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setText("User Dashboard");

        Name.setText(":");

        jLabel2.setText("Name");

        Transactions.setBackground(new java.awt.Color(255, 255, 255));
        Transactions.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transactions.setText("Transactions");
        Transactions.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Transactions.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TransactionsMouseClicked(evt);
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

        Transactions1.setBackground(new java.awt.Color(255, 255, 255));
        Transactions1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transactions1.setText("Profile");
        Transactions1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Transactions1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Transactions1MouseClicked(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Name))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(Notification)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Transactions1)
                        .addGap(40, 40, 40)
                        .addComponent(PasswordChange)
                        .addGap(75, 75, 75))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(335, 335, 335)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Transactions)
                            .addComponent(jLabel9))))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(Name))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Home)
                    .addComponent(Notification)
                    .addComponent(PasswordChange)
                    .addComponent(Transactions)
                    .addComponent(Transactions1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void TransactionButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionButtonMouseClicked
    try {
    // Get input data
    String receiverName = ReceiverName.getText().trim();
    String receiverId = ReceiverUserId.getText().trim();
    String amount = Amount.getText().trim();
    String note = Note.getText().trim();

    // Validate fields
    if ( amount.isEmpty()) {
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


    /// Transaction type logic

    if (receiverName.isEmpty() || receiverId.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Receiver information is required for a transfer.");
        return;
    }
    
    // receiver verification (check if sender name and ID match)
    if (!isReceiverValid(Con, receiverId, receiverName)) {
        //JOptionPane.showMessageDialog(null, "Receiver account not valid or suspended.");
        return;
    }
   
        // Sender verification (check if sender name and ID match)
if (!isSenderValid(Con, userId)) {
    JOptionPane.showMessageDialog(null, "Sender account not valid or suspended.");
    return;
}

    
        // Check balance
    if (!hasSufficientBalance(Con, userId, transactionAmount)) {
        JOptionPane.showMessageDialog(null, "Insufficient balance for the transaction.");
        return;
    }
    

    // High-value transfer: > 250,000
    // Get current date and time
java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());
java.sql.Time currentTime = new java.sql.Time(System.currentTimeMillis());

// Fetch sender's last name to generate transaction ID and get userName
String userName = fetchUserLastName(Con, userId); // returns last name
String transactionId = generateTransactionId(Con, userId); // last letter of last name is used

if (transactionAmount > 250000) {
    // Step 1: Insert into request table
    String requestId = generateRequestId(userId);
    insertRequest(Con, requestId, userId, note); // note is the reason for large transfer

    // Step 2: Insert pending transaction (processing state)
    insertTransactionReq(Con, transactionId, currentDate, currentTime, transactionAmount,
                         userName, userId, receiverName, receiverId, "Transfer");

    JOptionPane.showMessageDialog(null, "High-value transaction is pending approval.");
    return; // Don't update balances or checkbook pages
} else {
    // Step 1: Update sender and receiver balances
    handleTransfer(Con, userId, receiverId, transactionAmount); // assumes both IDs are valid

    // Step 2: Insert completed transaction
    insertTransaction(Con, transactionId, currentDate, currentTime, transactionAmount,
                      userName, userId, receiverName, receiverId, "Transfer");

    JOptionPane.showMessageDialog(null, "Transaction completed successfully.");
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

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
      new UserTransactionHistory(Con, userId).setVisible(true);
        this.dispose();            // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void PasswordChangeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordChangeMouseClicked
    new UserPasswordChange(Con, userId).setVisible(true);
     this.dispose();
    }//GEN-LAST:event_PasswordChangeMouseClicked

    private void Transactions1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Transactions1MouseClicked
        new UserProfile(Con, userId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Transactions1MouseClicked

    private void TransactionsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionsMouseClicked
    new UserTransactionHistory(Con, userId).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_TransactionsMouseClicked

    private void NotificationMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NotificationMouseClicked
       new UserNotification(Con, userId).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_NotificationMouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
        new UserHome(Con, userId).setVisible(true);
        this.dispose();            // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void HomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HomeActionPerformed

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
    new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void EndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EndActionPerformed

        try {
    String receiverUserId = ReceiverUserId.getText().trim();
    double amount = Double.parseDouble(Amount.getText().trim());

    // Fetch latest remaining_endorsement_balance for comparison
    String latestEndorseQuery = "SELECT remaining_endorsement_balance " +
                                "FROM endorsement " +
                                "WHERE user_id = ? " +
                                "ORDER BY endorsement_date DESC, endorsement_time DESC " +
                                "LIMIT 1";
    PreparedStatement latestStmt = Con.prepareStatement(latestEndorseQuery);
    latestStmt.setString(1, userId);
    ResultSet latestRs = latestStmt.executeQuery();

    if (latestRs.next()) {
        double latestRemaining = latestRs.getDouble("remaining_endorsement_balance");

        if (amount > latestRemaining) {
            JOptionPane.showMessageDialog(this, "Endorsement amount exceeds remaining endorsement balance.");
            latestRs.close();
            latestStmt.close();
            return;
        }
    }
    latestRs.close();
    latestStmt.close();

    // Handle endorsement
    handleEndorsement(Con, userId, receiverUserId, amount);

    // Generate transaction ID
    String transactionId = generateTransactionId(Con, userId);

    // Get current date and time
    java.sql.Date transactionDate = new java.sql.Date(System.currentTimeMillis());
    java.sql.Time transactionTime = new java.sql.Time(System.currentTimeMillis());

    // Get names
    String senderName = fetchUserName(Con, userId);
    String receiverName = fetchReceiverName(Con, receiverUserId);

    // Calculate multiplied amount (ensure this is available from handleEndorsement or re-calculate)
    int multipliedAmount = (int)(amount * 125);

    // Insert transaction
    String insertTransaction = "INSERT INTO transaction (transaction_id, sender_id, sender_name, receiver_id, receiver_name, transaction_date, transaction_time, amount, medium, medium_number, transaction_type, transaction_approval, transaction_status, flag) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    PreparedStatement transStmt = Con.prepareStatement(insertTransaction);
    transStmt.setString(1, transactionId);
    transStmt.setString(2, userId);
    transStmt.setString(3, senderName);
    transStmt.setString(4, receiverUserId);
    transStmt.setString(5, receiverName);
    transStmt.setDate(6, transactionDate);
    transStmt.setTime(7, transactionTime);
    transStmt.setInt(8, multipliedAmount);
    transStmt.setString(9, "App");
    transStmt.setString(10, "N/A");
    transStmt.setString(11, "Remitance");

    if (multipliedAmount > 250000) {
        transStmt.setString(12, "Pending");
        transStmt.setString(13, "Processing");
    } else {
        transStmt.setString(12, "Complete");
        transStmt.setString(13, "Success");
    }

    transStmt.setString(14, "Normal");
    transStmt.executeUpdate();
    transStmt.close();

    // Insert into request table only if value > 250000
    if (multipliedAmount > 250000) {
        String requestId = generateRequestId(userId);
        String insertRequest = "INSERT INTO request (request_id, request_type, additional_note, request_date, request_time, request_status, flag, user_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement requestStmt = Con.prepareStatement(insertRequest);
        requestStmt.setString(1, requestId);
        requestStmt.setString(2, "Transaction");
        requestStmt.setString(3, "Remitance");
        requestStmt.setDate(4, transactionDate);
        requestStmt.setTime(5, transactionTime);
        requestStmt.setString(6, "Pending");
        requestStmt.setString(7, "Normal");
        requestStmt.setString(8, userId);
        requestStmt.executeUpdate();
        requestStmt.close();
    }

    JOptionPane.showMessageDialog(this, "Endorsement successful and transaction recorded.");

} catch (Exception ex) {
    JOptionPane.showMessageDialog(null, "Invalid input or database error: " + ex.getMessage());
}


    
        // TODO add your handling code here:
    }//GEN-LAST:event_EndActionPerformed

    private void EndMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EndMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_EndMouseClicked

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
            java.util.logging.Logger.getLogger(UserTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserTransaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JButton End;
    private javax.swing.JButton Home;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JLabel Name;
    private javax.swing.JTextArea Note;
    private javax.swing.JLabel Notification;
    private javax.swing.JLabel PasswordChange;
    private javax.swing.JTextField ReceiverName;
    private javax.swing.JTextField ReceiverUserId;
    private javax.swing.JButton TransactionButton;
    private javax.swing.JLabel Transactions;
    private javax.swing.JLabel Transactions1;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
