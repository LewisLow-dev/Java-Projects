/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.receptionistdb;
import com.mycompany.loginform.LoginForm;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;

/**
 *
 * @author Loh Kah Kin
 */
public class ReceptionistDB extends Frame implements ActionListener{
    private String[] userRecord;
    private DashboardFrame dashboard;
    String stdFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\students.txt" ;
    String rcpFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\receptionist.txt";
    String rqtFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\request.txt";
    String defaultImg = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\Unknown_person.jpg";
 
     
    public ReceptionistDB(){
        
    }
    
     public void rcpProfile(String[] record){
         this.userRecord = record;
         this.dashboard = new DashboardFrame(record);
         this.dashboard.setVisible(true);
     }
    
       public void showRcpProfile() {        
        String[] data = this.userRecord;
        if (data == null || data.length < 4) {
            System.out.println("Profile data not found or invalid.");
            return;
    }

    Frame frame = new Frame("Receptionist Profile");
    frame.setSize(400, 300);
    frame.setLayout(new GridLayout(6, 1));
    frame.setVisible(true);

    Label nameLabel = new Label("Name: " + data[0]);
    Label emailLabel = new Label("Email: " + data[2]);
    Label contactLabel = new Label("Contact Number: " + data[3]);
   
    
    int btnWidth = 120, btnHeight=30;

    Button updateBtn = new Button("Update Profile");
    updateBtn.setBounds(150, 50, btnWidth, btnHeight);
    
    Button closeBtn = new Button("Close");
    closeBtn.setBounds(280, 50, btnWidth, btnHeight);

    updateBtn.addActionListener(e -> {
        frame.dispose();
        openUpdateRcpDialog(data);
    });

    closeBtn.addActionListener(e -> frame.dispose());

    frame.add(nameLabel);
    frame.add(emailLabel);
    frame.add(contactLabel);
    
    frame.add(updateBtn);
    frame.add(closeBtn);
    
    frame.setVisible(true);
}
       
       public void openUpdateRcpDialog(String[] currentData) {
            Dialog dialog = new Dialog(this, "Update receptionist Profile", true);
            dialog.setSize(400, 300);
            dialog.setLayout(null);

            Label lblName = new Label("Name:");
            lblName.setBounds(50, 50, 100, 25);
            TextField txtName = new TextField(currentData[0]);
            txtName.setBounds(160, 50, 150, 25);

            Label lblEmail = new Label("Email:");
            lblEmail.setBounds(50, 90, 100, 25);
            TextField txtEmail = new TextField(currentData[2]);
            txtEmail.setBounds(160, 90, 150, 25);

            Label lblContact = new Label("Contact:");
            lblContact.setBounds(50, 130, 100, 25);
            TextField txtContact = new TextField(currentData[3]);
            txtContact.setBounds(160, 130, 150, 25);

            Button btnSave = new Button("Save");
            btnSave.setBounds(100, 220, 80, 30);

            Button btnCancel = new Button("Cancel");
            btnCancel.setBounds(200, 220, 80, 30);

            btnSave.addActionListener(e -> {
                String updated = txtName.getText() + "," + currentData[1] + "," +
                     txtEmail.getText() + "," + txtContact.getText();

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("admin.txt"))) {
                    writer.write(updated);

                    // Update memory
                    userRecord[0] = txtName.getText();
                    userRecord[2] = txtEmail.getText();
                    userRecord[3] = txtContact.getText();
                    

                    dialog.dispose();
                    showRcpProfile(); // Show updated profile
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });

            btnCancel.addActionListener(e -> dialog.dispose());

            dialog.add(lblName); dialog.add(txtName);
            dialog.add(lblEmail); dialog.add(txtEmail);
            dialog.add(lblContact); dialog.add(txtContact);
            
