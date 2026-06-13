/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;
import com.mycompany.loginform.LoginForm;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
/**
 *
 * @author Loh Kah Kin
 */

public class Mavenproject1 extends Frame implements ActionListener {

     
     public static String[] dataRows;
     public static int SelectedClass;
     public static int adminAccount = 0;
     String tutorFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\tutor.txt";
     String rcpFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\receptionist.txt";
     String adminFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\admin.txt";
     String defaultImg = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\Unknown_person.jpg";
     private String[] userRecord;
     int btnWidth = 120, btnHeight=30;
     
     public void adProfile(String[] record){
         this.userRecord = record;
     }
    
    public Mavenproject1() {
        setLayout(null);
        DashboardFrame dashboard = new DashboardFrame("admin");
        dashboard.setVisible(true);
        
        try(Scanner reader = new Scanner(new File(adminFile))){
            if(reader.hasNextLine()){
                String line = reader.nextLine();
                adProfile(line.split(","));
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
       public void showAdminProfile() {        
        String[] data = this.userRecord;
        if (data == null || data.length < 5) {
            System.out.println("Profile data not found or invalid.");
            return;
    }

    Frame frame = new Frame("Admin Profile");
    frame.setSize(400, 300);
    frame.setLayout(new GridLayout(6, 1));
    frame.setVisible(true);

    Label nameLabel = new Label("Name: " + data[0]);
    Label emailLabel = new Label("Email: " + data[2]);
    Label contactLabel = new Label("Contact Number: " + data[3]);

    Button updateBtn = new Button("Update Profile");
    Button closeBtn = new Button("Close");

    updateBtn.addActionListener(e -> {
        frame.dispose();
        openUpdateAdminDialog(data);
    });

    closeBtn.addActionListener(e -> frame.dispose());

    frame.add(nameLabel);
    frame.add(emailLabel);
    frame.add(contactLabel);
   
    frame.add(updateBtn);
    frame.add(closeBtn);
    
    frame.setVisible(true);
}
       
       public void openUpdateAdminDialog(String[] currentData) {
    Dialog dialog = new Dialog(this, "Update Admin Profile", true);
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
            showAdminProfile(); // Show updated profile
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
}

    
    public void actionPerformed(ActionEvent e) {}
        
    public String register(String name, String password, String email, String phone, String subject, String level, String monthIncome, String fileName) {
    name = name.trim();

    try {
        File file = new File(fileName);

        // Ensure file exists, create with header if needed
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                if (fileName.equals(tutorFile)) {
                    writer.write("Name,Password,Email,Phone,Subject,Level,MonthlyIncome"); // tutor
                } else {
                    writer.write("Name,Password,Email,Phone"); //receptionist
                }
                writer.newLine();
            }
        }

        // Check for duplicate name
        try (Scanner reader = new Scanner(file)) {
            if (reader.hasNextLine()) reader.nextLine(); // Skip header
            while (reader.hasNextLine()) {
                String[] record = reader.nextLine().split(",");
                if (record.length > 0 && record[0].trim().equalsIgnoreCase(name)) {
                    return "Username already exists";
                }
            }
        }

        // Append new record
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            String line;
            if (fileName.equals(tutorFile)) {
                line = String.join(",", name, password, email, phone,subject, level, monthIncome);
            } else {
                line = String.join(",", name, password, email, phone);
            }
            writer.newLine();
            writer.write(line);
            // Ensure the next record starts on a new line
        }

        return name + " is registered successfully!";

    } catch (IOException e) {
        e.printStackTrace();
        return "An error occurred during registration: " + e.getMessage();
    }
}



