/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentdb;
import com.mycompany.receptionistdb.ReceptionistDB;
import com.mycompany.loginform.LoginForm;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Assignment extends Frame {
    public String[] userRecord;
    
    private ReceptionistDB.DashboardFrame dashboard;
    String stdFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\students.txt" ;
    String rqtFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\request.txt";
    String scheduleFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\schedule.txt";
    
     public Assignment() {
        StudentMenu(); // Call the method to display the GUI
    }

    public void stdProfile(String[] record){
        this.userRecord = record;
    }
 
    public void showStdProfile() {        
        String[] data = this.userRecord;
        if (data == null || data.length < 10) {
            System.out.println("Profile data not found or invalid.");
            return;
        }
        
    Frame frame = new Frame("Student Profile");
    frame.setSize(400, 300);
    frame.setLayout(new GridLayout(6, 1));
    frame.setVisible(true);

    Label nameLabel = new Label("Name: " + data[0]);
    Label roleLabel = new Label("Role: Student");
    Label emailLabel = new Label("Email: " + data[2]);
    Label contactLabel = new Label("Contact Number: " + data[3]);
    Label subjectLabel = new Label("Subject: " + data[4] + "," + data[5] + "," + data[6]);
    Label monthEnrollLabel = new Label("Month of enrollment: " + data[7]);
    Label ICLabel = new Label("IC: " + data[8]);
    Label levelLabel = new Label("Level: " + data[9]);
    
    int btnWidth = 120, btnHeight=30;

    Button updateBtn = new Button("Update Profile");
    updateBtn.setBounds(150, 50, btnWidth, btnHeight);
    
    Button closeBtn = new Button("Close");
    closeBtn.setBounds(280, 50, btnWidth, btnHeight);

    updateBtn.addActionListener(e -> {
        frame.dispose();
        updateProfile(data);
    });

    closeBtn.addActionListener(e -> frame.dispose());

    frame.add(nameLabel);
    frame.add(roleLabel);
    frame.add(emailLabel);
    frame.add(contactLabel);
    frame.add(subjectLabel);
    frame.add(monthEnrollLabel);
    frame.add(ICLabel);
    frame.add(levelLabel);
    frame.add(updateBtn);
    frame.add(closeBtn);
    
    frame.add(updateBtn);
    frame.add(closeBtn);
    
    frame.setVisible(true);
        
    }
    
     void updateProfile(String[] data) {
        String tpNumber = getTextInput("Enter your password:").trim();

    if (tpNumber.isEmpty()) {
        showMessage("Password cannot be empty.");
        return;
    }

    File file = new File(stdFile);

    if (!file.exists()) {
        showMessage("Profile file not found.");
        return;
    }

    try {
        List<String> lines = new ArrayList<>();
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String header = reader.readLine(); // First line is header
        lines.add(header);

        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line);
        }
        reader.close();

        for (String entry : lines) {
            if (entry.toLowerCase().contains(tpNumber.toLowerCase())) {
                found = true;

                String[] fields = entry.split(",", -1);
                String name = getTextInput("Name: (" + fields[0] + ")");
                String email = getTextInput("Email: (" + fields[2] + ")");
                String contact = getTextInput("Contact No.: (" + fields[3] + ")");
                String subject1 = getTextInput("Subject 1: (" + fields[4] + ")");
                String subject2 = getTextInput("Subject 2: (" + fields[5] + ")");
                String subject3 = getTextInput("Subject 3: (" + fields[6] + ")");
                String month = getTextInput("Enrollment Month: (" + fields[7] + ")");
                String ic = getTextInput("IC: (" + fields[8] + ")");
                String level = getTextInput("Level: (" + fields[9] + ")");
               
                String updatedLine = String.join(",",
                    name.isEmpty() ? fields[0] : name,
                        tpNumber,
                        email.isEmpty() ? fields[2] : email,
                        contact.isEmpty() ? fields[3] : contact,
                        subject1.isEmpty() ? fields[4] : subject1,
                        subject2.isEmpty() ? fields[5] : subject2,
                        subject3.isEmpty() ? fields[6] : subject3,
                        month.isEmpty() ? fields[7] : month,
                        ic.isEmpty() ? fields[8] : ic,
                        level.isEmpty() ? fields[9] : level 
                );

                updatedLines.add(updatedLine);
            } else {
                updatedLines.add(entry);
            }
        }

        if (!found) {
            showMessage("Password not found.");
            return;
        }

        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        for (String updated : updatedLines) {
            writer.write(updated);
            writer.newLine();
        }
        writer.close();

        showMessage("Profile updated successfully.");

    } catch (IOException e) {
        showMessage("Error updating profile.");
    }
    }
    
    String getUsernameInput() {
    Dialog d = new Dialog(this, "Enter Username", true);
    d.setLayout(new FlowLayout());

    Label label = new Label("Username:");
    TextField inputField = new TextField(20);
    Button ok = new Button("OK");

    final String[] result = new String[1];

    ok.addActionListener(e -> {
        result[0] = inputField.getText();
        d.setVisible(false);
    });

    d.add(label);
    d.add(inputField);
    d.add(ok);
    d.setSize(300, 100);
    d.setVisible(true);

    return result[0]; // returns what the user typed
}
    
    String getTextInput(String title) {
    Dialog d = new Dialog(this, title, true);
    d.setLayout(new FlowLayout());

    Label label = new Label(title);
    TextField inputField = new TextField(30);
    Button ok = new Button("OK");

    final String[] result = new String[1];

    ok.addActionListener(e -> {
        result[0] = inputField.getText();
        d.setVisible(false);
    });

    d.add(label);
    d.add(inputField);
    d.add(ok);
    d.setSize(400, 120);
    d.setVisible(true);

    return result[0];
}
    String getChoiceInput(String title, String[] options) {
    Dialog d = new Dialog(this, title, true);
    d.setLayout(new FlowLayout());

    Label label = new Label("Select:");
    Choice choice = new Choice();

    // Add a return option first
    choice.add("<< Return without deleting >>");

    // Add all real options
    for (String opt : options) {
        choice.add(opt);
    }

    Button ok = new Button("OK");
    final String[] result = new String[1];

    ok.addActionListener(e -> {
        result[0] = choice.getSelectedItem();
        d.setVisible(false);
    });

    d.add(label);
    d.add(choice);
    d.add(ok);
    d.setSize(500, 150);
    d.setVisible(true);

    return result[0];
}
    

    public void StudentMenu() {
        setTitle("Student Menu");
        setSize(350, 350);
        setLayout(new GridLayout(7, 1, 10, 10));
        setLocationRelativeTo(null); // Center window
        setVisible(true);

        Label heading = new Label("Welcome, Student", Label.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 16));
        add(heading);

        Button scheduleBtn = new Button("View Class Schedule");
        Button sendRequestBtn = new Button("Send Change Request");
        Button deleteRequestBtn = new Button("Delete Pending Request");
        Button paymentBtn = new Button("View Payment Status");
        Button profileBtn = new Button("Update Profile");
        Button logoutBtn = new Button("Quit");

        add(scheduleBtn);
        add(sendRequestBtn);
        add(deleteRequestBtn);
        add(paymentBtn);
        add(profileBtn);
        add(logoutBtn);

        // Action listeners
        scheduleBtn.addActionListener(e -> viewSchedule());
        sendRequestBtn.addActionListener(e -> sendRequest());
        deleteRequestBtn.addActionListener(e -> deleteRequest());
        paymentBtn.addActionListener(e -> viewPayment());
        profileBtn.addActionListener(e -> showStdProfile());
        logoutBtn.addActionListener(e -> {
            dispose();
             LoginForm loginPage = new LoginForm();
             loginPage.setVisible(true);
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    // Stub methods (replace with real logic or file reading later)
    void viewSchedule() {
        
         String username = userRecord[0].trim();
         File file = new File(scheduleFile);

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        String line;
        boolean found = false;
        
        if((line = reader.readLine()) != null && line.startsWith("Name,")){
         //skip
        }

        while ((line = reader.readLine()) != null) {
            
            int commaIndex = line.indexOf(",");
            if(commaIndex == -1) continue;
            
            String name = line.substring(0, commaIndex).trim();
            String schedule = line.substring(commaIndex +1).trim();
            
            if(name.equalsIgnoreCase(username)){
                showMessage("Schedule for " + username + ":" + "\n" + schedule);
                
                found = true;
                break;
            }
           
        }

        if (!found) {
            showMessage("No schedule found for: " + username);
        }

    } catch (IOException e) {
        showMessage("Error reading schedule file.");
    }
    }

    void sendRequest() {
         String username = getUsernameInput().trim();
    if (username.isEmpty()) {
        showMessage("Username cannot be empty.");
        return;
    }

    String request = getTextInput("Enter your request:");
    if (request == null || request.trim().isEmpty()) {
        showMessage("Request cannot be empty.");
        return;
    }

    // Append to the file
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(rqtFile, true))) {
        writer.write("\n" + username + "," + request.trim());
        showMessage("Request saved successfully.");
    } catch (IOException e) {
        showMessage("Failed to save request.");
    }
    }

    void deleteRequest() {
        String username = getUsernameInput().trim();
    if (username.isEmpty()) {
        showMessage("Username cannot be empty.");
        return;
    }

    File file = new File(rqtFile);

    if (!file.exists()) {
        showMessage("No requests found.");
        return;
    }

    try {
        List<String> allLines = new ArrayList<>();
        List<String> userRequests = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        while ((line = reader.readLine()) != null) {
            allLines.add(line);
            if (line.toLowerCase().startsWith(username.toLowerCase() + ",")) {
                userRequests.add(line);
            }
        }
        reader.close();

        if (userRequests.isEmpty()) {
            showMessage("No requests found for user: " + username);
            return;
        }

        // Let user choose which request to delete
        String[] choices = userRequests.toArray(new String[0]);
        String selected = getChoiceInput("Select a request to delete:", choices);

        if (selected == null || selected.isEmpty()) {
            showMessage("No request selected.");
            return;
        }

        // Remove selected line from all lines
        allLines.remove(selected);

        // Save the updated list
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        for (String l : allLines) {
            writer.write(l);
            writer.newLine();
        }
        writer.close();

        showMessage("Request deleted:\n" + selected);

    } catch (IOException e) {
        showMessage("Error accessing request file.");
    }
    }

    void viewPayment() {
        showMessage("Payment status:\nTotal Due: RM250");
    }

    

    void showMessage(String msg) {
        Dialog d = new Dialog(this, "Info", true);
        d.setLayout(new FlowLayout());
        d.add(new Label(msg));
        Button ok = new Button("OK");
        d.add(ok);
        ok.addActionListener(e -> d.setVisible(false));
        d.setSize(300, 150);
        d.setVisible(true);
    }
    

    public static void main(String[] args) {
        new Assignment(); // Launch the student menu
    }
}
