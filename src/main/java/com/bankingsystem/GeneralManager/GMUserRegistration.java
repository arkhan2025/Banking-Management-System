/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bankingsystem.GeneralManager;
import com.bankingsystem.auth.*;
import java.sql.*;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;


// Get current date and time

// Example output: US14042025N141235

/**
 *
 * @author User
 */
public class GMUserRegistration extends javax.swing.JFrame {
    private Connection Con;
    private String userId;



 public String generateUserId(String fullName) {
    // Get current date and time
    SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
    String datePart = dateFormat.format(new Date());

    // Get the last letter of the full name
    String lastLetter = fullName.substring(fullName.length() - 1).toUpperCase();

    // Get current time in HHMMSS format
    SimpleDateFormat timeFormat = new SimpleDateFormat("HHmmss");
    String timePart = timeFormat.format(new Date());

    // Concatenate all parts
    return "US" + datePart + lastLetter + timePart;}


// Declare your form components
    // Format: yyyy-MM-dd
    // Format: yyyy-MM-dd
        public GMUserRegistration(Connection Con, String userId) {
        this.userId = userId;
        this.Con = Con;
        
        initComponents(); // This is where your GUI layout is usually built (NetBeans auto-generates this)
        loadAdminName(userId);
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
    // Then you have your SubmitButtonMouseClicked code here
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        Nationality = new javax.swing.JTextField();
        DateOfBirth = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        PreDivision = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        BloodGroup = new javax.swing.JComboBox<>();
        AccountType = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        Education = new javax.swing.JComboBox<>();
        PreRoadNo = new javax.swing.JTextField();
        PreHouseNo = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        Profession = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        EmeEmailAddress = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        PhoneNumber = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        EmailAddress = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        EmeNumber = new javax.swing.JTextField();
        PreDistrict = new javax.swing.JTextField();
        PreThana = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        ReTypePassword = new javax.swing.JPasswordField();
        ParDivision = new javax.swing.JTextField();
        ParRoadNo = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        ParHouseNo = new javax.swing.JTextField();
        Password = new javax.swing.JPasswordField();
        jLabel13 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        ParDistrict = new javax.swing.JTextField();
        UserName = new javax.swing.JTextField();
        PrePostCode = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        MothersName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        LastName = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        FathersName = new javax.swing.JTextField();
        FirstName = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        ParThana = new javax.swing.JTextField();
        ParPostCode = new javax.swing.JTextField();
        jLabel39 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        Home = new javax.swing.JLabel();
        UserManagement = new javax.swing.JLabel();
        Transaction = new javax.swing.JLabel();
        AccountApproval = new javax.swing.JLabel();
        Settings = new javax.swing.JLabel();
        TotalNotificationCount = new javax.swing.JLabel();
        Name = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        LogOutButton = new javax.swing.JButton();
        SubmitButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(153, 173, 180));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel30.setText("Emergency Number :");

        jLabel29.setText("E-mail Address :");

        jLabel28.setText("Phone Number :");

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setText("Contact");

        jLabel26.setText("Education :");

        jLabel25.setText("Profession :");

        jLabel24.setText("Blood Group :");

        jLabel23.setText("Nationality : ");

        jLabel37.setText("User Name :");

