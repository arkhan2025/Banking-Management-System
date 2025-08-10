package com.bankingsystem.auth;
import java.sql.*;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;

public class Registration extends javax.swing.JFrame {
public String generateUserId(String fullName) {

    SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
    String datePart = dateFormat.format(new Date());
    String lastLetter = fullName.substring(fullName.length() - 1).toUpperCase();
    SimpleDateFormat timeFormat = new SimpleDateFormat("HHmmss");
    String timePart = timeFormat.format(new Date());
    return "US" + datePart + lastLetter + timePart;}

        public Registration() {
        initComponents(); 
    }
            public static String generateRequestId(String userId) {
    String prefix = "RQ";
    String time = new SimpleDateFormat("HHmmss").format(new Date());
    String last4 = userId.length() >= 4 ? userId.substring(userId.length() - 4) : userId;
    String hex = String.format("%04X", (int) (Math.random() * 0x10000));
    return prefix + time + last4 + hex;
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        PreHouseNo = new javax.swing.JTextField();
        PreRoadNo = new javax.swing.JTextField();
        PreThana = new javax.swing.JTextField();
        PreDistrict = new javax.swing.JTextField();
        PreDivision = new javax.swing.JTextField();
        PrePostCode = new javax.swing.JTextField();
        ParDistrict = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        ParHouseNo = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        ParRoadNo = new javax.swing.JTextField();
        ParDivision = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        ParPostCode = new javax.swing.JTextField();
        ParThana = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        FirstName = new javax.swing.JTextField();
        FathersName = new javax.swing.JTextField();
        LastName = new javax.swing.JTextField();
        MothersName = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        SubmitButton = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        DateOfBirth = new javax.swing.JTextField();
        Nationality = new javax.swing.JTextField();
        EmeNumber = new javax.swing.JTextField();
        EmailAddress = new javax.swing.JTextField();
        PhoneNumber = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        EmeEmailAddress = new javax.swing.JTextField();
        Profession = new javax.swing.JComboBox<>();
        Education = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        AccountType = new javax.swing.JComboBox<>();
        textArea1 = new java.awt.TextArea();
        TermsAndConditions = new javax.swing.JCheckBox();
        BloodGroup = new javax.swing.JComboBox<>();
        jLabel37 = new javax.swing.JLabel();
        UserName = new javax.swing.JTextField();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        Password = new javax.swing.JPasswordField();
        ReTypePassword = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jLabel33 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("First Name :");

        jLabel2.setText("Last Name :");

        jLabel3.setText("Fathers Name :");

        jLabel4.setText("Mothers Name :");

        jLabel5.setText("Present Address");

        jLabel6.setText("House No. :");

        jLabel7.setText("Road No. :");

        jLabel8.setText("Post Code :");

        jLabel9.setText("Thana :");

        jLabel10.setText("District :");

        jLabel11.setText("Division :");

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

        ParDistrict.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ParDistrictActionPerformed(evt);
            }
        });

        jLabel12.setText("House No. :");

        jLabel13.setText("District :");

        jLabel14.setText("Road No. :");

        ParRoadNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ParRoadNoActionPerformed(evt);
            }
        });

        jLabel15.setText("Division :");

        jLabel16.setText("Thana :");

        jLabel17.setText("Post Code :");

        jLabel18.setText("Parmanent Address");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setText("Address");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setText("Name");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setText("Personal Info");

        FirstName.setMinimumSize(new java.awt.Dimension(60, 22));
        FirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FirstNameActionPerformed(evt);
            }
        });

        jLabel22.setText("DOB (YYYY-MM-DD)");

        jLabel23.setText("Nationality : ");

        jLabel24.setText("Blood Group :");

        jLabel25.setText("Profession :");

        jLabel26.setText("Education :");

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

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setText("Contact");

        jLabel28.setText("Phone Number :");

        jLabel29.setText("E-mail Address :");

        jLabel30.setText("Emergency Number :");

        jLabel31.setText("Emergency E-mail : ");

        Profession.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Manager", "Software Developer", "Data Scientist", "Doctor", "Teacher", "Engineer", "Lawyer", "Architect", "Nurse", "Accountant", "Chef", "Researcher", "Pharmacist", "Salesperson", "Graphic Designer", "Journalist", "Pilot", "Photographer", "Marketing Specialist", "Entrepreneur", "Others" }));

        Education.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "High School", "Associate's Degree", "Bachelor's Degree", "Master's Degree", "Doctoral Degree (PhD)", "Postdoctoral Studies", "Diploma", "Certificate Program", "Trade/Technical Certification", "Professional Qualification", "Vocational Training", "Online Degree", "Part-time Degree", "Distance Learning Program", "Summer School", "Special Education", "Apprenticeship", "Secondary School", "Junior College", "Other", " " }));

        jLabel32.setText("Account Type :");

        AccountType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Savings", "Fixed deposit", "Current / Checking", "Business", "Corporate", "Joint", "Salary", "Loan", "Student", "Senior Citizen", " " }));

        textArea1.setText("                                                                   Terms & Conditions\n1.️ Account Eligibility & Registration\n✔ Users must provide valid identification and complete KYC verification.\n✔ The bank reserves the right to approve or reject any account application.\n✔ Users must be 18 years or older (or have parental consent if younger).\n\n2. Account Security & Privacy\n✔ Users are responsible for keeping their login credentials, PIN, and passwords secure.\n✔ The bank is not responsible for losses due to stolen credentials or user negligence.\n✔ Any suspicious activity must be reported immediately to customer support.\n✔ Users agree to allow the bank to store and process personal data as per privacy policies.\n\n3.️ Transactions & Payments\n✔ All transactions are subject to verification and approval.\n✔ The bank is not responsible for incorrect transactions made by users.\n✔ Large transactions may require additional verification or approval.\n✔ The bank reserves the right to hold or reverse transactions in case of fraud suspicion.\n\n4.️ Fees, Charges & Interest\n✔ Certain transactions (such as withdrawals, transfers, or premium services) may include charges.\n✔ The bank may change fees or interest rates with prior notice.\n✔ Overdrafts, late payments, and penalties will be automatically deducted from the account balance.\n\n5.️ Account Suspension & Termination\n✔ Accounts may be suspended or closed if:\n\nFraudulent activities are detected.\n\nUsers violate banking laws or terms of service.\n\nThere is prolonged account inactivity (as per bank policy).\n✔ Users can request account closure with prior notice, but outstanding dues must be cleared first.\n\n6.️ Liability & Disputes\n✔ The bank is not responsible for losses due to:\n\nTechnical failures, system downtime, or cyberattacks.\n\nUser mistakes (sending funds to the wrong account, incorrect details).\n\nThird-party actions affecting financial services.\n✔ Disputes regarding transactions must be reported within 30 days for resolution.\n\n7. ️Fraud Prevention & Legal Compliance\n✔ The bank actively monitors suspicious activities and follows anti-money laundering laws.\n✔ Users found engaging in fraudulent or illegal activities will face legal action.\n✔ The bank will share user data with authorities if required by law.");

        TermsAndConditions.setText("I agree with the terms & conditions");

        BloodGroup.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "AB+", "AB-", "A+", "A-", "B+", "B-", "O+", "O-" }));
        BloodGroup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BloodGroupActionPerformed(evt);
            }
        });

        jLabel37.setText("User Name :");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel34.setText("Password :");

        jLabel35.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel35.setText("Re-type Password :");

        jButton1.setText("Back");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel33.setText("Password");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(132, 132, 132)
                        .addComponent(textArea1, javax.swing.GroupLayout.PREFERRED_SIZE, 541, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SubmitButton))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(278, 278, 278)
                        .addComponent(TermsAndConditions))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel21)
                                .addComponent(jLabel19)
                                .addComponent(jLabel20)
                                .addComponent(jLabel27)
                                .addComponent(jLabel33))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(24, 24, 24)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel34)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Password, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(jLabel35)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ReTypePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel31)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(EmeEmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel30)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(EmeNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel28)
                                    .addGap(31, 31, 31)
                                    .addComponent(PhoneNumber))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel29)
                                    .addGap(33, 33, 33)
                                    .addComponent(EmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel32))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(FirstName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(FathersName)
                                    .addComponent(AccountType, 0, 200, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel37))
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(LastName, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(MothersName)
                                    .addComponent(UserName)))
                            .addComponent(jLabel5)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel18)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(jLabel10)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(jLabel6)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(jLabel13)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(ParDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(jLabel12)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(ParHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel11)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel15)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(ParDivision, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel14)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(ParRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel16)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel17)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ParThana, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(ParPostCode, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(PrePostCode, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22)
                                    .addComponent(jLabel23))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(Nationality)
                                    .addComponent(DateOfBirth, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(44, 44, 44)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel25)
                                    .addComponent(jLabel26))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addGap(50, 50, 50)
                                .addComponent(BloodGroup, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(65, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(9, 9, 9))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(FirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(FathersName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel2)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(LastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(MothersName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel32)
                            .addComponent(AccountType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel37)
                            .addComponent(UserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel9)
                                    .addComponent(PreHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel8)
                                    .addComponent(PreDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel16)
                                    .addComponent(ParHouseNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel13)
                                    .addComponent(jLabel17)
                                    .addComponent(ParDistrict, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel7)
                                    .addComponent(PreRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel11)
                                    .addComponent(PreDivision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(34, 34, 34)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(ParRoadNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel14))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel15)
                                    .addComponent(ParDivision, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(PreThana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(PrePostCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34)
                                .addComponent(ParThana, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(ParPostCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel22)
                                    .addComponent(DateOfBirth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel23)
                                    .addComponent(Nationality, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(Profession, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel25))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Education, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel26, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel24)
                            .addComponent(BloodGroup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel27)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel28)
                            .addComponent(PhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel29)
                            .addComponent(EmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel30)
                            .addComponent(EmeNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel31)
                            .addComponent(EmeEmailAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(ReTypePassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel35))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel34)
                                .addComponent(jLabel33))
                            .addComponent(Password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(3, 3, 3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(10, 10, 10)
                        .addComponent(TermsAndConditions))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(SubmitButton)
                        .addGap(53, 53, 53))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(textArea1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22)))
                .addGap(151, 151, 151))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 627, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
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
String username = UserName.getText().trim();
    if (username.isEmpty()) {
        JOptionPane.showMessageDialog(this, "⚠️ Username cannot be empty!");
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

        String dateString = DateOfBirth.getText().trim(); 
        String password = new String(Password.getPassword()).trim();
        String rePassword = new String(ReTypePassword.getPassword()).trim();

        if (password.isEmpty() || rePassword.isEmpty()) {
JOptionPane.showMessageDialog(this, "⚠️ Password fields cannot be empty!");
return;
}

if (!password.equals(rePassword)) {
    JOptionPane.showMessageDialog(this, " Passwords do not match!");
    return;
}

if (!password.matches("^[a-zA-Z0-9!@#$%^&*()_+=\\-{}\\[\\]:;"
        + "\"'<>,.?/\\\\|`~]+$")) {
    JOptionPane.showMessageDialog(this, "⚠️ Password must contain "
            + "only alphanumeric and special characters.");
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

            boolean agreedTerms = TermsAndConditions.isSelected();

            // Validate all fields
            if (password.isEmpty() ||rePassword.isEmpty()||firstName.isEmpty() || username.isEmpty() || lastName.isEmpty() || fathersName.isEmpty() || mothersName.isEmpty() ||
                presentAddress.isEmpty() || presentRoadNo.isEmpty() || presentThana.isEmpty() ||
                presentDivision.isEmpty() || presentDistrict.isEmpty() || presentPostCode.isEmpty() ||
                permanentAddress.isEmpty() || permanentRoadNo.isEmpty() || permanentThana.isEmpty() ||
                permanentDivision.isEmpty() || permanentDistrict.isEmpty() || permanentPostCode.isEmpty() ||
                dateString.isEmpty() || nationality.isEmpty() || phoneNumber.isEmpty() ||
                emailAddress.isEmpty()) {

                JOptionPane.showMessageDialog(this, "⚠️ Please fill in all the fields before submitting.");
                return;
            }

            if (!agreedTerms) {
                JOptionPane.showMessageDialog(this, " You must agree to the terms and conditions.");
                return;
            }

            try {
                // Generate user ID
                String timeStamp = new java.text.SimpleDateFormat("ddMMyyyyHHmmss").format(new java.util.Date());
                String lastLetter = lastName.substring(lastName.length() - 1).toUpperCase();
                String userId = "US" + timeStamp.substring(0, 8) + lastLetter + timeStamp.substring(8);

                // Connect to database
                Connection Con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankingsystem", "root", "2024");
                
                                            
// Validation 2: Email must end with ".com"
if (!emailAddress.endsWith(".com")) {
    JOptionPane.showMessageDialog(null, "Email must end with '.com'");
    return;
}

// Validation 3: Phone number must be exactly 11 digits
if (!phoneNumber.matches("\\d{11}")) {
    JOptionPane.showMessageDialog(null, "Phone number must be 11 digits long.");
    return;
}

// Validation 4: Post code must be exactly 4 digits
if (!presentPostCode.matches("\\d{4}") || !permanentPostCode.matches("\\d{4}")) {
    JOptionPane.showMessageDialog(null, "Post code must be 4 digits long.");
    return;
}

// Validation 5: Emergency number cannot be same as phone number
if (emergencyNumber.equals(phoneNumber)) {
    JOptionPane.showMessageDialog(null, "Emergency number cannot be the same as the primary phone number.");
    return;
}

// Validation 6: Emergency email cannot be the same as email
if (emergencyEmail.equals(emailAddress)) {
    JOptionPane.showMessageDialog(null, "Emergency email cannot be the same as the primary email address.");
    return;
}

PreparedStatement checkUsername = Con.prepareStatement("SELECT COUNT(*) FROM users WHERE username = ?");
checkUsername.setString(1, username);
ResultSet rs = checkUsername.executeQuery();

if (rs.next() && rs.getInt(1) > 0) {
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

String employeeId = generateUserId(firstName + lastName);

                String sql = "INSERT INTO users (user_id, username, first_name, last_name, fathers_name, mothers_name, account_type, " +
    "present_address, present_road_no, present_thana, present_division, present_district, present_post_code, " +
    "permanent_address, permanent_road_no, permanent_thana, permanent_division, permanent_district, permanent_post_code, " +
    "dob, nationality, blood_group, profession, education, phone_number, email_address, emergency_number, emergency_email, agreed_terms, balance, registration_date, status, flag) " +
    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

PreparedStatement pst = Con.prepareStatement(sql);

// Set user info
pst.setString(1, userId);              // user_id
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
pst.setBoolean(29, agreedTerms);

// Meta
pst.setBigDecimal(30, new java.math.BigDecimal("0.00"));  // balance
pst.setTimestamp(31, new java.sql.Timestamp(System.currentTimeMillis())); // registration_date
pst.setString(32, "requested");  // status
pst.setString(33, "Normal");     // flag

int rows = pst.executeUpdate();

if (rows > 0) {
    
    String passwordSql = "INSERT INTO password (id, encrypted_password) VALUES (?, ?)";
    PreparedStatement passStmt = Con.prepareStatement(passwordSql);

    // Set the parameters for the password insertion
    passStmt.setString(1, userId);         // id = user ID
    passStmt.setString(2, encryptedPassword);

    // Execute the password insertion
    passStmt.executeUpdate();
    passStmt.close();


 // Generate Request ID
    String requestId = generateRequestId(userId);  // Generate request ID using the user ID

    String requestType = "New User";
    String additionalNote = "";
    String requestDate = timeStamp.substring(4, 8) + "-" + timeStamp.substring(2, 4) + "-" + timeStamp.substring(0, 2);
    String requestTime = timeStamp.substring(8);
    String requestStatus = "Pending";
    String requestFlag = "Normal";

    String insertRequestSql = "INSERT INTO request (request_id, request_type, additional_note, request_date, request_time, request_status, flag, user_id) " +
                              "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement requestPst = Con.prepareStatement(insertRequestSql)) {

        requestPst.setString(1, requestId);
        requestPst.setString(2, requestType);
        requestPst.setString(3, additionalNote);
        requestPst.setString(4, requestDate);
        requestPst.setString(5, requestTime);
        requestPst.setString(6, requestStatus);
        requestPst.setString(7, requestFlag);
        requestPst.setString(8, userId);

        requestPst.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error inserting request entry!");
        return;
    }

    // Show success message
    JOptionPane.showMessageDialog(this, "Application submitted successfully!\nYour User ID is: " + userId);
} else {
    JOptionPane.showMessageDialog(this, "Error submitting application. Please try again.");
}



                pst.close();
                Con.close();

                new LoginPage().setVisible(true); // Open login page
                this.dispose(); // Close the current registration window
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
                e.printStackTrace();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, " Error: " + e.getMessage());
            e.printStackTrace();
        }
        
               // TODO add your handling code here:
    }//GEN-LAST:event_SubmitButtonMouseClicked

    private void FirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FirstNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FirstNameActionPerformed

    private void BloodGroupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BloodGroupActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BloodGroupActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        new LoginPage().setVisible(true);
        this.dispose();        // TODO add your handling code here:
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
            java.util.logging.Logger.getLogger(Registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Registration().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> AccountType;
    private javax.swing.JComboBox<String> BloodGroup;
    private javax.swing.JTextField DateOfBirth;
    private javax.swing.JComboBox<String> Education;
    private javax.swing.JTextField EmailAddress;
    private javax.swing.JTextField EmeEmailAddress;
    private javax.swing.JTextField EmeNumber;
    private javax.swing.JTextField FathersName;
    private javax.swing.JTextField FirstName;
    private javax.swing.JTextField LastName;
    private javax.swing.JTextField MothersName;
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
    private javax.swing.JButton SubmitButton;
    private javax.swing.JCheckBox TermsAndConditions;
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
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private java.awt.TextArea textArea1;
    // End of variables declaration//GEN-END:variables
}