    public class DashboardFrame extends Frame {
        TextField txtSearch;
        Button btnRegister, btnLogout, btnRegister2, btnProfile;
        Panel roleDisplayPanel;
        ScrollPane scrollPane;
        
        
        public DashboardFrame(String username) {
            setTitle("Admin Dashboard");
            setSize(1000, 650);
            setLayout(null);

            txtSearch = new TextField("Search name...");
            txtSearch.setBounds(30, 50, 250, 30);
            txtSearch.addTextListener(e -> filterCardsByName(txtSearch.getText().toLowerCase()));
            add(txtSearch);

            btnRegister = new Button("Register a new tutor");
            btnRegister.setBounds(470, 50, 140, 30);
            btnRegister.addActionListener(e -> openRegisterDialog(tutorFile));
            add(btnRegister);

            btnRegister2 = new Button("Register a new receptionist");
            btnRegister2.setBounds(620, 50, 180, 30);
            btnRegister2.addActionListener(e -> openRegisterDialog(rcpFile));
            add(btnRegister2);

            btnLogout = new Button("Logout");
            btnLogout.setBounds(820, 50, 100, 30);
            btnLogout.addActionListener(e -> {
                this.dispose();
                LoginForm loginPage = new LoginForm();
                loginPage.setVisible(true);
            });
            add(btnLogout);
            
            btnProfile = new Button("Profile");
            btnProfile.setBounds(30, 600, 100, 30);
            btnProfile.addActionListener(e -> showAdminProfile());
            add(btnProfile);

            roleDisplayPanel = new Panel();
            roleDisplayPanel.setLayout(new GridLayout(0, 1, 10, 10));
            roleDisplayPanel.setBackground(Color.DARK_GRAY);

            scrollPane = new ScrollPane();
            scrollPane.setBounds(30, 100, 920, 500);
            scrollPane.add(roleDisplayPanel);
            add(scrollPane);

            loadCardsFromFile(tutorFile);
            loadCardsFromFile(rcpFile);

            addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent we) {
                    System.exit(0);
                }
            });
        }

        private void loadCardsFromFile(String fileName) {
            roleDisplayPanel.removeAll();
            try (Scanner reader = new Scanner(new File(fileName))) {
                if(reader.hasNextLine()){
                    reader.nextLine();
                }
                while (reader.hasNextLine()) {
                    String[] record = reader.nextLine().split(",");
                    if (record.length >= 11) {
                        roleDisplayPanel.add(createTutorCard(record));
                    } else if (fileName.equals(rcpFile) && record.length >= 4) {
                        roleDisplayPanel.add(createReceptionistCard(record));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            roleDisplayPanel.revalidate();
            roleDisplayPanel.repaint();
        }
        
       

        private Panel createTutorCard(String[] record) {
    String name = record[0];
    String id = record[1];
    String email = record[2];
    String phone = record[3];
    String subject = record[4];
    String level = record[5];
    String monthIncome = record[6];
    
    Panel card = new Panel(new BorderLayout());
    card.setPreferredSize(new Dimension(500, 120));
    card.setBackground(new Color(60, 60, 60));

    // LEFT: Image Canvas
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

    // CENTER: Tutor Info
    Panel infoPanel = new Panel();
    infoPanel.setLayout(new GridLayout(3, 1));
    infoPanel.setBackground(new Color(60, 60, 60));

    Label label1 = new Label("Name: " + name);
    Label label2 = new Label("Email: " + email);
    Label label3 = new Label("Contact No: " + phone);
    Label label4 =  new Label("Subject: " + subject);
    Label label6 = new Label("Level: " + level);
    Label label5 = new Label("Role: Tutor" );

    for (Label lbl : new Label[]{label1, label2, label3, label4, label5, label6}) {
        lbl.setForeground(Color.WHITE);
        infoPanel.add(lbl);
    }

    card.add(infoPanel, BorderLayout.CENTER);

    // BOTTOM: Buttons Panel
    Panel btnPanel = new Panel(new FlowLayout(FlowLayout.RIGHT));
    btnPanel.setBackground(new Color(60, 60, 60));

    Button reportBtn = new Button("Monthly Report");
    reportBtn.addActionListener(e -> {
        JOptionPane.showMessageDialog(null,
                "Monthly Report for " + name +
                        "\nSubject: " + subject +
                        "\nMonth income: " + monthIncome);
    });

    Button deleteBtn = new Button("Delete");
    deleteBtn.addActionListener(e -> deleteRecord(tutorFile, name));

    btnPanel.add(reportBtn);
    btnPanel.add(deleteBtn);

    card.add(btnPanel, BorderLayout.SOUTH);

    return card;
}
        
        private Panel createReceptionistCard(String[] record) {
    String name = record[0];
    String email = record[2];
    String phone = record[3];

    Panel card = new Panel(new BorderLayout());
    card.setPreferredSize(new Dimension(500, 120));
    card.setBackground(new Color(60, 60, 60));

    // LEFT: Image Panel with Canvas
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

    // CENTER: Info Panel
    Panel infoPanel = new Panel(new GridLayout(3, 1));
    infoPanel.setBackground(new Color(60, 60, 60));

    Label label1 = new Label("Name: " + name);
    Label label2 = new Label("Email: " + email);
    Label label3 = new Label("Contact No: " + phone);
    Label label4 = new Label("Role: Receptionist");

    for (Label lbl : new Label[]{label1, label2, label3, label4}) {
        lbl.setForeground(Color.WHITE);
        infoPanel.add(lbl);
    }

    card.add(infoPanel, BorderLayout.CENTER);

    // BOTTOM: Button Panel
    Panel btnPanel = new Panel(new FlowLayout(FlowLayout.RIGHT));
    btnPanel.setBackground(new Color(60, 60, 60));

   

    Button deleteBtn = new Button("Delete");
    deleteBtn.addActionListener(e -> deleteRecord(rcpFile, name));

   
    btnPanel.add(deleteBtn);

    card.add(btnPanel, BorderLayout.SOUTH);

    return card;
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

        if (file.equals(tutorFile)) {
            return "T00" + (count + 1);
        } else {
            return "R00" + (count + 1);
        }
    }

        
        
        

      private void filterCardsByName(String searchText) {
    roleDisplayPanel.removeAll();
    searchText = searchText.trim().toLowerCase();  // normalize input

    try (Scanner reader = new Scanner(new File(tutorFile))) {
        if (reader.hasNextLine()) reader.nextLine(); // skip header

        while (reader.hasNextLine()) {
            String[] record = reader.nextLine().split(",");
            if (record.length >= 1 && record[0].toLowerCase().contains(searchText)) {
                roleDisplayPanel.add(createTutorCard(record));
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    roleDisplayPanel.revalidate();
    roleDisplayPanel.repaint();
}


        private void openRegisterDialog(String fileName) {
            
            Dialog dialog = new Dialog(this, "Register New Role", true);
            dialog.setSize(400, 400);
            dialog.setLayout(null);

            Label lblName = new Label("Name:");
            TextField txtName = new TextField();

            Label lblPass = new Label("Password:");
            Label txtPass = new Label(generatePassword(fileName));
            
            
            Label lblEmail = new Label("Email:");
            TextField txtEmail = new TextField();
            
            Label lblPhone = new Label("Phone:");
            TextField txtPhone = new TextField();

            Label lblSubject = new Label("Subject:");
            Choice subjectChoice = new Choice();
            
            Label lblLevel = new Label("Level:");
            TextField txtLevel = new TextField();
          
            
            Label lblMonth = new Label("Monthly income:");
            TextField txtMonth = new TextField();

            if (fileName.equals(tutorFile)) {
                subjectChoice.add("Science");
                subjectChoice.add("English");
                subjectChoice.add("History");
                subjectChoice.add("Malay");
                subjectChoice.add("Math");
                
            }

            Button btnSubmit = new Button("Register");
            Button btnCancel = new Button("Cancel");
            


            int y = 40, gap = 30, labelWidth = 100, fieldWidth = 200;
            lblName.setBounds(50, y, labelWidth, 25);
            txtName.setBounds(160, y, fieldWidth, 25);
            y += gap;
            lblPass.setBounds(50, y, labelWidth, 25);
            txtPass.setBounds(160, y, fieldWidth, 25);
            y += gap;
            lblEmail.setBounds(50, y, labelWidth, 25);
            txtEmail.setBounds(160, y, fieldWidth, 25);
            y += gap;
            lblPhone.setBounds(50, y, labelWidth, 25);
            txtPhone.setBounds(160, y, fieldWidth, 25);
            y += gap;
           
            
            if (fileName.equals(tutorFile)) {
                lblSubject.setBounds(50, y, labelWidth, 25);
                subjectChoice.setBounds(160, y, fieldWidth, 25);
                dialog.add(lblSubject);
                dialog.add(subjectChoice);
                y += gap;
                lblLevel.setBounds(50, y, labelWidth, 25);
                txtLevel.setBounds(160, y, fieldWidth, 25);
                dialog.add(lblLevel);
                dialog.add(txtLevel);
                y += gap;
                lblMonth.setBounds(50, y, labelWidth, 25);
                txtMonth.setBounds(160, y, fieldWidth, 25);
                dialog.add(lblMonth);
                dialog.add(txtMonth);
                 y += gap;
            }
            btnSubmit.setBounds(140, y + 10, 100, 30);
            btnCancel.setBounds(250, y + 10, 100, 30);
            
            dialog.add(lblName); dialog.add(txtName);
            dialog.add(lblPass); dialog.add(txtPass);
            dialog.add(lblEmail); dialog.add(txtEmail);
            dialog.add(lblPhone); dialog.add(txtPhone);
            
            dialog.add(btnSubmit); dialog.add(btnCancel);
            
            btnCancel.addActionListener(e -> dialog.dispose());
            btnSubmit.addActionListener(ev -> {
                String result = register(
                    txtName.getText().trim(),
                    txtPass.getText(),
                    txtEmail.getText().trim(),
                    txtPhone.getText().trim(),
                   
                    fileName.equals(tutorFile) ? subjectChoice.getSelectedItem() : "-",
                    fileName.equals(tutorFile) ? txtLevel.getText().trim() : "-",
                    fileName.equals(tutorFile) ? txtMonth.getText().trim() : "-",
                    fileName
                );
                JOptionPane.showMessageDialog(dialog, result);
                dialog.dispose();
                loadCardsFromFile(fileName);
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
        new Mavenproject1();
    }
}