        BloodGroup.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AB+", "AB-", "A+", "A-", "B+", "B-", "O+", "O-" }));
        BloodGroup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BloodGroupActionPerformed(evt);
            }
        });

        AccountType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Savings", "Fixed deposit", "Current / Checking", "Business", "Corporate", "Joint", "Salary", "Loan", "Student", "Senior Citizen", " " }));

        jLabel32.setText("Account Type :");

        Education.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "High School", "Associate's Degree", "Bachelor's Degree", "Master's Degree", "Doctoral Degree (PhD)", "Postdoctoral Studies", "Diploma", "Certificate Program", "Trade/Technical Certification", "Professional Qualification", "Vocational Training", "Online Degree", "Part-time Degree", "Distance Learning Program", "Summer School", "Special Education", "Apprenticeship", "Secondary School", "Junior College", "Other", " " }));

        PreRoadNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PreRoadNoActionPerformed(evt);
            }
        });

        jLabel11.setText("Division :");

        Profession.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Manager", "Software Developer", "Data Scientist", "Doctor", "Teacher", "Engineer", "Lawyer", "Architect", "Nurse", "Accountant", "Chef", "Researcher", "Pharmacist", "Salesperson", "Graphic Designer", "Journalist", "Pilot", "Photographer", "Marketing Specialist", "Entrepreneur", "Others" }));

        jLabel10.setText("District :");

        jLabel9.setText("Thana :");

        jLabel31.setText("Emergency E-mail : ");

        jLabel8.setText("Post Code :");

        jLabel7.setText("Road No. :");

        jLabel6.setText("House No. :");

        PreDistrict.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PreDistrictActionPerformed(evt);
            }
        });

        jLabel17.setText("Post Code :");

        jLabel16.setText("Thana :");

        ParRoadNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ParRoadNoActionPerformed(evt);
            }
        });

        jLabel14.setText("Road No. :");

        jLabel13.setText("District :");

        jLabel35.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel35.setText("Re-type Password :");

        jLabel12.setText("House No. :");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel34.setText("Password :");

        ParDistrict.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ParDistrictActionPerformed(evt);
            }
        });

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel33.setText("User Registration");

        jLabel15.setText("Division :");

        jLabel5.setText("Present Address");

        jLabel22.setText("DOB (yyyy-mm-dd)");

        jLabel4.setText("Mothers Name :");

        jLabel3.setText("Fathers Name :");

        jLabel2.setText("Last Name :");

        jLabel1.setText("First Name :");

        FirstName.setMinimumSize(new java.awt.Dimension(60, 22));
        FirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FirstNameActionPerformed(evt);
            }
        });

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setText("Personal Info");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setText("Name");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setText("Address");

        jLabel18.setText("Parmanent Address");

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel39.setText("Password");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(319, 319, 319)
                        .addComponent(jLabel33))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20)
                            .addComponent(jLabel19))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel32))
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(FathersName, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(FirstName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(AccountType, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel37))
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(MothersName, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(LastName, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(UserName, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel35)
                                        .addGap(18, 18, 18)
                                        .addComponent(ReTypePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel18)
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addComponent(jLabel10)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addComponent(jLabel6)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addComponent(jLabel13)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(ParDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGroup(jPanel3Layout.createSequentialGroup()
                                                    .addComponent(jLabel12)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(ParHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel11)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel7)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel15)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(ParDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel14)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(ParRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel8)
                                            .addComponent(jLabel9)
                                            .addComponent(jLabel17)
                                            .addComponent(jLabel16))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(ParPostCode, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(ParThana, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel25)
                                            .addComponent(jLabel26))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel21)
                            .addComponent(jLabel27)
                            .addComponent(jLabel39))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel31)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(EmeEmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel30)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(EmeNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel28)
                                    .addGap(31, 31, 31)
                                    .addComponent(PhoneNumber))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel29)
                                    .addGap(33, 33, 33)
                                    .addComponent(EmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22)
                                    .addComponent(jLabel23))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(Nationality)
                                    .addComponent(DateOfBirth, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addGap(44, 44, 44)
                                .addComponent(BloodGroup, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel34)
                                .addGap(64, 64, 64)
                                .addComponent(Password, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(78, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel33)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(FirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(FathersName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel2)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(LastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(MothersName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel32)
                            .addComponent(AccountType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel37)
                            .addComponent(UserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel9)
                                    .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel8)
                                    .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel11)
                                    .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel7)
                                .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel12)
                                    .addComponent(ParHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel13)
                                    .addComponent(ParDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel16)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGap(3, 3, 3)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(ParRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel14))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel15)
                                                .addComponent(ParDivision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                            .addComponent(ParThana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(ParPostCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel17)))))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel22)
                                    .addComponent(DateOfBirth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel23)
                                    .addComponent(Nationality, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel25))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel26))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel24)
                            .addComponent(BloodGroup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel27)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel28)
                            .addComponent(PhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel29)
                            .addComponent(EmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel30)
                            .addComponent(EmeNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel31)
                            .addComponent(EmeEmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel34)
                        .addComponent(jLabel39))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel35)
                        .addComponent(ReTypePassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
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

        jLabel36.setText("Name");

        Home.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Home.setForeground(new java.awt.Color(153, 173, 180));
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

        TotalNotificationCount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TotalNotificationCount.setForeground(new java.awt.Color(255, 51, 51));
        TotalNotificationCount.setText(":");

        Name.setText(":");

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel38.setText("General Manager Dashboard");

        LogOutButton.setText("Log Out");
        LogOutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogOutButtonMouseClicked(evt);
            }
        });

        SubmitButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        SubmitButton.setText("Submit");
        SubmitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SubmitButtonMouseClicked(evt);
            }
        });
        SubmitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SubmitButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SubmitButton)
                .addGap(281, 281, 281)
                .addComponent(LogOutButton)
                .addGap(28, 28, 28))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(Home, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(UserManagement)
                        .addGap(48, 48, 48)
                        .addComponent(Transaction, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(79, 79, 79)
                        .addComponent(AccountApproval, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63)
                        .addComponent(Settings, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(244, 244, 244)
                        .addComponent(jLabel38))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel36)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Name)
                        .addGap(209, 209, 209)
                        .addComponent(TotalNotificationCount)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Name)
                    .addComponent(jLabel36)
                    .addComponent(TotalNotificationCount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(UserManagement)
                    .addComponent(Transaction)
                    .addComponent(AccountApproval)
                    .addComponent(Settings)
                    .addComponent(Home))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LogOutButton)
                        .addComponent(SubmitButton))
                    .addComponent(jButton1))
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

    private void PreDistrictActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PreDistrictActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PreDistrictActionPerformed

    private void PreRoadNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PreRoadNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PreRoadNoActionPerformed

    private void ParDistrictActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ParDistrictActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ParDistrictActionPerformed

    private void ParRoadNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ParRoadNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ParRoadNoActionPerformed

    private void SubmitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SubmitButtonActionPerformed

    private void SubmitButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SubmitButtonMouseClicked
    
        try {
        
            // Get all field values from the form
            String username = UserName.getText().trim();  // Ensure this returns a valid username
            if (username.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username cannot be empty!");
                return;
            }

            String firstName = FirstName.getText().trim();
            String lastName = LastName.getText().trim();
            String fathersName = FathersName.getText().trim();
            String mothersName = MothersName.getText().trim();
            String accountType = AccountType.getSelectedItem().toString();

            String presentAddress = PreHouseNo.getText().trim();
            String presentRoadNo = PreRoadNo.getText().trim();
            String presentThana = PreThana.getText().trim();
            String presentDivision = PreDivision.getText().trim();
            String presentDistrict = PreDistrict.getText().trim();
            String presentPostCode = PrePostCode.getText().trim();

            String permanentAddress = ParHouseNo.getText().trim();
            String permanentRoadNo = ParRoadNo.getText().trim();
            String permanentThana = ParThana.getText().trim();
            String permanentDivision = ParDivision.getText().trim();
            String permanentDistrict = ParDistrict.getText().trim();
            String permanentPostCode = ParPostCode.getText().trim();

            String dateString = DateOfBirth.getText().trim(); // Get date string
            
            String password = new String(Password.getPassword()).trim();
            String rePassword = new String(ReTypePassword.getPassword()).trim();

            if (password.isEmpty() || rePassword.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Password fields cannot be empty!");
    return;
}

if (!password.equals(rePassword)) {
    JOptionPane.showMessageDialog(this, "Passwords do not match!");
    return;
}

// Optionally: enforce alphanumeric and special character rules (regex)
if (!password.matches("^[a-zA-Z0-9!@#$%^&*()_+=\\-{}\\[\\]:;\"'<>,.?/\\\\|`~]+$")) {
    JOptionPane.showMessageDialog(this, "Password must contain only alphanumeric and special characters.");
    return;
}

            
            if (dateString.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a date.");
                return;
            }
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            java.sql.Date sqlDate = null;
            try {
                // Try parsing the date string to ensure it's in the correct format
                Date parsedDate = formatter.parse(dateString);  // Parse the input string
                sqlDate = new java.sql.Date(parsedDate.getTime());  // Convert it to SQL date
            } catch (Exception e) {
                
                SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(null, "Invalid date format. Please use yyyy-MM-dd.");
                e.printStackTrace();  // Log the exception for debugging
                return;
            }

            String nationality = Nationality.getText().trim();
            String bloodGroup = BloodGroup.getSelectedItem().toString();
            String profession = Profession.getSelectedItem().toString();
            String education = Education.getSelectedItem().toString();

            String phoneNumber = PhoneNumber.getText().trim();
            String emailAddress = EmailAddress.getText().trim();
            String emergencyNumber = EmeNumber.getText().trim();
            String emergencyEmail = EmeEmailAddress.getText().trim();
            



            // Validate all fields
            if (password.isEmpty() ||rePassword.isEmpty()||firstName.isEmpty() || username.isEmpty() || lastName.isEmpty() || fathersName.isEmpty() || mothersName.isEmpty() ||
                presentAddress.isEmpty() || presentRoadNo.isEmpty() || presentThana.isEmpty() ||
                presentDivision.isEmpty() || presentDistrict.isEmpty() || presentPostCode.isEmpty() ||
                permanentAddress.isEmpty() || permanentRoadNo.isEmpty() || permanentThana.isEmpty() ||
                permanentDivision.isEmpty() || permanentDistrict.isEmpty() || permanentPostCode.isEmpty() ||
                dateString.isEmpty() || nationality.isEmpty() || phoneNumber.isEmpty() ||
                emailAddress.isEmpty()) {

               
                SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                     JOptionPane.showMessageDialog(this, "Please fill in all the fields before submitting.");
                return;
            }

                    try {
                           // Connect to database
                
                
                                            
// Validation 2: Email must end with ".com"
if (!emailAddress.endsWith(".com")) {
   
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                     JOptionPane.showMessageDialog(null, "Email must end with '.com'");
    return;
}

// Validation 3: Phone number must be exactly 11 digits
if (!phoneNumber.matches("\\d{11}")) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(null, "Phone number must be 11 digits long.");
    return;
}

// Validation 4: Post code must be exactly 4 digits
if (!presentPostCode.matches("\\d{4}") || !permanentPostCode.matches("\\d{4}")) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(null, "Post code must be 4 digits long.");
    return;
}