            dialog.add(btnSave); dialog.add(btnCancel);
            dialog.setVisible(true);
            
            
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        }

    
     public void actionPerformed(ActionEvent e) {}
     
    // Register a new student
     public String register(String name, String password, String email, String phone, String subject1, String subject2, String subject3, String level,String IC, String MonthEnroll, String fileName) {
        try {
            File file = new File(fileName);
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String[] record = reader.nextLine().split(",");
                if (record.length > 0 && record[0].trim().equals(name)) {
                    reader.close();
                    return "Username already exists";
                }
            }
            reader.close();

            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            writer.newLine();
            writer.write(name + "," + password + "," + email + "," + phone + "," +
                         subject1 + "," + subject2 + "," + subject3 + "," +
                         MonthEnroll + "," + IC + "," + level);
            
            writer.close();
            return name + " is registered successfully!";
        } catch (IOException e) {
            return "An error occurred during registration.";
        }
    }
    
     public class DashboardFrame extends Frame {
        TextField txtSearch;
        Button btnRegister, btnLogout,checkRequestsBtn, btnProfile;
        private String[] userRecord;
        Panel roleDisplayPanel;
        ScrollPane scrollPane;
        
         public DashboardFrame(String[] record) {
             this.userRecord = record;
            setTitle("Receptionist Dashboard");
            setSize(1000, 650);
            setLayout(null);

            txtSearch = new TextField();
            txtSearch.setBounds(30, 50, 250, 30);
            txtSearch.addTextListener(e -> filterCardsByName(txtSearch.getText().toLowerCase()));
            add(txtSearch);

            btnRegister = new Button("Enroll a new student");
            btnRegister.setBounds(300, 50, 140, 30);
            btnRegister.addActionListener(e -> openRegisterDialog(stdFile, null));
            add(btnRegister);
            
            checkRequestsBtn = new Button("Check Requests");
            checkRequestsBtn.setBounds(470, 50, 140, 30);
            checkRequestsBtn.addActionListener(e -> showRequestNotifications(rqtFile));
            add(checkRequestsBtn); 
            
            btnProfile = new Button("Profile");
            btnProfile.setBounds(30, 600, 100, 30);
            btnProfile.addActionListener(e -> showRcpProfile());
            add(btnProfile);


            btnLogout = new Button("Logout");
            btnLogout.setBounds(820, 50, 100, 30);
            btnLogout.addActionListener(e -> {
                this.dispose();
                // Go back to login page
                LoginForm loginPage = new LoginForm();
                loginPage.setVisible(true);
            });
            add(btnLogout);

            roleDisplayPanel = new Panel();
            roleDisplayPanel.setLayout(new GridLayout(0, 1, 10, 10));
            roleDisplayPanel.setBackground(Color.DARK_GRAY);

            scrollPane = new ScrollPane();
            scrollPane.setBounds(30, 100, 920, 500);
            scrollPane.add(roleDisplayPanel);
            add(scrollPane);

            loadCardsFromFile(stdFile);

            
        }
         
         private void loadCardsFromFile(String fileName) {
            roleDisplayPanel.removeAll();
            try (Scanner reader = new Scanner(new File(fileName))) {
                if(reader.hasNextLine()){
                    reader.nextLine();
                }
                while (reader.hasNextLine()) {
                    String[] record = reader.nextLine().split(",");
                     if (record.length >= 9) {
                        roleDisplayPanel.add(createStdCard(record));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            roleDisplayPanel.revalidate();
            roleDisplayPanel.repaint();
        }
         
         private Panel createStdCard(String[] record) {
                String name = record[0];            
                String email = record[2];
                String phone = record[3];
                String subject1 = record[4];
                String subject2 = record[5];
                String subject3 = record[6];
                String monthEnroll = record[7];
                String ICnum = record[8];
                String level = record[9];

                // Main card panel
                Panel card = new Panel(new BorderLayout());
                card.setPreferredSize(new Dimension(500, 160));
                card.setBackground(new Color(60, 60, 60));

                // Image Panel (left)
                Canvas imgCanvas = new Canvas() {
                    Image img = new ImageIcon(defaultImg).getImage()
                            .getScaledInstance(90, 80, Image.SCALE_SMOOTH);

                    public void paint(Graphics g) {
                        g.drawImage(img, 0, 0, this);
                    }
                };
                imgCanvas.setPreferredSize(new Dimension(100, 100));
                Panel imgPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
                imgPanel.setBackground(new Color(60, 60, 60));
                imgPanel.add(imgCanvas);
                card.add(imgPanel, BorderLayout.WEST);

                // Info Panel (center)
                Panel infoPanel = new Panel(new GridLayout(0, 1));
                infoPanel.setBackground(new Color(60, 60, 60));

                Label[] labels = new Label[] {
                    new Label("Name: " + name),
          
                    new Label("Email: " + email),
                    new Label("Contact: " + phone),
                    new Label("Subject(s): " + subject1 + ", " + subject2 + ", " + subject3),
                    new Label("Month of Enrollment: " + monthEnroll),
                    new Label("IC: " + ICnum),
                    new Label("Level: " + level),
                    new Label("Role: Student")
                };

                for (Label lbl : labels) {
                    lbl.setForeground(Color.WHITE);
                    infoPanel.add(lbl);
                }

                card.add(infoPanel, BorderLayout.CENTER);

                // Button Panel (bottom)
                Panel buttonPanel = new Panel(new FlowLayout(FlowLayout.RIGHT));
                buttonPanel.setBackground(new Color(60, 60, 60));

                Button updateBtn = new Button("Update");
                updateBtn.addActionListener(e -> openRegisterDialog(stdFile, record));

                Button deleteBtn = new Button("Delete");
                deleteBtn.addActionListener(e -> deleteRecord(stdFile, name));

                buttonPanel.add(updateBtn);
                buttonPanel.add(deleteBtn);

                card.add(buttonPanel, BorderLayout.SOUTH);

                return card;
            }

        
          private void filterCardsByName(String searchText) {
    roleDisplayPanel.removeAll();

    File file = new File(stdFile);
    if (!file.exists()) {
        JOptionPane.showMessageDialog(null, "Student file not found.");
        return;
    }

    try (Scanner reader = new Scanner(file)) {
        boolean isFirstLine = true;

        while (reader.hasNextLine()) {
            String line = reader.nextLine().trim();

            // Skip the header line and any empty lines
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            if (line.isEmpty()) continue;

            String[] record = line.split(",");

            if (record.length > 0) {
                String name = record[0].trim().toLowerCase();
                if (name.contains(searchText.toLowerCase())) {
                    roleDisplayPanel.add(createStdCard(record));
                }
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error reading student file.");
    }

    roleDisplayPanel.revalidate();
    roleDisplayPanel.repaint();
}

           private void updateStudentRecord(String fileName, String nameToUpdate, String newRecordLine) {
            try {
                File inputFile = new File(fileName);
                File tempFile = new File("temp.txt");

                BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith(nameToUpdate + ",")) {
                        writer.write(newRecordLine);
                    } else {
                        writer.write(line);
                    }
                    writer.newLine();
                }
                reader.close();
                writer.close();

                inputFile.delete();
                tempFile.renameTo(inputFile);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
           
         public void showRequestNotifications(String filename) {
            File requestFile = new File(filename);
            if (!requestFile.exists()) {
                JOptionPane.showMessageDialog(null, "No request.txt file found.");
                return;
            }
            try {
                List<String> lines = Files.readAllLines(requestFile.toPath());

                if (lines.size() <= 1) {
                    JOptionPane.showMessageDialog(null, "No pending requests.");
                    return;
                }

                List<String> acceptedRequests = new ArrayList<>();

                for (int i = 1; i < lines.size(); i++) { // Skip header
                    String[] parts = lines.get(i).split(",", 2); // Only split into 2 parts
                    if (parts.length < 2) continue;

                    String name = parts[0].trim();
                    String message = parts[1].trim();

                    int option = JOptionPane.showOptionDialog(
                        null,
                        "Request from: " + name + "\n\nMessage:\n" + message,
                        "Student Request",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        new String[]{"Accept", "Decline"},
                        "Accept"
                    );

                    if (option == JOptionPane.YES_OPTION) {
                        acceptedRequests.add(name + "," + message);
                        JOptionPane.showMessageDialog(null, "Request accepted.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Request declined.");
                    }
                }

                // Optionally clear the request.txt file
                PrintWriter clearWriter = new PrintWriter("request.txt");
                clearWriter.println("name,message"); // rewrite header
                clearWriter.close();

            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error processing requests.");
            }
        }
         
         public String generatePassword(String file) {
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            // Skip header
            reader.readLine();

            String line;
            while ((line = reader.readLine()) != null) {
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (file.equals(stdFile)) {
            return "S00" + (count + 1);
        } 
        return null;
    }

        
        private void openRegisterDialog(String fileName, String[] existingRecord) {
            Dialog dialog = new Dialog(this, existingRecord == null ? "Register New Student" : "Edit Student", true);
            dialog.setSize(420, 500);
            dialog.setLayout(null);

            Label lblName = new Label("Name:");
            TextField txtName = new TextField();
            Label lblPass = new Label("Password:");
            Label txtPass = new Label(generatePassword(fileName));
            Label lblEmail = new Label("Email:");
            TextField txtEmail = new TextField();
            Label lblPhone = new Label("Phone:");
            TextField txtPhone = new TextField();
            
            Label lblIC = new Label("IC:");
            TextField txtIC = new TextField();

            Label lblSubject1 = new Label("First subject:");
            Choice choice1 = new Choice();
            Label lblSubject2 = new Label("Second subject:");
            Choice choice2 = new Choice();
            Label lblSubject3 = new Label("Third subject:");
            Choice choice3 = new Choice();

            Label lblLevel = new Label("Level:");
            TextField txtLevel = new TextField();
            
            Label lblmonth = new Label("Month enrollement: ");
            Choice choiceMonth = new Choice();
            choiceMonth.add("Jan");
            choiceMonth.add("Feb");
            choiceMonth.add("Mar");
            choiceMonth.add("Apr");
            choiceMonth.add("May");
            choiceMonth.add("Jun");
            choiceMonth.add("July");
            choiceMonth.add("Aug");
            choiceMonth.add("Sep");
            choiceMonth.add("Oct");
            choiceMonth.add("Nov");
            choiceMonth.add("Dec");

            String[] subjects = {"Science", "English", "History", "Malay", "Math"};
            for (String sub : subjects) {
                choice1.add(sub);
                choice2.add(sub);
                choice3.add(sub);
            }

            int y = 40, gap = 30, labelWidth = 120, fieldWidth = 200;
            lblName.setBounds(50, y, labelWidth, 25); 
            txtName.setBounds(180, y, fieldWidth, 25); 
            y += gap;
            lblPass.setBounds(50, y, labelWidth, 25); 
            txtPass.setBounds(180, y, fieldWidth, 25); 
            y += gap;
            lblEmail.setBounds(50, y, labelWidth, 25); 
            txtEmail.setBounds(180, y, fieldWidth, 25);
            y += gap;
            lblPhone.setBounds(50, y, labelWidth, 25); 
            txtPhone.setBounds(180, y, fieldWidth, 25);
            y += gap;
            lblIC.setBounds(50, y, labelWidth, 25); 
            txtIC.setBounds(180, y, fieldWidth, 25);
            y += gap;
            lblSubject1.setBounds(50, y, labelWidth, 25); 
            choice1.setBounds(180, y, fieldWidth, 25); 
            y += gap;
            lblSubject2.setBounds(50, y, labelWidth, 25); 
            choice2.setBounds(180, y, fieldWidth, 25); 
            y += gap;
            lblSubject3.setBounds(50, y, labelWidth, 25); 
            choice3.setBounds(180, y, fieldWidth, 25); 
            y += gap;
            lblLevel.setBounds(50, y, labelWidth, 25); 
            txtLevel.setBounds(180, y, fieldWidth, 25);
            y += gap;
            lblmonth.setBounds(50, y, labelWidth, 25); 
            choiceMonth.setBounds(180, y, fieldWidth, 25); 
            y += gap;

            Button btnSubmit = new Button(existingRecord == null ? "Register" : "Update");
            btnSubmit.setBounds(150, y + 10, 100, 30);
            Button btnCancel = new Button("Cancel");
            btnCancel.setBounds(200, 220, 80, 30);

            dialog.add(lblName); dialog.add(txtName);
            dialog.add(lblPass); dialog.add(txtPass);
            dialog.add(lblEmail); dialog.add(txtEmail);
            dialog.add(lblPhone); dialog.add(txtPhone);
            dialog.add(lblIC); dialog.add(txtIC);
            dialog.add(lblSubject1); dialog.add(choice1);
            dialog.add(lblSubject2); dialog.add(choice2);
            dialog.add(lblSubject3); dialog.add(choice3);
            dialog.add(lblLevel); dialog.add(txtLevel);
            dialog.add(lblmonth); dialog.add(choiceMonth);
            dialog.add(btnSubmit); dialog.add(btnCancel);

            // Prefill if editing
            if (existingRecord != null && existingRecord.length >= 9) {
                txtName.setText(existingRecord[0]);
                
                txtEmail.setText(existingRecord[2]);
                txtPhone.setText(existingRecord[3]);
                choice1.select(existingRecord[4]);
                choice2.select(existingRecord[5]);
                choice3.select(existingRecord[6]);
                choiceMonth.select(existingRecord[7]);
                txtLevel.setText(existingRecord[9]);
            }
            
            btnCancel.addActionListener(e -> dialog.dispose());
            btnSubmit.addActionListener(ev -> {
                String name = txtName.getText().trim();
                String pass = txtPass.getText().trim();
                String email = txtEmail.getText().trim();
                String phone = txtPhone.getText().trim();
                String subj1 = choice1.getSelectedItem();
                String subj2 = choice2.getSelectedItem();
                String subj3 = choice3.getSelectedItem();
                String IC = txtIC.getText().trim();
                String monthEnroll = choiceMonth.getSelectedItem();
                String level = txtLevel.getText().trim();

                if (existingRecord != null) {
                    // Delete old record
                    deleteRecord(stdFile, existingRecord[0]);
                }
                register(name, pass, email, phone, subj1, subj2, subj3, level, IC, monthEnroll, stdFile);

                JOptionPane.showMessageDialog(dialog, "Student record " + (existingRecord != null ? "updated" : "registered") + " successfully.");
                dialog.dispose();
                loadCardsFromFile(stdFile);
            });

            dialog.setVisible(true);
            
            
        
}           
       

        
         private void deleteRecord(String fileName, String nameToDelete) {
            try {
                File inputFile = new File(fileName);
                File tempFile = new File("temp.txt");

                BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.startsWith(nameToDelete + ",")) {
                        writer.write(line);
                        writer.newLine();
                    }
                }
                writer.close();
                reader.close();

                inputFile.delete();
                tempFile.renameTo(inputFile);
                loadCardsFromFile(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
     }

        

    public static void main(String[] args) {
        new ReceptionistDB();
       
    }
}
