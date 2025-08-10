/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bankingsystem.user;

import com.bankingsystem.GeneralManager.*;
import com.bankingsystem.auth.LoginPage;
import com.bankingsystem.auth.PasswordChange;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class ProfileModify extends javax.swing.JFrame {

     private Connection Con;
    private String userId;
   /**
     * Creates new form AdminDashboard
     */
    public ProfileModify(Connection con, String userId) {
        this.userId = userId;
        this.Con = con;


        initComponents();
        loadUserName(userId);
        loadUserProfile(userId);
        generateRequestId(userId);
        loadUserProfile(userId);
        generateRequestId(userId);
    }
    private String clickedUserName;

       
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

private void loadUserProfile(String userId) {
    try {
        // Fetch user data from the 'users' table using user_id
        String userQuery = "SELECT * FROM users WHERE user_id = ?";
        PreparedStatement userStmt = Con.prepareStatement(userQuery);
        userStmt.setString(1, userId); // corrected from username to userId
        ResultSet rs = userStmt.executeQuery();

        if (rs.next()) {
            this.userId = rs.getString("user_id");
            this.clickedUserName = rs.getString("username");

            FirstName.setText(rs.getString("first_name"));
            LastName.setText(rs.getString("last_name"));
            FathersName.setText(rs.getString("fathers_name"));
            MothersName.setText(rs.getString("mothers_name"));
            DOB.setText(rs.getString("dob"));
            BloodGroup.setText(rs.getString("blood_group"));
            PhoneNumber.setText(rs.getString("phone_number"));
            Email.setText(rs.getString("email_address"));
            UserId.setText(this.userId);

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
            District.setText(rs.getString("permanent_district"));
            Division.setText(rs.getString("permanent_division"));
            Post.setText(rs.getString("permanent_post_code"));
        }

        rs.close();
        userStmt.close();

        // Fetch card/checkbook data
        if (userId != null && !userId.isEmpty()) {
            String cardQuery = "SELECT card_status, checkbook_number FROM card_checkbook WHERE user_id = ?";
            PreparedStatement cardStmt = Con.prepareStatement(cardQuery);
            cardStmt.setString(1, userId);
            ResultSet cardRs = cardStmt.executeQuery();

            if (cardRs.next()) {
                String cardStatus = cardRs.getString("card_status");
                String checkbookNumber = cardRs.getString("checkbook_number");

                // Example: set to some label or field if available
                // CardStatus.setText(cardStatus);
                // CheckbookNumber.setText(checkbookNumber);
            }

            cardRs.close();
            cardStmt.close();
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading user profile: " + e.getMessage());
        e.printStackTrace();
    }
}

    public static String generateRequestId(String userId) {
    String prefix = "RQ";
    String time = new SimpleDateFormat("HHmmss").format(new Date());
    String last4 = userId.length() >= 4 ? userId.substring(userId.length() - 4) : userId;
    String hex = String.format("%04X", (int) (Math.random() * 0x10000));
    return prefix + time + last4 + hex;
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
        Notification = new javax.swing.JLabel();
        Transaction = new javax.swing.JLabel();
        PasswordChange = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        PhoneNumber = new javax.swing.JTextField();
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
        Save = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        CardType = new javax.swing.JComboBox<>();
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
        Education = new javax.swing.JComboBox<>();
        Profession = new javax.swing.JComboBox<>();
        ReNewCheckbook = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Modification = new javax.swing.JTextArea();
        ModifySubmit = new javax.swing.JButton();
        FirstName = new javax.swing.JLabel();
        LastName = new javax.swing.JLabel();
        Email = new javax.swing.JLabel();
        AccountType = new javax.swing.JLabel();
        Req = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        Name = new javax.swing.JLabel();
        SuspendButton = new javax.swing.JButton();
        DeleteButton = new javax.swing.JButton();
        ReactivateButton = new javax.swing.JButton();
        Transactions1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(820, 709));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("User Dashboard");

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

        Notification.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Notification.setText("Notifications");
        Notification.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        Notification.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                NotificationMouseClicked(evt);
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

        PasswordChange.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PasswordChange.setText("Password Reset");
        PasswordChange.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        PasswordChange.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PasswordChangeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PasswordChangeMouseEntered(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(153, 173, 180));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setText("First Name :");

        jLabel4.setText("Date Of Birth :");

        jLabel6.setText("Phone Number");

        jLabel7.setText("E-mail Address");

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
        jLabel32.setText("Personal Details");

        jLabel33.setText("Blood Group");

        jLabel34.setText("Profession");

        jLabel35.setText("Education :");

        Save.setText("Save");
        Save.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SaveMouseClicked(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("Card");

        CardType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Credit Card", "Debit Card" }));
        CardType.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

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

        ReNewCheckbook.setText("Re-new Checkbook");
        ReNewCheckbook.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReNewCheckbookMouseClicked(evt);
            }
        });

        Modification.setColumns(20);
        Modification.setRows(5);
        jScrollPane1.setViewportView(Modification);

        ModifySubmit.setText("Submit");
        ModifySubmit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ModifySubmitMouseClicked(evt);
            }
        });
        ModifySubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ModifySubmitActionPerformed(evt);
            }
        });

        FirstName.setText(":");

        LastName.setText(":");

        Email.setText(":");

        AccountType.setText(":");

        Req.setText("Request");
        Req.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReqMouseClicked(evt);
            }
        });

        jButton2.setText("Set Password");
        jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton2MouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Check book");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel32)
                            .addComponent(jLabel29)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel14)
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addComponent(jLabel15)
                                            .addGap(23, 23, 23)
                                            .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jLabel28))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel16)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(31, 31, 31)
                                    .addComponent(jLabel19)
                                    .addGap(51, 51, 51)
                                    .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                    .addComponent(jLabel20)
                                    .addGap(42, 42, 42)
                                    .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel21)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(31, 31, 31)
                                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel22)
                                        .addComponent(jLabel23))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(HouseNumber)
                                        .addComponent(District))
                                    .addGap(116, 116, 116)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel24)
                                        .addComponent(jLabel25))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Division)
                                        .addComponent(RoadNumber))
                                    .addGap(123, 123, 123)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel26))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Thana)
                                        .addComponent(Post))))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel33)
                                    .addComponent(jLabel4)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel31)
                                                .addGap(18, 18, 18))
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(jLabel35, javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel30, javax.swing.GroupLayout.Alignment.LEADING))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(MothersName, javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(FathersName))
                                            .addComponent(DOB)
                                            .addComponent(BloodGroup)))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(99, 99, 99)
                                        .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel10)
                                            .addComponent(jLabel34)
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(jLabel9)))
                                        .addGap(24, 24, 24)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(UserId)
                                            .addComponent(LastName)
                                            .addComponent(AccountType)))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addGap(18, 18, 18)
                                        .addComponent(Email))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addGap(18, 18, 18)
                                        .addComponent(PhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(28, 28, 28)
                                .addComponent(FirstName))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(CardType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(ReNewCheckbook)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(Req)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton2)))
                                .addGap(211, 211, 211)
                                .addComponent(Save))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 619, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(ModifySubmit)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(FirstName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(FathersName)
                            .addComponent(jLabel30))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(MothersName)
                            .addComponent(jLabel31))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(DOB)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BloodGroup)
                            .addComponent(jLabel33))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel35, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(PhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jLabel3)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addComponent(jLabel9)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel8))
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(LastName)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addGap(28, 28, 28)
                                            .addComponent(UserId)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(AccountType))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel34)
                                    .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(Email)))
                    .addComponent(jLabel32))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel15)
                                    .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel16)
                                    .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel19)
                                .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel20)
                                    .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel21)
                                    .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel17)
                                .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel28)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel22)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel23))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(HouseNumber)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(District))))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addComponent(jLabel24)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jLabel25))
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addComponent(RoadNumber)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(Division))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                    .addComponent(Thana)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(Post))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                    .addComponent(jLabel26)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jLabel27))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel29)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CardType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(Req)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(ReNewCheckbook)
                    .addComponent(Save))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ModifySubmit))
                .addGap(52, 52, 52))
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
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        Name.setText(":");

        SuspendButton.setBackground(new java.awt.Color(255, 153, 153));
        SuspendButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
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

        DeleteButton.setBackground(new java.awt.Color(255, 102, 102));
        DeleteButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        DeleteButton.setText("Request Delete");
        DeleteButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DeleteButtonMouseClicked(evt);
            }
        });

        ReactivateButton.setBackground(new java.awt.Color(153, 255, 153));
        ReactivateButton.setText("Reactivation Reqeust");
        ReactivateButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ReactivateButtonMouseClicked(evt);
            }
        });

        Transactions1.setBackground(new java.awt.Color(255, 255, 255));
        Transactions1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Transactions1.setForeground(new java.awt.Color(153, 173, 180));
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
                .addGap(71, 71, 71)
                .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68)
                .addComponent(Notification, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addComponent(Transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72)
                .addComponent(Transactions1)
                .addGap(57, 57, 57)
                .addComponent(PasswordChange)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jButton1)
                .addGap(107, 107, 107)
                .addComponent(ReactivateButton)
                .addGap(18, 18, 18)
                .addComponent(SuspendButton)
                .addGap(18, 18, 18)
                .addComponent(DeleteButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LogOutButton)
                .addGap(64, 64, 64))
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Name))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(300, 300, 300)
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
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Notification)
                    .addComponent(Transaction)
                    .addComponent(PasswordChange)
                    .addComponent(Home)
                    .addComponent(Transactions1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LogOutButton)
                    .addComponent(jButton1)
                    .addComponent(SuspendButton)
                    .addComponent(DeleteButton)
                    .addComponent(ReactivateButton))
                .addGap(8, 8, 8))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void LogOutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogOutButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonActionPerformed

    private void TransactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionMouseClicked
    new GMTransactionsList(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_TransactionMouseClicked

    private void NotificationMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_NotificationMouseClicked
       new UserNotification(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_NotificationMouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
    new UserHome(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void PasswordChangeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordChangeMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_PasswordChangeMouseEntered

    private void PasswordChangeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordChangeMouseClicked
    new UserPasswordChange(Con, userId).setVisible(true);
     this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_PasswordChangeMouseClicked

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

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
    String profession = Profession.getSelectedItem().toString();
    String education = Education.getSelectedItem().toString();
    String phoneNumber = PhoneNumber.getText().trim();


    String presentAddress = PreHouseNo.getText().trim();
    String presentRoadNo = PreRoadNo.getText().trim();
    String presentThana = PreThana.getText().trim();
    String presentDivision = PreDivision.getText().trim();
    String presentDistrict = PreDistrict.getText().trim();
    String presentPostCode = PrePostCode.getText().trim();

    // Open database connection
    Connection con2 = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankingsystem", "root", "2024");

    // SQL query to update user profile
    String sql = "UPDATE users SET present_address = ?, present_road_no = ?, present_thana = ?, present_division = ?, present_district = ?, present_post_code = ?, " +
                 "profession = ?, education = ?, phone_number = ? " +
                 "WHERE user_id = ?";

    PreparedStatement pst = con2.prepareStatement(sql);

    // Set parameters
    pst.setString(1, presentAddress);
    pst.setString(2, presentRoadNo);
    pst.setString(3, presentThana);
    pst.setString(4, presentDivision);
    pst.setString(5, presentDistrict);
    pst.setString(6, presentPostCode);
    pst.setString(7, profession);
    pst.setString(8, education);
    pst.setString(9, phoneNumber);
    pst.setString(10, userId); // Use the user_id to identify the row

    // Execute profile update
    int rows = pst.executeUpdate();
    pst.close(); // Close first statement

// Update flag based on UserFlag checkbox state
String flagUpdate;

    con2.close(); // Close connection

    // Show success or error message
    if (rows > 0) {
        JOptionPane.showMessageDialog(this, "Profile modification successful.");
    } else {
        JOptionPane.showMessageDialog(this, "No record updated. Please check user ID.");
    }

    // Go back to profile page
    new UserProfile(Con, userId).setVisible(true);
    this.dispose();

} catch (SQLException ex) {
    Logger.getLogger(ProfileModify.class.getName()).log(Level.SEVERE, null, ex);
    JOptionPane.showMessageDialog(this, "Error updating profile: " + ex.getMessage());
}

         

    }//GEN-LAST:event_SaveMouseClicked

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
    new UserProfile(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void SuspendButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SuspendButtonMouseClicked
try {
        String userId = UserId.getText(); // Fetch the user_id from the UserId text field
// Step 1: Update status only if currently 'requested'
        String updateQuery = "UPDATE users SET status = 'suspended' WHERE user_id = ? ";
        PreparedStatement pst = Con.prepareStatement(updateQuery);
        pst.setString(1, userId.trim()); // trim just in case

        int affectedRows = pst.executeUpdate();
        pst.close();

        if (affectedRows > 0) {
            JOptionPane.showMessageDialog(this, "Your account has been suspended successfully.");
            
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error accepting user: " + e.getMessage());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_SuspendButtonMouseClicked

    private void ReactivateButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReactivateButtonMouseClicked
    try {
        // Fetch user_id (assuming it's already set or passed in)
        String userId = this.userId; // Adjust if necessary to get the userId

        // Check if a 'Reactivate' request already exists for this user
        String checkRequestQuery = "SELECT * FROM request WHERE user_id = ? AND request_type = 'Reactivate'";
        PreparedStatement checkRequestStmt = Con.prepareStatement(checkRequestQuery);
        checkRequestStmt.setString(1, userId);
        ResultSet rs = checkRequestStmt.executeQuery();

        // If a 'Reactivate' request already exists, terminate the process
        if (rs.next()) {
            JOptionPane.showMessageDialog(this, "A Reactivate request already exists for this user.");
            rs.close();
            checkRequestStmt.close();
            return; // Terminate the process if request already exists
        }
        rs.close();
        checkRequestStmt.close();

        // Generate a new request_id
        String requestId = generateRequestId(userId);

        // Insert the new 'Reactivate' request into the 'request' table
        String insertRequestQuery = "INSERT INTO request (request_id, request_type, request_date, request_time, request_status, flag, user_id) " +
                                    "VALUES (?, 'Reactivate', ?, ?, 'Pending', 'Normal', ?)";
        PreparedStatement insertRequestStmt = Con.prepareStatement(insertRequestQuery);

        // Set the values for the insert query
        insertRequestStmt.setString(1, requestId);
        insertRequestStmt.setString(2, new SimpleDateFormat("yyyy-MM-dd").format(new Date())); // current date
        insertRequestStmt.setString(3, new SimpleDateFormat("HH:mm:ss").format(new Date())); // current time
        insertRequestStmt.setString(4, userId); // user_id from fetched value

        // Execute the insert query
        int rowsInserted = insertRequestStmt.executeUpdate();
        if (rowsInserted > 0) {
            JOptionPane.showMessageDialog(this, "Reactivate request submitted successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Error submitting Reactivate request.");
        }

        insertRequestStmt.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error handling Reactivate request: " + e.getMessage());
        e.printStackTrace();
    }
    }//GEN-LAST:event_ReactivateButtonMouseClicked

    private void DeleteButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DeleteButtonMouseClicked
        String userId = this.userId;  // You might have the user_id passed to this method or fetched elsewhere

    try {
        // Step 2: Check if there's already a 'Delete' request for this user
        String checkRequestQuery = "SELECT * FROM request WHERE user_id = ? AND request_type = 'Delete'";
        PreparedStatement checkRequestStmt = Con.prepareStatement(checkRequestQuery);
        checkRequestStmt.setString(1, userId);
        ResultSet rs = checkRequestStmt.executeQuery();

        // Step 3: If a 'Delete' request exists, terminate the process
        if (rs.next()) {
            JOptionPane.showMessageDialog(this, "A delete request already exists for this user.");
            rs.close();
            checkRequestStmt.close();
            return;  // Terminate the process
        }

        // Step 4: Generate a new request ID since no 'Delete' request exists
        String requestId = generateRequestId(userId);

        // Step 5: Insert a new record in the 'request' table
        String insertRequestQuery = "INSERT INTO request (request_id, request_type, request_date, request_time, request_status, flag, user_id) "
                                    + "VALUES (?, 'Delete', ?, ?, 'Pending', 'Normal', ?)";
        PreparedStatement insertRequestStmt = Con.prepareStatement(insertRequestQuery);
        insertRequestStmt.setString(1, requestId);
        insertRequestStmt.setString(2, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));  // current date
        insertRequestStmt.setString(3, new SimpleDateFormat("HH:mm:ss").format(new Date()));  // current time
        insertRequestStmt.setString(4, userId);

        // Execute the insertion
        int rowsAffected = insertRequestStmt.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Delete request has been successfully submitted.");
        } else {
            JOptionPane.showMessageDialog(this, "Error submitting delete request.");
        }

        insertRequestStmt.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error processing delete request: " + e.getMessage());
        e.printStackTrace();
    }
    }//GEN-LAST:event_DeleteButtonMouseClicked

    private void ModifySubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModifySubmitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ModifySubmitActionPerformed

    private void ReNewCheckbookMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReNewCheckbookMouseClicked
     String userId = UserId.getText().trim(); // Assuming UserId is the JTextField showing current user ID
    if (userId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "User ID is missing.");
        return;
    }

    try {
        // Step 1: Fetch remaining_checkbook_pages from card_checkbook table
        String checkPagesQuery = "SELECT remaining_checkbook_pages FROM card_checkbook WHERE user_id = ?";
        PreparedStatement checkPagesStmt = Con.prepareStatement(checkPagesQuery);
        checkPagesStmt.setString(1, userId);
        ResultSet rs = checkPagesStmt.executeQuery();

        if (rs.next()) {
            int remainingPages = rs.getInt("remaining_checkbook_pages");

            // Step 2: If remaining pages > 1, terminate the process
            if (remainingPages > 1) {
                JOptionPane.showMessageDialog(this, "You still have more than 1 checkbook page. No need to renew.");
                return;
            }
        } else {
            JOptionPane.showMessageDialog(this, "No card checkbook found for the given user ID.");
            return;
        }

        rs.close();
        checkPagesStmt.close();

        // Step 3: Generate a new request ID
        String requestId = generateRequestId(userId);

        // Step 4: Get current date and time
        String requestDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String requestTime = new SimpleDateFormat("HH:mm:ss").format(new Date());

        // Step 5: Insert a new request into the request table
        String insertRequestQuery = "INSERT INTO request (request_id, request_type, request_date, request_time, request_status, flag, user_id, additional_note) " +
                                    "VALUES (?, 'Checkbook', ?, ?, 'Pending', 'Normal', ?, 'Re-new')";
        PreparedStatement insertStmt = Con.prepareStatement(insertRequestQuery);
        insertStmt.setString(1, requestId);
        insertStmt.setString(2, requestDate);
        insertStmt.setString(3, requestTime);
        insertStmt.setString(4, userId);

        int rows = insertStmt.executeUpdate();
        insertStmt.close();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Checkbook renewal request submitted successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to submit checkbook renewal request.");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        e.printStackTrace();
    }    // TODO add your handling code here:
    }//GEN-LAST:event_ReNewCheckbookMouseClicked

    private void ModifySubmitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ModifySubmitMouseClicked
    String userId = this.userId;  // Assuming 'clickedUserId' is already set

    // Step 2: Generate the unique request_id using the helper method
    String requestId = generateRequestId(userId);

    // Step 3: Fetch the value from the 'Modification' text area (directly)
    String modificationNote = Modification.getText();  // 'Modification' is the text area component name

    // Step 4: Prepare the SQL query to insert the new record into the 'request' table
    String query = "INSERT INTO request (request_id, request_type, additional_note, request_date, request_time, request_status, flag, user_id) "
                 + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    try {
        // Step 5: Prepare the statement and set parameters
        PreparedStatement pst = Con.prepareStatement(query);
        pst.setString(1, requestId);  // Insert the generated request ID
        pst.setString(2, "Modify");  // Static value for request_type
        pst.setString(3, modificationNote);  // Insert the value directly from 'Modification' text area
        pst.setString(4, new SimpleDateFormat("yyyy-MM-dd").format(new Date()));  // Current date (e.g., "2025-04-21")
        pst.setString(5, new SimpleDateFormat("HH:mm:ss").format(new Date()));  // Current time (e.g., "14:30:00")
        pst.setString(6, "Pending");  // Static value for request_status
        pst.setString(7, "Normal");  // Static value for flag
        pst.setString(8, userId);  // Insert the fetched user_id

        // Step 6: Execute the update
        int rowsAffected = pst.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Modification request submitted successfully.");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to submit the modification request.");
        }

        // Step 7: Close the statement
        pst.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error submitting modification request: " + e.getMessage());
        e.printStackTrace();
    }        // TODO add your handling code here:
    }//GEN-LAST:event_ModifySubmitMouseClicked

    private void Transactions1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Transactions1MouseClicked
    new UserProfile(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_Transactions1MouseClicked

    private void ReqMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ReqMouseClicked
    
       if (userId.isEmpty()) {
    JOptionPane.showMessageDialog(this, "User ID is missing.");
    return;
}

try {
    // Step 2: Check card_status in card_checkbook table for the given user_id
    String checkCardStatusQuery = "SELECT card_status FROM card_checkbook WHERE user_id = ?";
    PreparedStatement checkCardStmt = Con.prepareStatement(checkCardStatusQuery);
    checkCardStmt.setString(1, userId);
    ResultSet cardRs = checkCardStmt.executeQuery();

    if (cardRs.next()) {
        String cardStatus = cardRs.getString("card_status");

        // Step 3: Check if card_status is 'Both'
        if ("Both".equalsIgnoreCase(cardStatus)) {
            JOptionPane.showMessageDialog(this, "You have both of these cards issued.");
            cardRs.close();
            checkCardStmt.close();
            return; // End the process
        }

        // Step 3: Compare the selected card type with the card_status from card_checkbook table
        String selectedCardType = CardType.getSelectedItem().toString();

        // If the card status matches the selected card type, terminate the process
        if (cardStatus.equalsIgnoreCase(selectedCardType)) {
            JOptionPane.showMessageDialog(this, "You already have this card.");
            cardRs.close();
            checkCardStmt.close();
            return; // End the process
        }
    }
    cardRs.close();
    checkCardStmt.close();

    // Step 4: Check if any existing 'Card' request exists in the request table with selected card type
    String cardType = CardType.getSelectedItem().toString();
    String checkRequestQuery = "SELECT request_type FROM request WHERE user_id = ? AND request_type = ?";
    PreparedStatement checkReqStmt = Con.prepareStatement(checkRequestQuery);
    checkReqStmt.setString(1, userId);
    checkReqStmt.setString(2, cardType);
    ResultSet reqRs = checkReqStmt.executeQuery();

    if (reqRs.next()) {
        JOptionPane.showMessageDialog(this, "You already have a pending request for this card type.");
        return; // End the process
    }
    reqRs.close();
    checkReqStmt.close();

    // Step 5: Generate request ID
    String requestId = generateRequestId(userId);

    // Step 6: Get current date and time
    String requestDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    String requestTime = new SimpleDateFormat("HH:mm:ss").format(new Date());

    // Step 7: Fetch flag from users table
    String flag = null;
    String flagQuery = "SELECT flag FROM users WHERE user_id = ?";
    PreparedStatement flagStmt = Con.prepareStatement(flagQuery);
    flagStmt.setString(1, userId);
    ResultSet flagRs = flagStmt.executeQuery();
    if (flagRs.next()) {
        flag = flagRs.getString("flag");
    }
    flagRs.close();
    flagStmt.close();

    if (flag == null) flag = "N/A"; // fallback if not found

    // Step 8: Insert into request table
    String insertQuery = "INSERT INTO request (request_id, request_type, request_date, request_time, request_status, flag, user_id, additional_note) " +
                         "VALUES (?, ?, ?, ?, 'Pending', ?, ?, '')"; // Additional note is now empty
    PreparedStatement insertStmt = Con.prepareStatement(insertQuery);
    insertStmt.setString(1, requestId);
    insertStmt.setString(2, cardType); // Use the selected value of CardType for request_type
    insertStmt.setString(3, requestDate);
    insertStmt.setString(4, requestTime);
    insertStmt.setString(5, flag);
    insertStmt.setString(6, userId);

    int rows = insertStmt.executeUpdate();
    insertStmt.close();

    if (rows > 0) {
        JOptionPane.showMessageDialog(this, "Card request submitted successfully.");
    } else {
        JOptionPane.showMessageDialog(this, "Failed to submit card request.");
    }

} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
    e.printStackTrace();
}
            // TODO add your handling code here:
    }//GEN-LAST:event_ReqMouseClicked

    private void jButton2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton2MouseClicked
    String userId = UserId.getText().trim(); // Get user ID from the field