// Validation 5: Emergency number cannot be same as phone number
if (emergencyNumber.equals(phoneNumber)) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(null, "Emergency number cannot be the same as the primary phone number.");
    return;
}

// Validation 6: Emergency email cannot be the same as email
if (emergencyEmail.equals(emailAddress)) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(null, "Emergency email cannot be the same as the primary email address.");
    return;
}

PreparedStatement checkUsername = Con.prepareStatement("SELECT COUNT(*) FROM users WHERE username = ?");
checkUsername.setString(1, username);
ResultSet rs = checkUsername.executeQuery();

if (rs.next() && rs.getInt(1) > 0) {
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(null, "Username already exists! Please choose another.");
    rs.close();
    checkUsername.close();
    return;
}
rs.close();
checkUsername.close();

            Argon2 argon2 = Argon2Factory.create();

String hashedPassword = argon2.hash(4, 65536, 1, password.toCharArray());

// Encrypted password — you can use the same hashed one here unless you define separate symmetric encryption
String encryptedPassword = hashedPassword; // You can implement AES encryption if needed separately

String uUserId = generateUserId(firstName + lastName);

                String sql = "INSERT INTO users (user_id, username, first_name, last_name, fathers_name, mothers_name, account_type, " +
    "present_address, present_road_no, present_thana, present_division, present_district, present_post_code, " +
    "permanent_address, permanent_road_no, permanent_thana, permanent_division, permanent_district, permanent_post_code, " +
    "dob, nationality, blood_group, profession, education, phone_number, email_address, emergency_number, emergency_email, agreed_terms, balance, registration_date, status, flag) " +
    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

