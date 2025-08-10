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
import java.sql.Types;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class UserModify extends javax.swing.JFrame {

     private Connection Con;
     private String userId;
     
   /**
     * Creates new form AdminDashboard
     */
    public UserModify(Connection con, String userId, String clickedUserId) {
         this.userId = userId;
        this.Con = con;
        this.clickedUserId = clickedUserId;
        
        initComponents();
        loadAdminName(userId);
        loadUserId();
        loadTotalNotificationCount();
        loadUserProfile(clickedUserId);
    }
        private String clickedUserName;
        private String clickedUserId;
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
private void loadUserProfile(String username) {
    try {
        // First, fetch user data from the 'users' table
        String userQuery = "SELECT * FROM users WHERE user_id = ?";
        PreparedStatement userStmt = Con.prepareStatement(userQuery);
        userStmt.setString(1, username);
        ResultSet rs = userStmt.executeQuery();

        if (rs.next()) {
            this.clickedUserId = rs.getString("user_id");
            this.clickedUserName = rs.getString("username");

            FirstName.setText(rs.getString("first_name"));
            LastName.setText(rs.getString("last_name"));
            UserName.setText(rs.getString("username"));
            FathersName.setText(rs.getString("fathers_name"));
            MothersName.setText(rs.getString("mothers_name"));
            DOB.setText(rs.getString("dob"));
            BloodGroup.setText(rs.getString("blood_group"));
            PhoneNumber.setText(rs.getString("phone_number"));
            EmailAddress.setText(rs.getString("email_address"));
            UserId.setText(this.clickedUserId);

            // Present Address
            PreHouseNo.setText(rs.getString("present_address"));
            PreRoadNo.setText(rs.getString("present_road_no"));
            PreThana.setText(rs.getString("present_thana"));
            PreDistrict.setText(rs.getString("present_district"));
            PreDivision.setText(rs.getString("present_division"));
            PrePostCode.setText(rs.getString("present_post_code"));

            // Permanent Address
            HouseNumber.setText(rs.getString("permanent_address"));
            RoadNumber.setText(rs.getString("permanent_road_no"));
            Thana.setText(rs.getString("permanent_thana"));
            Division.setText(rs.getString("permanent_division"));
            District.setText(rs.getString("permanent_district"));
            Post.setText(rs.getString("permanent_post_code"));

            // Set flag checkbox based on the 'flag' column
            String flagStatus = rs.getString("flag");
            UserFlag.setSelected("Suspicious".equalsIgnoreCase(flagStatus));
        }

        rs.close();
        userStmt.close();

        // Fetch card/checkbook info using clickedUserId
        if (clickedUserId != null) {
            String cardQuery = "SELECT card_status, checkbook_number FROM card_checkbook WHERE user_id = ?";
            PreparedStatement cardStmt = Con.prepareStatement(cardQuery);
            cardStmt.setString(1, clickedUserId);
            ResultSet cardRs = cardStmt.executeQuery();
            // Process card info here if needed

            cardRs.close();
            cardStmt.close();
        }

        // Fetch additional_note from request table where request_type = 'Card'
        if (clickedUserId != null) {
            String noteQuery = "SELECT request_type FROM request WHERE user_id = ? AND request_type = 'Card'";
            PreparedStatement noteStmt = Con.prepareStatement(noteQuery);
            noteStmt.setString(1, clickedUserId);
            ResultSet noteRs = noteStmt.executeQuery();

            if (noteRs.next()) {
                CardType.setText(noteRs.getString("request_type"));
            } else {
                CardType.setText(""); // Clear if no card request exists
            }

            noteRs.close();
            noteStmt.close();
        }

    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error loading user profile: " + e.getMessage());
    }
}

            private String generateCheckbookNumber(String userId, String lastName) {
    String time = new java.text.SimpleDateFormat("HHmmss").format(new java.util.Date());
    char lastCharOfLastName = lastName.charAt(lastName.length() - 1);
    String lastFourOfUserId = userId.substring(userId.length() - 4);

    // You may want to store this counter in DB or file to persist it
    int counter = (int) (Math.random() * 65536); // Random between 0 and 65535
    String hexCounter = String.format("%04X", counter); // 4-digit uppercase hex

    return "CB" + time + lastCharOfLastName + lastFourOfUserId + hexCounter;
}

        private String generateCheckbookPages(String checkbookNumber) {
    StringBuilder pages = new StringBuilder();
    char asc = 'A';
    char desc = 'Z';

    for (int i = 0; i < 25; i++) {
        String page = checkbookNumber + asc + desc;
        pages.append(page);
        if (i < 24) pages.append(", "); // add comma between pages
        asc++;
        desc--;
    }

    return pages.toString();
}
            private String generateEndorsementId(String userId, String lastName) {
    String time = new java.text.SimpleDateFormat("HHmmss").format(new java.util.Date());
    char lastCharOfLastName = lastName.charAt(lastName.length() - 1);
    String lastFourOfUserId = userId.substring(userId.length() - 4);

    // You may want to store this counter in DB or file to persist it
    int counter = (int) (Math.random() * 65536); // Random between 0 and 65535
    String hexCounter = String.format("%04X", counter); // 4-digit uppercase hex

    return "ED" + time + lastCharOfLastName + lastFourOfUserId + hexCounter;
}

   private void flagUserIfChecked(String selectedUserId) {
    try {
        String query;
        if (UserFlag.isSelected()) {
            // If checked, set flag to 'Suspicious'
            query = "UPDATE users SET flag = 'Suspicious' WHERE user_id = ?";
        } else {
            // If unchecked, set flag to 'Normal'
            query = "UPDATE users SET flag = 'Normal' WHERE user_id = ?";
        }

        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, selectedUserId);

        int updated = pst.executeUpdate();

        if (updated > 0) {
            String msg = UserFlag.isSelected() ? "User flagged as Suspicious." : "User flag removed (set to Normal).";
            JOptionPane.showMessageDialog(this, msg);
        } else {
            
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "User ID not found.");
        }

        pst.close();
    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error updating user flag: " + e.getMessage());
        e.printStackTrace();
    }
}
        public String getExistingCardStatus(String userId) {
    String cardStatus = null;
    String query = "SELECT card_status FROM card_checkbook WHERE user_id = ?";

    try (PreparedStatement stmt = Con.prepareStatement(query)) {
        stmt.setString(1, userId);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            cardStatus = rs.getString("card_status");
        }
    } catch (SQLException e) {
        e.printStackTrace();
       
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
    }
    return cardStatus;
}

        
        public void deleteRequestById(String requestId) {
    // SQL query to delete a record from the request table based on the request_id
    String deleteQuery = "DELETE FROM request WHERE request_id = ?";

    try (PreparedStatement deleteStmt = Con.prepareStatement(deleteQuery)) {
        // Set the requestId in the PreparedStatement
        deleteStmt.setString(1, requestId);

        // Execute the update and check how many rows were affected
        int rowsDeleted = deleteStmt.executeUpdate();

        // If the row was deleted successfully, show a success message
        if (rowsDeleted > 0) {
            //JOptionPane.showMessageDialog(null, "Request successfully deleted.");
        } else {
            JOptionPane.showMessageDialog(null, "No matching request found to delete.");
        }
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "An error occurred: " + e.getMessage());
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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        EmailAddress = new javax.swing.JTextField();
        PhoneNumber = new javax.swing.JTextField();
        FirstName = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        PreHouseNo = new javax.swing.JTextField();
        PreRoadNo = new javax.swing.JTextField();
        PreThana = new javax.swing.JTextField();
        PreDistrict = new javax.swing.JTextField();
        PreDivision = new javax.swing.JTextField();
        PrePostCode = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        AccountType = new javax.swing.JComboBox<>();
        Save = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        CardIssue = new javax.swing.JButton();
        Employees = new javax.swing.JButton();
        Users = new javax.swing.JButton();
        FathersName = new javax.swing.JLabel();
        MothersName = new javax.swing.JLabel();
        District = new javax.swing.JLabel();
        HouseNumber = new javax.swing.JLabel();
        RoadNumber = new javax.swing.JLabel();
        Division = new javax.swing.JLabel();
        Thana = new javax.swing.JLabel();
        Post = new javax.swing.JLabel();
        DOB = new javax.swing.JLabel();
        BloodGroup = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        UserId = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        LastName = new javax.swing.JTextField();
        Education = new javax.swing.JComboBox<>();
        Profession = new javax.swing.JComboBox<>();
        CheckbookReNew = new javax.swing.JButton();
        EndorseAmount = new javax.swing.JTextField();
        Endorse = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        UserName = new javax.swing.JLabel();
        CardType = new javax.swing.JLabel();
        Card = new javax.swing.JComboBox<>();
        UserFlag = new javax.swing.JCheckBox();
        jButton1 = new javax.swing.JButton();
        TotalNotificationCount = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        RejectButton = new javax.swing.JButton();
        ApproveButton = new javax.swing.JButton();
        ReactivateButton = new javax.swing.JButton();
        SuspendButton = new javax.swing.JButton();
        DeleteButton = new javax.swing.JButton();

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
        UserManagement.setForeground(new java.awt.Color(153, 173, 180));
        UserManagement.setText("Management");
        UserManagement.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        UserManagement.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UserManagementMouseClicked(evt);
            }
        });

        Transaction.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SettingsMouseEntered(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(153, 173, 180));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("First Name :");

        jLabel4.setText("Date Of Birth :");

        jLabel6.setText("Phone Number :");

        jLabel7.setText("E-mail Address :");

        jLabel8.setText("Account Type");

        jLabel14.setText("Present Address");

        jLabel15.setText("House No. :");

        jLabel16.setText("Road No. :");

        jLabel17.setText("Post Code :");

        jLabel19.setText("Thana :");

        jLabel20.setText("District :");

        jLabel21.setText("Division :");

        PreRoadNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PreRoadNoActionPerformed(evt);
            }
        });

        PreDistrict.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PreDistrictActionPerformed(evt);
            }
        });

        jLabel22.setText("House No.");

        jLabel23.setText("District");

        jLabel24.setText("Road No.");

        jLabel25.setText("Division");

        jLabel26.setText("Thana");

        jLabel27.setText("Post Code");

        jLabel28.setText("Parmanent Address");

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setText("Address");

        jLabel30.setText("Fathers Name");

        jLabel31.setText("Mothers Name");

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel32.setText("Personal Info");

        jLabel33.setText("Blood Group");

        jLabel34.setText("Profession");

        jLabel35.setText("Education :");

        AccountType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Savings", "Fixed deposit", "Current / Checking", "Business", "Corporate", "Joint", "Salary", "Loan", "Student", "Senior Citizen", " " }));

        Save.setText("Save Change");
        Save.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SaveMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SaveMouseEntered(evt);
            }
        });

        jLabel12.setText("Issue Card");

        CardIssue.setText("Issue Card");
        CardIssue.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CardIssueMouseClicked(evt);
            }
        });

        Employees.setText("Employees");
        Employees.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EmployeesMouseClicked(evt);
            }
        });
        Employees.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmployeesActionPerformed(evt);
            }
        });

        Users.setBackground(new java.awt.Color(153, 173, 180));
        Users.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Users.setText("Users");
        Users.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UsersMouseClicked(evt);
            }
        });

        FathersName.setText(":");

        MothersName.setText(":");

        District.setText(":");

        HouseNumber.setText(":");

        RoadNumber.setText(":");

        Division.setText(":");

        Thana.setText(":");

        Post.setText(":");

        DOB.setText(":");

        BloodGroup.setText(":");

        jLabel9.setText("User Id");

        UserId.setText(":");

        jLabel10.setText("Last Name");

        Education.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "High School", "Associate's Degree", "Bachelor's Degree", "Master's Degree", "Doctoral Degree (PhD)", "Postdoctoral Studies", "Diploma", "Certificate Program", "Trade/Technical Certification", "Professional Qualification", "Vocational Training", "Online Degree", "Part-time Degree", "Distance Learning Program", "Summer School", "Special Education", "Apprenticeship", "Secondary School", "Junior College", "Other", " " }));

        Profession.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Manager", "Software Developer", "Data Scientist", "Doctor", "Teacher", "Engineer", "Lawyer", "Architect", "Nurse", "Accountant", "Chef", "Researcher", "Pharmacist", "Salesperson", "Graphic Designer", "Journalist", "Pilot", "Photographer", "Marketing Specialist", "Entrepreneur", "Others" }));

        CheckbookReNew.setText("Re-new Checkbook");
        CheckbookReNew.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                CheckbookReNewMouseClicked(evt);
            }
        });
        CheckbookReNew.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckbookReNewActionPerformed(evt);
            }
        });

        EndorseAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EndorseAmountActionPerformed(evt);
            }
        });

        Endorse.setText("Endorse");
        Endorse.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EndorseMouseClicked(evt);
            }
        });

        jLabel5.setText("User Name");

        UserName.setText(":");

        CardType.setText(":");

        Card.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Debit Card", "Credit Card" }));

        UserFlag.setText("Mark as suspicious user");
        UserFlag.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UserFlagMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel32)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(EmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel30)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel31)
                                    .addComponent(jLabel33)))
                            .addComponent(jLabel35))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(MothersName, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(FathersName))
                                    .addGap(194, 194, 194))
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(DOB)
                                        .addComponent(BloodGroup))
                                    .addGap(189, 189, 189)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(Education, javax.swing.GroupLayout.Alignment.LEADING, 0, 1, Short.MAX_VALUE)
                                    .addComponent(FirstName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(37, 37, 37)))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel34))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(AccountType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel5))
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(27, 27, 27)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(UserName)
                                            .addComponent(UserId)))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addComponent(LastName, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(272, 272, 272)
                        .addComponent(Users)
                        .addGap(48, 48, 48)
                        .addComponent(Employees))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel29)
                        .addGap(52, 52, 52)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(Card, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(CardIssue)
                                        .addGap(51, 51, 51)
                                        .addComponent(Save))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(CheckbookReNew)
                                        .addGap(81, 81, 81)
                                        .addComponent(UserFlag)))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(EndorseAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(144, 144, 144)
                                        .addComponent(Endorse))))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CardType))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22)
                                    .addComponent(jLabel23))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(HouseNumber)
                                    .addComponent(District)))
                            .addComponent(jLabel14)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel28)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addComponent(jLabel20)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addComponent(jLabel15)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel16)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel24)
                                            .addComponent(jLabel25))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Division)
                                            .addComponent(RoadNumber)))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel21)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel17)
                                        .addGap(29, 29, 29)
                                        .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel19)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel26)
                                            .addComponent(jLabel27))
                                        .addGap(35, 35, 35)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Thana)
                                            .addComponent(Post))))))))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Users)
                    .addComponent(Employees))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel32)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(FirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel10))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel30)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jLabel31))
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(FathersName)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(MothersName)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel4)
                                            .addComponent(DOB))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel33)
                                            .addComponent(BloodGroup)))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel9)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel5)
                                            .addComponent(UserName))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(3, 3, 3)
                                                .addComponent(jLabel8))
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(AccountType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel34)
                                                    .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(LastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(17, 17, 17)
                                .addComponent(UserId)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel35))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel29)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel16)
                                    .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel21)
                                    .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(37, 37, 37)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel24)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel25))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(RoadNumber)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(Division))))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addComponent(Thana)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(Post))
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel15)
                                        .addComponent(jLabel19)
                                        .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel20)
                                        .addComponent(jLabel17)
                                        .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jLabel28)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel26)
                                                .addComponent(jLabel22))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel23)
                                                .addComponent(jLabel27)))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addComponent(HouseNumber)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(District))))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CardType)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CardIssue)
                    .addComponent(EndorseAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Save))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(CheckbookReNew)
                        .addComponent(UserFlag))
                    .addComponent(Endorse))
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
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        TotalNotificationCount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TotalNotificationCount.setForeground(new java.awt.Color(255, 51, 51));
        TotalNotificationCount.setText(":");

        Name.setText(":");

        RejectButton.setBackground(new java.awt.Color(255, 102, 102));
        RejectButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        RejectButton.setText("Reject");
        RejectButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RejectButtonMouseClicked(evt);
            }
        });

        ApproveButton.setBackground(new java.awt.Color(102, 255, 102));
        ApproveButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ApproveButton.setText("Approve");
        ApproveButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ApproveButtonMouseClicked(evt);
            }
        });

        ReactivateButton.setText("Reactivate");
        ReactivateButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReactivateButtonMouseClicked(evt);
            }
        });

        SuspendButton.setText("Deactivate");
        SuspendButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SuspendButtonMouseClicked(evt);
            }
        });
        SuspendButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SuspendButtonActionPerformed(evt);
            }
        });

        DeleteButton.setText("Delete");
        DeleteButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DeleteButtonMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69)
                .addComponent(UserManagement)
                .addGap(55, 55, 55)
                .addComponent(Transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(AccountApproval, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(Settings, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 70, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jButton1)
                .addGap(66, 66, 66)
                .addComponent(ApproveButton)
                .addGap(30, 30, 30)
                .addComponent(ReactivateButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(SuspendButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DeleteButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(RejectButton)
                .addGap(56, 56, 56)
                .addComponent(LogOutButton)
                .addGap(45, 45, 45))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Name)
                        .addGap(206, 206, 206)
                        .addComponent(TotalNotificationCount))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(246, 246, 246)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LogOutButton)
                    .addComponent(jButton1)
                    .addComponent(RejectButton)
                    .addComponent(ApproveButton)
                    .addComponent(SuspendButton)
                    .addComponent(DeleteButton)
                    .addComponent(ReactivateButton))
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

    private void AccountApprovalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountApprovalMouseClicked
    new GMAccountApproval(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_AccountApprovalMouseClicked

    private void TransactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionMouseClicked
    new GMTransactionsList(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_TransactionMouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
    new GMHome(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void UserManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserManagementMouseClicked
new GMUserManagement(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_UserManagementMouseClicked

    private void SettingsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_SettingsMouseEntered

    private void SettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsMouseClicked
new GMSettings(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_SettingsMouseClicked

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

    private void EmployeesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmployeesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EmployeesActionPerformed

    private void PreDistrictActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PreDistrictActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PreDistrictActionPerformed

    private void PreRoadNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PreRoadNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PreRoadNoActionPerformed

    private void SuspendButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SuspendButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SuspendButtonActionPerformed

    private void SaveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveMouseClicked


        try {
    // Get all field values from the form
    String firstName = FirstName.getText().trim();
    String lastName = LastName.getText().trim();
    String accountType = AccountType.getSelectedItem().toString();
    String profession = Profession.getSelectedItem().toString();
    String education = Education.getSelectedItem().toString();
    String phoneNumber = PhoneNumber.getText().trim();
    String emailAddress = EmailAddress.getText().trim();

    String presentAddress = PreHouseNo.getText().trim();
    String presentRoadNo = PreRoadNo.getText().trim();
    String presentThana = PreThana.getText().trim();
    String presentDivision = PreDivision.getText().trim();
    String presentDistrict = PreDistrict.getText().trim();
    String presentPostCode = PrePostCode.getText().trim();

    // Open database connection


    // SQL query to update user profile
    String sql = "UPDATE users SET first_name = ?, last_name = ?, account_type = ?, " +
                 "present_address = ?, present_road_no = ?, present_thana = ?, present_division = ?, present_district = ?, present_post_code = ?, " +
                 "profession = ?, education = ?, phone_number = ?, email_address = ? " +
                 "WHERE user_id = ?";

    PreparedStatement pst = Con.prepareStatement(sql);

    // Set parameters
    pst.setString(1, firstName);
    pst.setString(2, lastName);
    pst.setString(3, accountType);
    pst.setString(4, presentAddress);
    pst.setString(5, presentRoadNo);
    pst.setString(6, presentThana);
    pst.setString(7, presentDivision);
    pst.setString(8, presentDistrict);
    pst.setString(9, presentPostCode);
    pst.setString(10, profession);
    pst.setString(11, education);
    pst.setString(12, phoneNumber);
    pst.setString(13, emailAddress);
    pst.setString(14, clickedUserId); // Use the user_id to identify the row

    // Execute profile update
    int rows = pst.executeUpdate();


// Update flag based on UserFlag checkbox state
String flagUpdate;
if (UserFlag.isSelected()) {
    flagUpdate = "UPDATE users SET flag = 'Suspicious' WHERE user_id = ?";
} else {
    flagUpdate = "UPDATE users SET flag = 'Normal' WHERE user_id = ?";
}
PreparedStatement flagStmt = Con.prepareStatement(flagUpdate);
flagStmt.setString(1, clickedUserId);
flagStmt.executeUpdate();
flagStmt.close();


    

    // Show success or error message
    if (rows > 0) {
        
        String fetchDetailsQuery = "SELECT user_id from users WHERE user_id = ?";
            PreparedStatement pstFetch = Con.prepareStatement(fetchDetailsQuery);
            pstFetch.setString(1, clickedUserId);
            ResultSet rs = pstFetch.executeQuery();

            if (rs.next()) {
                String userId = rs.getString("user_id");

                // Step 3: Delete matching request row
                    String deleteRequestQuery = "DELETE FROM request WHERE user_id = ? AND request_status = 'Pending'";
                    PreparedStatement pstDelete = Con.prepareStatement(deleteRequestQuery);
                    pstDelete.setString(1, userId);
                    pstDelete.executeUpdate();
                    pstDelete.close();
                    
                    String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, clickedUserId);
            pstmt.setString(2, "Your profile Modification has been performed.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
            }

            rs.close();
            pstFetch.close();
        
       
                SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
         JOptionPane.showMessageDialog(this, "Profile modification successful.");
        
    } else {
        JOptionPane.showMessageDialog(this, "No record updated. Please check user ID.");
    }

    // Go back to profile page
    new GMUserProfile(Con, userId, clickedUserId, UserModify.this).setVisible(true);
    this.dispose();

} catch (SQLException ex) {
    Logger.getLogger(UserModify.class.getName()).log(Level.SEVERE, null, ex);
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
    JOptionPane.showMessageDialog(this, "Error updating profile: " + ex.getMessage());
    
}

         

    }//GEN-LAST:event_SaveMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
new GMUserProfile(Con, userId, clickedUserId, UserModify.this).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void RejectButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RejectButtonMouseClicked
    try {
        String userId = UserId.getText(); // Fetch the user_id from the UserId text field
  // Step 1: Update status only if currently 'requested'
        String updateQuery = "UPDATE users SET status = 'rejected' WHERE user_id = ? AND status = 'requested'";
        PreparedStatement pst = Con.prepareStatement(updateQuery);
        pst.setString(1, userId.trim()); // trim just in case

        int affectedRows = pst.executeUpdate();
        pst.close();

        if (affectedRows > 0) {
            // Step 2: Delete the request entry
            String deleteQuery = "DELETE FROM request WHERE user_id = ?";
            PreparedStatement deletePst = Con.prepareStatement(deleteQuery);
            deletePst.setString(1, userId.trim());
            deletePst.executeUpdate();
            deletePst.close();

            
            SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                JOptionPane.showMessageDialog(this, "User has been rejected and request removed successfully.");
                        
        } else {
           
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(this, "User not found or not in 'requested' state.");
        }
    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error accepting user: " + e.getMessage());
    }

       // TODO add your handling code here:
    }//GEN-LAST:event_RejectButtonMouseClicked

    private void ApproveButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApproveButtonMouseClicked
  try {
    String userId = UserId.getText().trim(); // Use the userId from field

    // Step 1: Update status
    String updateQuery = "UPDATE users SET status = 'accepted' WHERE user_id = ? AND status = 'requested'";
    PreparedStatement pst = Con.prepareStatement(updateQuery);
    pst.setString(1, userId);
    int affectedRows = pst.executeUpdate();
    pst.close();

    if (affectedRows > 0) {
        // Step 2: Delete from request table
        String deleteQuery = "DELETE FROM request WHERE user_id = ?";
        PreparedStatement deletePst = Con.prepareStatement(deleteQuery);
        deletePst.setString(1, userId);
        deletePst.executeUpdate();
        deletePst.close();

        // Step 3: Fetch user name and last_name
        String nameQuery = "SELECT username, first_name, last_name FROM users WHERE user_id = ?";
        PreparedStatement namePst = Con.prepareStatement(nameQuery);
        namePst.setString(1, userId);
        ResultSet rs = namePst.executeQuery();

        if (rs.next()) {
            String fullName = rs.getString("username");
            String lastName = rs.getString("last_name");

            // Generate Checkbook Number
            String checkbookNumber = generateCheckbookNumber(userId, lastName);

            // Generate Checkbook Pages
            String pages = generateCheckbookPages(checkbookNumber);

            // Step 4: Insert into card_checkbook
            String insertQuery = "INSERT INTO card_checkbook (user_id, user_name, checkbook_number, pages, remaining_checkbook_pages) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement insertPst = Con.prepareStatement(insertQuery);
            insertPst.setString(1, userId);
            insertPst.setString(2, fullName);
            insertPst.setString(3, checkbookNumber);
            insertPst.setString(4, pages);
            insertPst.setInt(5, 25);
            insertPst.executeUpdate();
            insertPst.close();
        }

        rs.close();
        namePst.close();

        
        SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                JOptionPane.showMessageDialog(this, "User approved and checkbook initialized successfully.");
        
        String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, clickedUserId);
            pstmt.setString(2, "Your account request has been approved.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
        
    } else {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "User not found or not in 'requested' state.");
    }
} catch (SQLException e) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error accepting user: " + e.getMessage());
}

        // TODO add your handling code here:
    }//GEN-LAST:event_ApproveButtonMouseClicked

    private void SuspendButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SuspendButtonMouseClicked
    try {
        
        // Step 1: Update status only if currently 'requested'
        String updateQuery = "UPDATE users SET status = 'suspended' WHERE user_id = ? ";
        PreparedStatement pst = Con.prepareStatement(updateQuery);
        pst.setString(1, clickedUserId.trim()); // trim just in case

        int affectedRows = pst.executeUpdate();
        pst.close();

        if (affectedRows > 0) {            
            JOptionPane.showMessageDialog(this, "User has been suspended successfully.");

            String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, clickedUserId);
           
            SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                 pstmt.setString(2, "Your account has been suspended.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
            
        } else {
           
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(this, "User not found or not in 'requested' state.");
        }
    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error accepting user: " + e.getMessage());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_SuspendButtonMouseClicked

    private void ReactivateButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReactivateButtonMouseClicked
    try {
    // Step 1: Update status only if currently 'requested'
    String updateQuery = "UPDATE users SET status = 'Reactivated' WHERE user_id = ?";
    PreparedStatement pst = Con.prepareStatement(updateQuery);
    pst.setString(1, clickedUserId.trim());

    int affectedRows = pst.executeUpdate();
    pst.close();

    if (affectedRows > 0) {
        // Step 2: Delete the request entry
        String deleteQuery = "DELETE FROM request WHERE user_id = ? AND request_type = 'Reactivate'";
        PreparedStatement deletePst = Con.prepareStatement(deleteQuery);
        deletePst.setString(1, clickedUserId.trim());
        deletePst.executeUpdate();
        deletePst.close();

        
        SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                JOptionPane.showMessageDialog(this, "User has been reactivated successfully.");
        
        String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, clickedUserId);
            pstmt.setString(2, "Your account has been reactivated.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
        

    } else {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "User not found or not in 'requested' state.");
    }

} catch (SQLException e) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error accepting user: " + e.getMessage());
}

      // TODO add your handling code here:
    }//GEN-LAST:event_ReactivateButtonMouseClicked

    private void DeleteButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DeleteButtonMouseClicked
    try {
    
    int confirm = JOptionPane.showConfirmDialog(null, 
            "Are you sure you want to delete this User?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

    // Step 1: Delete the request entry for this user
    String deleteRequestQuery = "DELETE FROM request WHERE user_id = ?";
    PreparedStatement deleteRequestPst = Con.prepareStatement(deleteRequestQuery);
    deleteRequestPst.setString(1, clickedUserId);
    deleteRequestPst.executeUpdate();
    deleteRequestPst.close();

    // Step 2: Delete the user entry from the users table
    String deleteUserQuery = "DELETE FROM users WHERE user_id = ?";
    PreparedStatement deleteUserPst = Con.prepareStatement(deleteUserQuery);
    deleteUserPst.setString(1, clickedUserId);
    deleteUserPst.executeUpdate();
    deleteUserPst.close();

    // Step 3: Delete the user entry from the password table
    String deletePasswordQuery = "DELETE FROM password WHERE user_id = ?";
    PreparedStatement deletePasswordPst = Con.prepareStatement(deletePasswordQuery);
    deletePasswordPst.setString(1, clickedUserId);
    deletePasswordPst.executeUpdate();
    deletePasswordPst.close();
    
    int affectedRows = deleteRequestPst.executeUpdate();
    deleteRequestPst.close();
    if (affectedRows > 0) {
        // Step 2: Delete the request entry
        String deleteQuery = "DELETE FROM request WHERE user_id = ? AND request_type = 'Delete'";
        PreparedStatement deletePst = Con.prepareStatement(deleteQuery);
        deletePst.setString(1, clickedUserId.trim());
        deletePst.executeUpdate();
        deletePst.close();

       
        SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                 JOptionPane.showMessageDialog(this, "User has been deleted successfully.");

    } else {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "User not found or not in 'requested' state.");
    }

    JOptionPane.showMessageDialog(this, "User and associated data deleted successfully.");
    new NewUserReqList(Con, clickedUserId, UserModify.this).setVisible(true);
    this.dispose();
}} catch (SQLException e) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error deleting user data: " + e.getMessage());
}
     // TODO add your handling code here:
    }//GEN-LAST:event_DeleteButtonMouseClicked

    private void UsersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UsersMouseClicked
    new GMUserManagement(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_UsersMouseClicked

    private void EmployeesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EmployeesMouseClicked
    new GMEmpManagement(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_EmployeesMouseClicked

    private void UserFlagMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserFlagMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_UserFlagMouseClicked

    private void CheckbookReNewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckbookReNewActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CheckbookReNewActionPerformed

    private void EndorseAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EndorseAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EndorseAmountActionPerformed

    private void CheckbookReNewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CheckbookReNewMouseClicked
    String userId = this.clickedUserId;

    // Step 2: Fetch the remaining_checkbook_pages value from the 'card_checkbook' table
    String query = "SELECT remaining_checkbook_pages, checkbook_number, pages, used_pages FROM card_checkbook WHERE user_id = ?";
    
    try {
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, userId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            int remainingPages = rs.getInt("remaining_checkbook_pages");

            // Step 3: If remaining pages > 1, terminate the process
            if (remainingPages > 1) {
               
                SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(this, "User has more than one pages in his checkbook.");
                return;
            }

            // Step 4: Generate new checkbook number and pages
            String lastName = rs.getString("last_name");
            String checkbookNumber = generateCheckbookNumber(userId, lastName);
            String pages = generateCheckbookPages(checkbookNumber);

            // Step 5: Get the existing used_pages and split into an array
            String usedPages = rs.getString("used_pages");
            String[] usedPagesArray = usedPages != null ? usedPages.split(", ") : new String[0];
            
            // Step 6: Remove matching pages from the pages list
            StringBuilder updatedPages = new StringBuilder();
            String[] pagesArray = pages.split(", ");
            for (String page : pagesArray) {
                boolean foundMatch = false;
                for (String usedPage : usedPagesArray) {
                    if (page.equals(usedPage)) {
                        foundMatch = true;
                        break;
                    }
                }
                if (!foundMatch) {
                    if (updatedPages.length() > 0) {
                        updatedPages.append(", ");
                    }
                    updatedPages.append(page);
                }
            }

            // Step 7: If pages list has more than 1 entry, keep the first one only or it may be empty
            String finalPages = updatedPages.toString();
            if (finalPages.split(", ").length > 1) {
                finalPages = finalPages.split(", ")[0];  // Keep only the first page
            }

            // Step 8: Update the 'card_checkbook' table with new checkbook number and pages
            String updateQuery = "UPDATE card_checkbook SET checkbook_number = ?, pages = ?, remaining_checkbook_pages = remaining_checkbook_pages + 25 WHERE user_id = ?";
            PreparedStatement updatePst = Con.prepareStatement(updateQuery);
            updatePst.setString(1, checkbookNumber);
            updatePst.setString(2, finalPages);  // Updated pages
            updatePst.setString(3, userId);
            updatePst.executeUpdate();

            // Step 9: Provide feedback to the user
            
            SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                JOptionPane.showMessageDialog(this, "Checkbook renewed successfully.");
            
            String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, fetchedUserId);
            pstmt.setString(2, "Your checkbook renew successful.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
            
            // After successful update of checkbook_number, pages, and remaining_checkbook_pages
            String deleteQuery = "DELETE FROM request WHERE user_id = ? AND request_type = 'Checkbook'";
            try (PreparedStatement deletePst = Con.prepareStatement(deleteQuery)) {
           deletePst.setString(1, userId);
              deletePst.executeUpdate();
              System.out.println("Old request deleted successfully.");
            } catch (SQLException e) {
              e.printStackTrace();
             
             
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Request cleanup failed: " + e.getMessage());
                }


            // Step 10: Close the result set and statement
            rs.close();
            pst.close();
            updatePst.close();

        } else {
            
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "No checkbook found for the user.");
        }
       

    } catch (SQLException e) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Error renewing checkbook: " + e.getMessage());
        e.printStackTrace();
    }        // TODO add your handling code here:
    }//GEN-LAST:event_CheckbookReNewMouseClicked

    private void EndorseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EndorseMouseClicked
       try {
    // Step 1: Get and validate endorsement amount
    String amountText = EndorseAmount.getText().trim();
    double endorseAmount;

    try {
        endorseAmount = Double.parseDouble(amountText);
        if (endorseAmount < 1000 || endorseAmount > 12000) {
            
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(null, "Endorsement amount must be between 1000 and 12000!");
            return;
        }
    } catch (NumberFormatException nfe) {
       
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(null, "Please enter a valid number for endorsement amount.");
        return;
    }

    // Step 2: Get user details directly from the page
    String userId = UserId.getText().trim();         
    String userName = UserName.getText().trim();     
    String lastName = LastName.getText().trim();     

    if (userId.isEmpty() || userName.isEmpty() || lastName.isEmpty()) {
       
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(null, "User details are missing on the page!");
        return;
    }

    // Step 3: Generate endorsement ID
    String endorsementId = generateEndorsementId(userId, lastName);

    // Step 4: Get current date and time
    java.util.Date now = new java.util.Date();
    String endorsementDate = new java.text.SimpleDateFormat("yyyy-MM-dd").format(now);
    String endorsementTime = new java.text.SimpleDateFormat("HH:mm:ss").format(now);

    // Step 4.1: Calculate expire_date
    java.util.Calendar calendar = java.util.Calendar.getInstance();
    calendar.setTime(now);

    int currentYear = calendar.get(java.util.Calendar.YEAR);
    int currentMonth = calendar.get(java.util.Calendar.MONTH); // 0 = Jan, 5 = June

    // If after June (month > 5), use next year's Dec 31; else, this year's Dec 31
    if (currentMonth > 5) {
        calendar.set(java.util.Calendar.YEAR, currentYear + 1);
    }
    calendar.set(java.util.Calendar.MONTH, java.util.Calendar.DECEMBER);
    calendar.set(java.util.Calendar.DAY_OF_MONTH, 31);

    String expireDate = new java.text.SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());

    // Step 5: Fetch previous non-expired remaining balances and store them temporarily
    double previousRemaining = 0.0;
    String selectSQL = "SELECT SUM(remaining_endorsement_balance) AS total_remaining " +
                   "FROM endorsement " +
                   "WHERE user_id = ? AND expire_date >= CURDATE()";


    try (PreparedStatement selectStmt = Con.prepareStatement(selectSQL)) {
        selectStmt.setString(1, userId);
        try (ResultSet rs = selectStmt.executeQuery()) {
            if (rs.next()) {
                previousRemaining = rs.getDouble("total_remaining");
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error fetching previous balances: " + ex.getMessage());
        return; // Early exit on failure to fetch previous balance
    }

    // Step 6: Set previous balances to 0.00 BEFORE inserting new endorsement
    String updateSQL = "UPDATE endorsement SET remaining_endorsement_balance = 0.00 " +
                       "WHERE user_id = ? AND expire_date >= CURDATE()";

    try (PreparedStatement updateStmt = Con.prepareStatement(updateSQL)) {
        updateStmt.setString(1, userId);
        updateStmt.executeUpdate();
    } catch (Exception ex) {
        ex.printStackTrace();
       
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(null, "Error resetting previous balances: " + ex.getMessage());
        return; // Early exit on failure to reset previous balances
    }

    // Step 7: Insert new endorsement with updated total balance (old + new endorsement)
    double newTotalBalance = previousRemaining + endorseAmount;

    String insertSQL = "INSERT INTO endorsement " +
            "(endorsement_id, user_name, endorsement_date, endorsement_time, endorsement_amount, used_amount, user_id, remaining_endorsement_balance, expire_date) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement insertStmt = Con.prepareStatement(insertSQL)) {
        insertStmt.setString(1, endorsementId);
        insertStmt.setString(2, userName);
        insertStmt.setString(3, endorsementDate);
        insertStmt.setString(4, endorsementTime);
        insertStmt.setDouble(5, endorseAmount);
        insertStmt.setDouble(6, 0.0); // used amount = 0
        insertStmt.setString(7, userId);
        insertStmt.setDouble(8, newTotalBalance);
        insertStmt.setString(9, expireDate);

        int insertRows = insertStmt.executeUpdate();

        if (insertRows > 0) {
            JOptionPane.showMessageDialog(null, "New endorsement added and previous valid balances reset.");
            
            String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, clickedUserId);
           
            SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                 pstmt.setString(2, "Your endorsement has been performed.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
            
        } else {
            
            SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(null, "Failed to insert new endorsement.");
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(null, "An error occurred during endorsement insertion: " + ex.getMessage());
    }

} catch (Exception e) {
    e.printStackTrace();
    
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(null, "An unexpected error occurred: " + e.getMessage());
}


   // TODO add your handling code here:
    }//GEN-LAST:event_EndorseMouseClicked

    private void CardIssueMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_CardIssueMouseClicked

    try {
    // 1. Fetch request for clicked user
    String requestQuery = "SELECT request_id, request_type FROM request WHERE user_id = ? AND request_type IN ('Credit Card', 'Debit Card', 'Both')";
    PreparedStatement requestStmt = Con.prepareStatement(requestQuery);
    requestStmt.setString(1, clickedUserId);  // Set the user_id in the query
    ResultSet rs = requestStmt.executeQuery();

    if (!rs.next()) {
       
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
         JOptionPane.showMessageDialog(this, "No valid card request found for this user.");
        return;
    }

    String requestId = rs.getString("request_id");  // Store the request_id
    String requestType = rs.getString("request_type");  // Store the request_type
    rs.close();
    requestStmt.close();

    // Get the selected card type from the ComboBox
    String selectedCard = Card.getSelectedItem().toString().trim(); // 'Card' is the name of the ComboBox

    // Check if selectedCard and requestType are non-null and match conditions
    if (selectedCard == null || requestType == null || 
        (!requestType.trim().equalsIgnoreCase(selectedCard.trim()) && !requestType.trim().equalsIgnoreCase("Both"))) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "This is not the user requested card.");
        return;
    }

    // 3. Get card_status and user balance
    String cardStatusQuery = "SELECT card_status FROM card_checkbook WHERE user_id = ?";
    PreparedStatement cardStatusStmt = Con.prepareStatement(cardStatusQuery);
    cardStatusStmt.setString(1, clickedUserId);
    ResultSet rs2 = cardStatusStmt.executeQuery();

    String existingCardStatus = null;
    if (rs2.next()) {
        existingCardStatus = rs2.getString("card_status");
    }
    rs2.close();
    cardStatusStmt.close();

    PreparedStatement balanceStmt = Con.prepareStatement("SELECT balance FROM users WHERE user_id = ?");
    balanceStmt.setString(1, clickedUserId);
    ResultSet rs3 = balanceStmt.executeQuery();
    double userBalance = 0.0;
    if (rs3.next()) {
        userBalance = rs3.getDouble("balance");
    }
    rs3.close();
    balanceStmt.close();

    // Card data generation method
    String currentTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HHmmss"));
    String last4UserId = clickedUserId.length() >= 4 ? clickedUserId.substring(clickedUserId.length() - 4) : clickedUserId;
    String last4RequestId = requestId.length() >= 4 ? requestId.substring(requestId.length() - 4) : requestId;
    String random4Digits = String.format("%04d", new Random().nextInt(10000));

    // Dates
    YearMonth expiry = YearMonth.now().plusYears(10);
    String expiryFormatted = expiry.format(DateTimeFormatter.ofPattern("MM/yy"));

    // CVVs
    String creditCvc = String.format("%03d", new Random().nextInt(1000));
    String debitCvc = String.format("%03d", new Random().nextInt(1000));
    while (debitCvc.equals(creditCvc)) {
        debitCvc = String.format("%03d", new Random().nextInt(1000));
    }

    // Card Numbers
    String debitCardNumber = currentTime + last4UserId + random4Digits + last4RequestId;
    String creditCardNumber = currentTime + last4RequestId + random4Digits + last4UserId;
    if (debitCardNumber.equals(creditCardNumber)) {
        creditCardNumber = creditCardNumber.substring(0, creditCardNumber.length() - 4) + currentTime;
    }

    // 4. Processing based on request_type
    String updateCardQuery = "UPDATE card_checkbook SET card_status = ?, card_number = ?, card_cvc = ?, card_expiry_date = ?, card_balance = ?, credit_card_number = ?, credit_card_cvc = ?, credit_card_expiry = ?, card_limit = ? WHERE user_id = ?";
    PreparedStatement updateCardStmt = Con.prepareStatement(updateCardQuery);

    String newStatus = requestType.equals("Both") ? "Both" :
        existingCardStatus == null || existingCardStatus.isEmpty() ? requestType :
        !existingCardStatus.equalsIgnoreCase(requestType) ? "Both" : requestType;

    if (existingCardStatus != null && existingCardStatus.equalsIgnoreCase(requestType) && !requestType.equalsIgnoreCase("Both")) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "User already has this card type issued.");
        return;
    }

    // Now handle the card status update logic
    if ("Both".equalsIgnoreCase(requestType)) {
        updateCardStmt.setString(1, "Both");
        updateCardStmt.setString(2, debitCardNumber);
        updateCardStmt.setString(3, debitCvc);
        updateCardStmt.setString(4, expiryFormatted);
        updateCardStmt.setDouble(5, userBalance);
        updateCardStmt.setString(6, creditCardNumber);
        updateCardStmt.setString(7, creditCvc);
        updateCardStmt.setString(8, expiryFormatted);
        updateCardStmt.setDouble(9, 1000000.00); // Example credit card balance
        updateCardStmt.setString(10, clickedUserId);
    } else if ("Credit Card".equalsIgnoreCase(requestType)) {
        if ("Debit Card".equalsIgnoreCase(existingCardStatus)) {
            updateCardStmt.setString(1, "Both");
        } else {
            updateCardStmt.setString(1, "Credit Card");
        }
        updateCardStmt.setString(2, null);
        updateCardStmt.setString(3, null);
        updateCardStmt.setString(4, null);
        updateCardStmt.setNull(5, Types.DOUBLE);
        updateCardStmt.setString(6, creditCardNumber);
        updateCardStmt.setString(7, creditCvc);
        updateCardStmt.setString(8, expiryFormatted);
        updateCardStmt.setDouble(9, 1000000.00); // Example credit card balance
        updateCardStmt.setString(10, clickedUserId);
    } else if ("Debit Card".equalsIgnoreCase(requestType)) {
        if ("Credit Card".equalsIgnoreCase(existingCardStatus)) {
            updateCardStmt.setString(1, "Both");
        } else {
            updateCardStmt.setString(1, "Debit Card");
        }
        updateCardStmt.setString(2, debitCardNumber);
        updateCardStmt.setString(3, debitCvc);
        updateCardStmt.setString(4, expiryFormatted);
        updateCardStmt.setDouble(5, userBalance);
        updateCardStmt.setString(6, null);
        updateCardStmt.setString(7, null);
        updateCardStmt.setString(8, null);
        updateCardStmt.setNull(9, Types.DOUBLE);
        updateCardStmt.setString(10, clickedUserId);
    }

    int rowsUpdated = updateCardStmt.executeUpdate();
    updateCardStmt.close();

    if (rowsUpdated > 0) {
        
        SoundPlayer soundPlayer = new SoundPlayer();
                soundPlayer.playSuccessSound(Con, userId);
                JOptionPane.showMessageDialog(this, "Card status updated successfully.");
        
        String sql1 = "INSERT INTO notification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";
        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, clickedUserId);
            pstmt.setString(2, "Your card request has been accepted. Go to profile and then card modify to set your card password.");

            int rowsInserted = pstmt.executeUpdate();
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
        
        // Call the delete request method to delete the request after the card is issued
        deleteRequestById(requestId);  // Call the method to delete the request
    } else {
        
        SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "Failed to update card status.");
    }

} catch (Exception e) {
    e.printStackTrace();
    
    SoundPlayer soundPlayer = new SoundPlayer();
        soundPlayer.playErrorSound(Con, userId);
        JOptionPane.showMessageDialog(this, "An error occurred: " + e.getMessage());
}






        // TODO add your handling code here:
    }//GEN-LAST:event_CardIssueMouseClicked

    private void SaveMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_SaveMouseEntered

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
            java.util.logging.Logger.getLogger(UserModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
             //   new UserModify().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AccountApproval;
    private javax.swing.JComboBox<String> AccountType;
    private javax.swing.JButton ApproveButton;
    private javax.swing.JLabel BloodGroup;
    private javax.swing.JComboBox<String> Card;
    private javax.swing.JButton CardIssue;
    private javax.swing.JLabel CardType;
    private javax.swing.JButton CheckbookReNew;
    private javax.swing.JLabel DOB;
    private javax.swing.JButton DeleteButton;
    private javax.swing.JLabel District;
    private javax.swing.JLabel Division;
    private javax.swing.JComboBox<String> Education;
    private javax.swing.JTextField EmailAddress;
    private javax.swing.JButton Employees;
    private javax.swing.JButton Endorse;
    private javax.swing.JTextField EndorseAmount;
    private javax.swing.JLabel FathersName;
    private javax.swing.JTextField FirstName;
    private javax.swing.JLabel Home;
    private javax.swing.JLabel HouseNumber;
    private javax.swing.JTextField LastName;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JLabel MothersName;
    private javax.swing.JLabel Name;
    private javax.swing.JTextField PhoneNumber;
    private javax.swing.JLabel Post;
    private javax.swing.JTextField PreDistrict;
    private javax.swing.JTextField PreDivision;
    private javax.swing.JTextField PreHouseNo;
    private javax.swing.JTextField PrePostCode;
    private javax.swing.JTextField PreRoadNo;
    private javax.swing.JTextField PreThana;
    private javax.swing.JComboBox<String> Profession;
    private javax.swing.JButton ReactivateButton;
    private javax.swing.JButton RejectButton;
    private javax.swing.JLabel RoadNumber;
    private javax.swing.JButton Save;
    private javax.swing.JLabel Settings;
    private javax.swing.JButton SuspendButton;
    private javax.swing.JLabel Thana;
    private javax.swing.JLabel TotalNotificationCount;
    private javax.swing.JLabel Transaction;
    private javax.swing.JCheckBox UserFlag;
    private javax.swing.JLabel UserId;
    private javax.swing.JLabel UserManagement;
    private javax.swing.JLabel UserName;
    private javax.swing.JButton Users;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