if (userId.isEmpty()) {
    JOptionPane.showMessageDialog(this, "User ID is missing.");
    return;
}

try {
    // Query to get the card_status from card_checkbook table
    String query = "SELECT card_status FROM card_checkbook WHERE user_id = ?";
    PreparedStatement pst = Con.prepareStatement(query);
    pst.setString(1, userId);
    ResultSet rs = pst.executeQuery();

    boolean validAccess = false;

    if (rs.next()) {
        String cardStatus = rs.getString("card_status");

        // Check for valid card status
        if ("Credit Card".equalsIgnoreCase(cardStatus) ||
            "Debit Card".equalsIgnoreCase(cardStatus) ||
            "Both".equalsIgnoreCase(cardStatus)) {
            validAccess = true;
        } else {
            JOptionPane.showMessageDialog(this, "No card found for you.");
        }}
    rs.close();
    pst.close();

    // Proceed only if valid
    if (validAccess) {
        CardPasswordMod cardPage = new CardPasswordMod(Con, userId);
        cardPage.setVisible(true);
        this.dispose(); // Close the current page
    }

} catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
}       // TODO add your handling code here:
    }//GEN-LAST:event_jButton2MouseClicked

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
            java.util.logging.Logger.getLogger(ProfileModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProfileModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProfileModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProfileModify.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
             //   new UserModify().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AccountType;
    private javax.swing.JLabel BloodGroup;
    private javax.swing.JComboBox<String> CardType;
    private javax.swing.JLabel DOB;
    private javax.swing.JButton DeleteButton;
    private javax.swing.JLabel District;
    private javax.swing.JLabel Division;
    private javax.swing.JComboBox<String> Education;
    private javax.swing.JLabel Email;
    private javax.swing.JLabel FathersName;
    private javax.swing.JLabel FirstName;
    private javax.swing.JLabel Home;
    private javax.swing.JLabel HouseNumber;
    private javax.swing.JLabel LastName;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JTextArea Modification;
    private javax.swing.JButton ModifySubmit;
    private javax.swing.JLabel MothersName;
    private javax.swing.JLabel Name;
    private javax.swing.JLabel Notification;
    private javax.swing.JLabel PasswordChange;
    private javax.swing.JTextField PhoneNumber;
    private javax.swing.JLabel Post;
    private javax.swing.JTextField PreDistrict;
    private javax.swing.JTextField PreDivision;
    private javax.swing.JTextField PreHouseNo;
    private javax.swing.JTextField PrePostCode;
    private javax.swing.JTextField PreRoadNo;
    private javax.swing.JTextField PreThana;
    private javax.swing.JComboBox<String> Profession;
    private javax.swing.JButton ReNewCheckbook;
    private javax.swing.JButton ReactivateButton;
    private javax.swing.JButton Req;
    private javax.swing.JLabel RoadNumber;
    private javax.swing.JButton Save;
    private javax.swing.JButton SuspendButton;
    private javax.swing.JLabel Thana;
    private javax.swing.JLabel Transaction;
    private javax.swing.JLabel Transactions1;
    private javax.swing.JLabel UserId;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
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
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