PreparedStatement pst = Con.prepareStatement(sql);

// Set user info
pst.setString(1, uUserId);              // user_id
pst.setString(2, username);            // username
pst.setString(3, firstName);           // first_name
pst.setString(4, lastName);
pst.setString(5, fathersName);
pst.setString(6, mothersName);
pst.setString(7, accountType);         // account_type

// Present address
pst.setString(8, presentAddress);
pst.setString(9, presentRoadNo);
pst.setString(10, presentThana);
pst.setString(11, presentDivision);
pst.setString(12, presentDistrict);
pst.setString(13, presentPostCode);

// Permanent address
pst.setString(14, permanentAddress);
pst.setString(15, permanentRoadNo);
pst.setString(16, permanentThana);
pst.setString(17, permanentDivision);
pst.setString(18, permanentDistrict);
pst.setString(19, permanentPostCode);

// Personal details
pst.setDate(20, sqlDate);                 // dob
pst.setString(21, nationality);
pst.setString(22, bloodGroup);
pst.setString(23, profession);
pst.setString(24, education);

// Contact
pst.setString(25, phoneNumber);
pst.setString(26, emailAddress);
pst.setString(27, emergencyNumber);
pst.setString(28, emergencyEmail);
pst.setInt(29, 1);

// Meta
pst.setBigDecimal(30, new java.math.BigDecimal("0.00"));  // balance
pst.setTimestamp(31, new java.sql.Timestamp(System.currentTimeMillis())); // registration_date
pst.setString(32, "Accepted");  // status
pst.setString(33, "Normal");     // flag

int rows = pst.executeUpdate();

if (rows > 0) {
    
    String passwordSql = "INSERT INTO password (id, encrypted_password) VALUES (?, ?)";
    PreparedStatement passStmt = Con.prepareStatement(passwordSql);

    // Set the parameters for the password insertion
    passStmt.setString(1, uUserId);         // id = user ID
    passStmt.setString(2, encryptedPassword);

    // Execute the password insertion
    passStmt.executeUpdate();
    passStmt.close();
   

    // Show success message
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playSuccessSound(Con, userId);
                    JOptionPane.showMessageDialog(this, "Application submitted successfully!\nYour User ID is: " + uUserId);
    
    String sql1 = "INSERT INTO norification (user_id, notification_time, text) VALUES (?, CURRENT_TIMESTAMP, ?)";

        try (PreparedStatement pstmt = Con.prepareStatement(sql1)) {
            pstmt.setString(1, uUserId);
            pstmt.setString(2, "Your Account has been created Successfully.");
            int rowsInserted = pstmt.executeUpdate();
            
            }
        catch (SQLException e) {
            e.printStackTrace();
            }
        
               
} else {
    
    SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(this, "Error submitting application. Please try again.");
}

                pst.close();


                                
            } catch (Exception e) {
                
                SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                    JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
                e.printStackTrace();
            }
            
        } catch (Exception e) {
           
            SoundPlayer soundPlayer = new SoundPlayer();
                    soundPlayer.playErrorSound(Con, userId);
                     JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }
        new GMHome(Con, userId).setVisible(true);
        this.dispose();
        
               // TODO add your handling code here:
    }//GEN-LAST:event_SubmitButtonMouseClicked

    private void FirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FirstNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FirstNameActionPerformed

    private void BloodGroupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BloodGroupActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BloodGroupActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
    new GMHome(Con, userId).setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseClicked

    private void HomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HomeMouseClicked
        new GMHome(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_HomeMouseClicked

    private void UserManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserManagementMouseClicked
        new GMUserManagement(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_UserManagementMouseClicked

    private void TransactionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TransactionMouseClicked
        new GMTransactionsList(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_TransactionMouseClicked

    private void AccountApprovalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountApprovalMouseClicked
        new GMAccountApproval(Con, userId).setVisible(true);
        this.dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_AccountApprovalMouseClicked

    private void SettingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsMouseClicked
        new GMSettings(Con, userId).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_SettingsMouseClicked

    private void LogOutButtonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOutButtonMouseClicked
    new LoginPage().setVisible(true);
    this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_LogOutButtonMouseClicked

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
            java.util.logging.Logger.getLogger(GMUserRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GMUserRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GMUserRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GMUserRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new GMUserRegistration(Con, userId).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AccountApproval;
    private javax.swing.JComboBox<String> AccountType;
    private javax.swing.JComboBox<String> BloodGroup;
    private javax.swing.JTextField DateOfBirth;
    private javax.swing.JComboBox<String> Education;
    private javax.swing.JTextField EmailAddress;
    private javax.swing.JTextField EmeEmailAddress;
    private javax.swing.JTextField EmeNumber;
    private javax.swing.JTextField FathersName;
    private javax.swing.JTextField FirstName;
    private javax.swing.JLabel Home;
    private javax.swing.JTextField LastName;
    private javax.swing.JButton LogOutButton;
    private javax.swing.JTextField MothersName;
    private javax.swing.JLabel Name;
    private javax.swing.JTextField Nationality;
    private javax.swing.JTextField ParDistrict;
    private javax.swing.JTextField ParDivision;
    private javax.swing.JTextField ParHouseNo;
    private javax.swing.JTextField ParPostCode;
    private javax.swing.JTextField ParRoadNo;
    private javax.swing.JTextField ParThana;
    private javax.swing.JPasswordField Password;
    private javax.swing.JTextField PhoneNumber;
    private javax.swing.JTextField PreDistrict;
    private javax.swing.JTextField PreDivision;
    private javax.swing.JTextField PreHouseNo;
    private javax.swing.JTextField PrePostCode;
    private javax.swing.JTextField PreRoadNo;
    private javax.swing.JTextField PreThana;
    private javax.swing.JComboBox<String> Profession;
    private javax.swing.JPasswordField ReTypePassword;
    private javax.swing.JLabel Settings;
    private javax.swing.JButton SubmitButton;
    private javax.swing.JLabel TotalNotificationCount;
    private javax.swing.JLabel Transaction;
    private javax.swing.JLabel UserManagement;
    private javax.swing.JTextField UserName;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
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
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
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
