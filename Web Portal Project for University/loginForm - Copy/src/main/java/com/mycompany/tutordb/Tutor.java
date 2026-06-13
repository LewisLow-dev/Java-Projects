/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.tutordb;
import com.mycompany.loginform.LoginForm;
import java.util.Scanner;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


/**
 *
 * @author User
 */


 class ReadFile{
    public String FileName;
     
    
     public static void Read(String FileName) {
        try {
            StringBuilder sb = new StringBuilder();
            File myObj = new File(FileName);
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                sb.append(myReader.nextLine()).append("\n");
            }
            Tutor.TutorFile = sb.toString();
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    
     public static void Split(String TutorFile){
        String rawData = TutorFile;
        
        String[] lines = rawData.split("\n");

        // Store data in rows and skip header
        String[] dataRows = new String[lines.length - 1];
        for (int i = 1; i < lines.length; i++) {
            dataRows[i - 1] = lines[i];
        }
        Tutor.dataRows = dataRows;
    }
}



public class Tutor{
    
    int tutorAccount;
    private Frame frame;
    String[] data3;
    public static String TutorFile;
    public static String[] dataRows;
    public static int LastAction = 0;
    static int max = 9999;
    String tutorFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\tutor.txt";
    String subjectFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\subjects.txt";
    String classFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\classinfo.txt";
    String stdFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\students.txt" ;
    String classroomImg = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\whiteboard.jpg" ;
    
     public Tutor(int tutorAccount) {
        this.tutorAccount = tutorAccount;
        
        try {
            File file = new File(tutorFile);
            Scanner scanner = new Scanner(file);

            // Count lines first (excluding header)
            int count = -1;
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                count++;
            }
            scanner.close();

            // Store lines into array
            data3 = new String[count];
            scanner = new Scanner(file);
            scanner.nextLine(); // Skip header
            int i = 0;
            while (scanner.hasNextLine()) {
                data3[i] = scanner.nextLine();
                i++;
            }
            scanner.close();

        } catch (Exception e) {
            System.out.println("Error loading tutor data.");
            e.printStackTrace();
            return;
        }
            TutorMenu();
    }
    
    private void TutorMenu(){
        this.frame = new Frame("Tutor");
        frame.setSize(900, 650);
        frame.setVisible(true);
        frame.setLayout(null);
        
         frame.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            System.exit(0);
        }
    });
        
        ReadFile.Read(classFile);
        ReadFile.Split(TutorFile);
        String[] data1 = Tutor.dataRows.clone();
        
        ReadFile.Read(subjectFile);
        ReadFile.Split(TutorFile);
        String[] data2 = Tutor.dataRows.clone();
        
        ReadFile.Read(tutorFile);
        ReadFile.Split(TutorFile);
        String[] data3 = Tutor.dataRows.clone();
        
        ReadFile.Read(stdFile);
        ReadFile.Split(TutorFile);
        String[] data4 = Tutor.dataRows.clone();
        
        Panel roleDisplayPanel;
        
        Button button1 = new Button("Add Class");
        button1.setBounds(570, 50, 80, 25);
        
        Button button2 = new Button("Student List");
        button2.setBounds(660, 50, 80, 25);
        
        // Removed the standalone "Edit Profile" button
        // Button button3 = new Button("Edit Profile");
        // button3.setBounds(750, 50, 80, 25);
        
        Button button4 = new Button("Logout");
        button4.setBounds(750, 520, 80, 25);
        
        Button button5 = new Button("Profile");
        button5.setBounds(480, 50, 80, 25);
        
        roleDisplayPanel = new Panel();
        roleDisplayPanel.setLayout(new GridLayout(0, 1, 10, 10));
        roleDisplayPanel.setBackground(Color.GRAY);
        roleDisplayPanel.setBounds(30, 100, 900, 420);
        
        //SHOW LAST ACTION
        if (LastAction == 1){
            Label Label2 = new Label("Class Added!");
            Label2.setBounds(50,520,300,25);
            frame.add(Label2);
        }
        if (LastAction == 2){
            Label Label2 = new Label("Class Deleted!");
            Label2.setBounds(50,520,300,25);
            frame.add(Label2);
        }
        if (LastAction == 3){
            Label Label2 = new Label("Class Updated!");
            Label2.setBounds(50,520,300,25);
            frame.add(Label2);
        }
        if (LastAction == 4){
            Label Label2 = new Label("Profile Updated");
            Label2.setBounds(50,520,300,25);
            frame.add(Label2);
        }
        
        // Extract Info
        int selectedIndex = this.tutorAccount;
        String[] fields2 = data3[selectedIndex].split(",");
        if (fields2.length >= 7) {
            Label Label1 = new Label("Welcome, " + fields2[0].trim() + "!");
            Label1.setBounds(50,50,200,25);
            frame.add(Label1);
        }
        
        frame.add(button1);
        frame.add(button2);
        // frame.add(button3);  - Removed
        frame.add(button4);
        frame.add(button5);
        frame.add(roleDisplayPanel);
        
        //ADD CLASS
        button1.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        
                        Dialog popup = new Dialog(frame, "Add Class", true);
                        popup.setLayout(null);
                        popup.setBounds(150,150,450,350);

                        //Create UI
                        Label Label1 = new Label("Class ID:");
                        Label1.setBounds(100,40,100,25);
                        Label Label2 = new Label("Class Start Time:");
                        Label2.setBounds(100,100,100,25);
                        Label Label3 = new Label("Class End Time:");
                        Label3.setBounds(100,130,100,25);
                        Label Label4 = new Label("Subject:");
                        Label4.setBounds(100,70,100,25);
                        Button Button1 = new Button("Add Class");
                        Button1.setBounds(125,200,75,25);
                        Button Button2 = new Button("Cancel");
                        Button2.setBounds(225,200,75,25);
                        TextField Field1 = new TextField(10);
                        Field1.setBounds(225,40,100,25);
                        Field1.setText("C00" + (data1.length + 1));
                        // Dropdown
                        Choice hourChoice, minuteChoice, hourChoice2, minuteChoice2, subjectChoice;
                        hourChoice = new Choice();
                        hourChoice.setBounds(225,100,50,25);
                        hourChoice2 = new Choice();
                        hourChoice2.setBounds(225,130,50,25);
                        minuteChoice = new Choice();
                        minuteChoice.setBounds(275,100,50,25);
                        minuteChoice2 = new Choice();
                        minuteChoice2.setBounds(275,130,50,25);
                        subjectChoice = new Choice();
                        subjectChoice.setBounds(225,70,100,25);

                         // Hour dropdown (0–23)
                        for (int i = 0; i < 24; i++) {
                            hourChoice.add(String.format("%02d", i));
                        }

                        for (int i = 0; i < 24; i++) {
                            hourChoice2.add(String.format("%02d", i));
                        }

                        // Minute dropdown (0–59)
                        for (int i = 0; i < 60; i++) {
                            minuteChoice.add(String.format("%02d", i));
                        }

                        for (int i = 0; i < 60; i++) {
                            minuteChoice2.add(String.format("%02d", i));
                        }

                        // Subject dropdown
                        for (String line : data2) {
                            String[] fields = line.split(",");
                            if (max >= data2.length) {
                                String subjects = fields[1].trim();
                                subjectChoice.add(subjects);
                            }
                        }

                        Button1.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                String ClassID = Field1.getText();
                                String StartTime = hourChoice.getSelectedItem() + ":" + minuteChoice.getSelectedItem();
                                String EndTime = hourChoice2.getSelectedItem() + ":" + minuteChoice2.getSelectedItem();
                                String Subject = subjectChoice.getSelectedItem();
                                String AddData = String.join("\n", data1);
                                AddData = "ClassID,Subject,Start Time,End Time \n" + AddData + "\n" + ClassID + "," + Subject + "," + StartTime + "," + EndTime;
                                FileWriter writer;
                                try {
                                    writer = new FileWriter(classFile);
                                    writer.write(AddData);
                                    writer.close();
                                } catch (IOException ex) {
                                    Logger.getLogger(Tutor.class.getName()).log(Level.SEVERE, null, ex);
                                }
                                LastAction = 1;
                                new Tutor(tutorAccount);
                                frame.dispose();
                                popup.dispose();                               
                            }
                        });

                        Button2.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                popup.dispose();
                            }
                        });

                        popup.add(Label1);
                        popup.add(Field1);
                        popup.add(Label4);
                        popup.add(subjectChoice);
                        popup.add(Label2);
                        popup.add(hourChoice);
                        popup.add(minuteChoice);
                        popup.add(Label3);
                        popup.add(hourChoice2);
                        popup.add(minuteChoice2);
                        popup.add(Button1);
                        popup.add(Button2);

                        popup.setVisible(true);
                }
        });
        
        //STUDENT LIST
        button2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        
                        Dialog popup = new Dialog(frame, "Students List", true);
                        popup.setLayout(null);
                        popup.setBounds(150,150,450,350);
                        
                        //Create UI
                        List studentList = new List(data4.length);
                        studentList.setBounds(50,50,200,200);
                        
                        Label Label1 = new Label("Subject Taken: ");
                        Label1.setBounds(275, 50, 200, 25);
                        
                        Label Label2 = new Label();
                        Label2.setBounds(275, 75, 200, 25);
                        
                        Label Label3 = new Label();
                        Label3.setBounds(275, 100, 200, 25);
                        
                        Label Label4 = new Label();
                        Label4.setBounds(275, 125, 200, 25);
                        
                        Button Button1 = new Button("Show Subject");
                        Button1.setBounds(275, 175, 100, 25);
                        
                        Button Button2 = new Button("Back");
                        Button2.setBounds(275, 210, 75, 25);
                      
                        // Add entries to the list
                        for (String line : data4) {
                            String[] fields = line.split(",");
                            if (max >= data4.length) {
                                String name = fields[0].trim();
                               
                                String sub1 = fields[4].trim(); 
                                String sub2 = fields[5].trim(); 
                                String sub3 = fields[6].trim(); 
                                studentList.add(name);
                            }
                        }
                        
                        //SHOW SUBJECT
                        Button1.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {                      
                                int selectedIndex = studentList.getSelectedIndex();
                                if (selectedIndex >= 0) {
                                    String[] fields = data4[selectedIndex].split(",");
                                    if (fields.length >= 7) {
                                        String sub1 = fields[4].trim(); 
                                        String sub2 = fields[5].trim(); 
                                        String sub3 = fields[6].trim(); 
                                        Label2.setText(sub1);
                                        Label3.setText(sub2);
                                        Label4.setText(sub3);
                                    }
                                }
                            }
                        });
                        
                        Button2.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                popup.dispose();
                            }
                        });
                                                
                        popup.add(studentList);
                        popup.add(Label1);
                        popup.add(Label2);
                        popup.add(Label3);
                        popup.add(Label4);
                        popup.add(Button1);
                        popup.add(Button2);
                        popup.setVisible(true);  
                    }
        });
        
        
        //EDIT PROFILE (Removed from main menu)
        /*
        button3.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        
                        Dialog popup = new Dialog(frame, "Edit Profile", true);
                        popup.setLayout(null);
                        popup.setBounds(150,150,450,350);
                        
                        //Create UI
                        Label Label1 = new Label("Name:");
                        Label1.setBounds(100,50,100,25);
                        Label Label2 = new Label("Email:");
                        Label2.setBounds(100,75,100,25);
                        
                        Label Label4 = new Label("Subject In Charge:");
                        Label4.setBounds(100,125,100,25);
                        Label Label5 = new Label("Level:");
                        Label5.setBounds(100,150,100,25);
                        Label Label6 = new Label("Contact Number:");
                        Label6.setBounds(100,175,100,25);
                        Button Button1 = new Button("Update");
                        Button1.setBounds(125,225,75,25);
                        Button Button2 = new Button("Cancel");
                        Button2.setBounds(225,225,75,25);
                        TextField Field1 = new TextField(30);
                        Field1.setBounds(205,50,150,25);
                        TextField Field2 = new TextField(30);
                        Field2.setBounds(205,75,150,25);
                        TextField Field3 = new TextField(12);
                        Field3.setBounds(205,100,150,25);
                        TextField Field4 = new TextField(15);
                        Field4.setBounds(205,175,150,25);
                        // Dropdown
                        Choice levelChoice, subjectChoice;
                        levelChoice = new Choice();
                        levelChoice.setBounds(205,150,150,25);
                        subjectChoice = new Choice();
                        subjectChoice.setBounds(205,125,150,25);

                        // Level dropdown (1-5)
                        for (int i = 1; i < 6; i++) {
                            levelChoice.add(String.format("%01d", i));
                        }

                        // Subject dropdown
                        for (String line : data2) {
                            String[] fields2 = line.split(",");
                            if (max >= data2.length) {
                                String subjects = fields2[1].trim();
                                subjectChoice.add(subjects);
                            }
                        }

                        // Extract Info
                        int selectedIndex = Tutor.this.tutorAccount;
                        String[] fields = data3[selectedIndex].split(",");
                        if (fields.length >= 3) {
                            Field1.setText(fields[0].trim()); //Name
                            Field2.setText(fields[2].trim()); //
                            Field4.setText(fields[3].trim());
                            subjectChoice.select(fields[4].trim());
                            Field3.setText(fields[5].trim());
                            levelChoice.select(fields[6].trim());
                        }

                        Button1.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                String blank1 = null;
                                String blank2 = null;

                                int selectedIndex = Tutor.this.tutorAccount;
                                String[] fields = data3[selectedIndex].split(",");
                                if (fields.length >= 3) {
                                    blank1 = (fields[1].trim());
                                    blank2 = (fields[2].trim());
                                }

                                String Name = Field1.getText();
                                String Email = Field2.getText();
                              
                                String ContactNum = Field4.getText();
                                String Level = levelChoice.getSelectedItem();
                                String Subject = subjectChoice.getSelectedItem();
                                data3[tutorAccount] = Name + "," + blank1 + "," + blank2 + "," + Email + "," + ContactNum + "," + Subject + "," + Level;
                                String AddData = String.join("\n", data3);
                                AddData = "Name,password,email,contact,subject,level,monthIncome\n" + AddData;
                                FileWriter writer;
                                try {
                                    writer = new FileWriter(tutorFile);
                                    writer.write(AddData);
                                    writer.close();
                                } catch (IOException ex) {

                                }
                                LastAction = 4;
                                frame.dispose();
                                new Tutor(tutorAccount);
                                popup.dispose();
                            }
                        });

                        Button2.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                popup.dispose();
                            }
                        });

                        popup.add(Label1);
                        popup.add(Field1);
                        popup.add(Label2);
                        popup.add(Field2);
                       
                        popup.add(Field3);
                        popup.add(Label4);
                        popup.add(subjectChoice);
                        popup.add(Label5);
                        popup.add(levelChoice);
                        popup.add(Label6);
                        popup.add(Field4);
                        popup.add(Button1);
                        popup.add(Button2);
                        popup.setVisible(true);  
                    }
        });
        */
        // Stop here
        
        //CARD AND FRAME SETUP
        int count = -1;
        for (String line : data1) {
            String[] fields = line.split(",");
            if (max >= data1.length) {
                count++;
                final int id = count;
                
                Panel card = new Panel();
                card.setLayout(null);
                card.setBackground(Color.DARK_GRAY);
                card.setPreferredSize(new Dimension(350, 100));
                
                // Load the image
                Canvas imgCanvas = new Canvas() {
                Image img = new ImageIcon(classroomImg)
                                .getImage()
                                .getScaledInstance(90, 80, Image.SCALE_SMOOTH);

                public void paint(Graphics g) {
                    g.drawImage(img, 0, 0, this);  // Draw from top-left
                    }
                };
                imgCanvas.setSize(90, 80);         // Set canvas size
                imgCanvas.setBounds(10, 10, 90, 80);  // Place it within the card

                card.add(imgCanvas);
                
                Label Label1 = new Label("Class ID: " + fields[0].trim());
                Label1.setBounds(120, 10, 200, 15);
                Label1.setForeground(Color.WHITE);
                card.add(Label1);
                
                Label Label2 = new Label("Subject: " + fields[1].trim());
                Label2.setBounds(120, 30, 200, 15);
                Label2.setForeground(Color.WHITE);
                card.add(Label2);
                
                Label Label3 = new Label("Start Time: " + fields[2].trim());
                Label3.setBounds(120, 50, 200, 15);
                Label3.setForeground(Color.WHITE);
                card.add(Label3);
                
                Label Label4 = new Label("End Time: " + fields[3].trim());
                Label4.setBounds(120, 70, 200, 15);
                Label4.setForeground(Color.WHITE);
                card.add(Label4);
                
                Button Button1 = new Button("Update");
                Button1.setBounds(650, 40, 80, 15);
                card.add(Button1);
                
                Button Button2 = new Button("Delete");
                Button2.setBounds(650, 70, 80, 15);
                card.add(Button2);
                
                //UPDATE CLASS
                Button1.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        
                        Dialog popup = new Dialog(frame, "Edit Class", true);
                        popup.setLayout(null);
                        popup.setBounds(150,150,450,350);

                        //Create UI
                        Label Label1 = new Label("Class ID:");
                        Label1.setBounds(100,40,100,25);
                        Label Label2 = new Label("Class Start Time:");
                        Label2.setBounds(100,100,100,25);
                        Label Label3 = new Label("Class End Time:");
                        Label3.setBounds(100,130,100,25);
                        Label Label4 = new Label("Subject:");
                        Label4.setBounds(100,70,100,25);
                        Button Button1 = new Button("Update Class");
                        Button1.setBounds(125,200,75,25);
                        Button Button2 = new Button("Cancel");
                        Button2.setBounds(225,200,75,25);
                        TextField Field1 = new TextField(10);
                        Field1.setBounds(225,40,100,25);
                        Field1.setText("C00" + (data1.length + 1));
                        // Dropdown
                        Choice hourChoice, minuteChoice, hourChoice2, minuteChoice2, subjectChoice;
                        hourChoice = new Choice();
                        hourChoice.setBounds(225,100,50,25);
                        hourChoice2 = new Choice();
                        hourChoice2.setBounds(225,130,50,25);
                        minuteChoice = new Choice();
                        minuteChoice.setBounds(275,100,50,25);
                        minuteChoice2 = new Choice();
                        minuteChoice2.setBounds(275,130,50,25);
                        subjectChoice = new Choice();
                        subjectChoice.setBounds(225,70,100,25);

                         // Hour dropdown (0–23)
                        for (int i = 0; i < 24; i++) {
                            hourChoice.add(String.format("%02d", i));
                        }

                        for (int i = 0; i < 24; i++) {
                            hourChoice2.add(String.format("%02d", i));
                        }

                        // Minute dropdown (0–59)
                        for (int i = 0; i < 60; i++) {
                            minuteChoice.add(String.format("%02d", i));
                        }

                        for (int i = 0; i < 60; i++) {
                            minuteChoice2.add(String.format("%02d", i));
                        }

                        // Subject dropdown
                        for (String line : data2) {
                            String[] fields = line.split(",");
                            if (max >= data2.length) {
                                String subjects = fields[1].trim();
                                subjectChoice.add(subjects);
                            }
                        }
                        
                        // Extract Info
                        int selectedIndex = id;
                        String[] fields = data1[selectedIndex].split(",");
                        if (fields.length >= 3) {
                            Field1.setText(fields[0].trim());
                            subjectChoice.select(fields[1].trim());
                        }

                        Button1.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                String ClassID = Field1.getText();
                                String StartTime = hourChoice.getSelectedItem() + ":" + minuteChoice.getSelectedItem();
                                String EndTime = hourChoice2.getSelectedItem() + ":" + minuteChoice2.getSelectedItem();
                                String Subject = subjectChoice.getSelectedItem();
                                data1[id] = ClassID + "," + Subject + "," + StartTime + "," + EndTime;
                                String AddData = String.join("\n", data1);
                                AddData = "ClassID,Subject,Start Time,End Time \n" + AddData;
                                FileWriter writer;
                                try {
                                    writer = new FileWriter(classFile);
                                    writer.write(AddData);
                                    writer.close();
                                } catch (IOException ex) {
                                    Logger.getLogger(Tutor.class.getName()).log(Level.SEVERE, null, ex);
                                }
                                LastAction = 3;
                                new Tutor(tutorAccount);
                                frame.dispose();
                                popup.dispose();
                            }
                        });

                        Button2.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                popup.dispose();
                            }
                        });

                        popup.add(Label1);
                        popup.add(Field1);
                        popup.add(Label4);
                        popup.add(subjectChoice);
                        popup.add(Label2);
                        popup.add(hourChoice);
                        popup.add(minuteChoice);
                        popup.add(Label3);
                        popup.add(hourChoice2);
                        popup.add(minuteChoice2);
                        popup.add(Button1);
                        popup.add(Button2);

                        popup.setVisible(true);                     
                    }
                });

                
                Button2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        
                        Dialog popup = new Dialog(frame, "Delete Class", true);
                        popup.setLayout(new FlowLayout());
                        popup.setBounds(250,250,250,150);

                        Label label = new Label("Are you sure you want to delete?");
                        Button button1 = new Button("Delete");
                        Button button2 = new Button("Cancel");

                        popup.add(label);
                        popup.add(button1);
                        popup.add(button2);
                        
                        //CANCEL
                        button2.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                popup.dispose();
                            }
                        });

                        // DELETE
                        button1.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                
                                int selectedIndex = id;
                                String[] newData = new String[data1.length - 1];

                                for (int i = 0, j = 0; i < data1.length; i++) {
                                    if (i == selectedIndex) continue;
                                    newData[j++] = data1[i];
                                }

                                String AddData = String.join("\n", newData);
                                AddData = "ClassID,Subject,Start Time,End Time \n" + AddData;
                                FileWriter writer;
                                try {
                                    writer = new FileWriter(classFile);
                                    writer.write(AddData);
                                    writer.close();
                                } catch (IOException ex) {
                                    Logger.getLogger(Tutor.class.getName()).log(Level.SEVERE, null, ex);
                                }
                                LastAction = 2;
                               new Tutor(tutorAccount);
                                frame.dispose();
                                
                                popup.dispose();
                            }
                        });
                        
                        popup.addWindowListener(new WindowAdapter() {
                            public void windowClosing(WindowEvent windowEvent){
                                popup.dispose();
                            }
                        });

                        popup.setVisible(true);
                    }
                });
                
                roleDisplayPanel.add(card);
            }
        }
        
        button4.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        frame.dispose();
                        LoginForm loginPage = new LoginForm();
                        loginPage.setVisible(true);
                    }
        });
        
        // VIEW PROFILE
button5.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        Dialog popup = new Dialog(frame, "Tutor Profile", true);
        popup.setLayout(null);
        popup.setBounds(150,150,450,350);

        // Create UI
        Label Labelrole = new Label("Role: Tutor");
        Labelrole.setBounds(100, 25, 200, 25);
        Label Label1 = new Label("Name:");
        Label1.setBounds(100,50,100,25);
        Label Label2 = new Label("Email:");
        Label2.setBounds(100,75,100,25);
        Label Label4 = new Label("Subject In Charge:");
        Label4.setBounds(100,125,120,25);
        Label Label5 = new Label("Level:");
        Label5.setBounds(100,150,100,25);
        Label Label6 = new Label("Contact Number:");
        Label6.setBounds(100,175,120,25);
        Label Label7 = new Label("Monthly Income:");
        Label7.setBounds(100, 200, 120, 25);

        Label value1 = new Label(); value1.setBounds(230,50,200,25);  // Name
        Label value2 = new Label(); value2.setBounds(230,75,200,25);  // Email
        Label value4 = new Label(); value4.setBounds(230,125,200,25); // Subject
        Label value5 = new Label(); value5.setBounds(230,150,200,25); // Level
        Label value6 = new Label(); value6.setBounds(230,175,200,25); // Contact
        Label value7 = new Label(); value7.setBounds(230, 200, 200, 25); // Income

        Button Button1 = new Button("Close");
        Button1.setBounds(175, 225, 75, 25);

        Button editButton = new Button("Edit Profile");
        editButton.setBounds(270, 225, 75, 25);

        // Extract Info and fix index problem
        int selectedIndex = Tutor.this.tutorAccount;
        String[] fields = data3[selectedIndex].split(",");
        if (fields.length >= 7) { // Corrected check from >= 8 to >= 7
            value1.setText(fields[0].trim()); // Name
            value2.setText(fields[2].trim()); // Email 
            value4.setText(fields[4].trim()); // Subject
            value5.setText(fields[5].trim()); // Level
            value6.setText(fields[3].trim()); // Contact
            value7.setText(fields[6].trim()); // Monthly Income (Corrected index from [7] to [6])
        }

        Button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                popup.dispose();
            }
        });

        editButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                popup.dispose(); // close current profile popup

                Dialog editPopup = new Dialog(frame, "Edit Profile", true);
                editPopup.setLayout(null);
                editPopup.setBounds(150, 150, 450, 350);

                // Create Edit UI
                Label Label1 = new Label("Name:");
                Label1.setBounds(100, 50, 100, 25);
                Label Label2 = new Label("Email:");
                Label2.setBounds(100, 75, 100, 25);
                Label Label4 = new Label("Subject In Charge:");
                Label4.setBounds(100, 125, 120, 25);
                Label Label5 = new Label("Level:");
                Label5.setBounds(100, 150, 100, 25);
                Label Label6 = new Label("Contact Number:");
                Label6.setBounds(100, 175, 120, 25);

                Button Button1 = new Button("Update");
                Button1.setBounds(125, 225, 75, 25);
                Button Button2 = new Button("Cancel");
                Button2.setBounds(225, 225, 75, 25);

                TextField Field1 = new TextField(30); // Name
                Field1.setBounds(205, 50, 150, 25);
                TextField Field2 = new TextField(30); // Email
                Field2.setBounds(205, 75, 150, 25);
                TextField Field4 = new TextField(15); // Contact
                Field4.setBounds(205, 175, 150, 25);

                Choice levelChoice = new Choice();
                levelChoice.setBounds(205, 150, 150, 25);
                for (int i = 1; i <= 5; i++) {
                    levelChoice.add(String.valueOf(i));
                }

                Choice subjectChoice = new Choice();
                subjectChoice.setBounds(205, 125, 150, 25);
                for (String line : data2) {
                    String[] fields2 = line.split(",");
                    if (fields2.length > 1) {
                        subjectChoice.add(fields2[1].trim());
                    }
                }

                // Load data into fields
                String[] editFields = data3[selectedIndex].split(",");
                if (editFields.length >= 7) { // Corrected check from >= 8 to >= 7
                    Field1.setText(editFields[0].trim()); // Name
                    Field2.setText(editFields[2].trim()); // Email
                    Field4.setText(editFields[3].trim()); // Contact
                    subjectChoice.select(editFields[4].trim()); // Subject
                    levelChoice.select(editFields[5].trim());   // Level
                }

                Button1.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        String name = Field1.getText().trim();
                        String password = editFields[1].trim();   // keep original
                        String email = Field2.getText().trim();
                        String contact = Field4.getText().trim();
                        String subject = subjectChoice.getSelectedItem();
                        String level = levelChoice.getSelectedItem();
                        String income = editFields[6].trim();     // Corrected index from [7] to [6]

                        data3[tutorAccount] = String.join(",", name, password, email, contact, subject, level, income);
                        String AddData = String.join("\n", data3);
                        AddData = "Name,password,email,contact,subject,level,monthIncome\n" + AddData;

                        try (FileWriter writer = new FileWriter(tutorFile)) {
                            writer.write(AddData);
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }

                        LastAction = 4;
                        frame.dispose();
                        new Tutor(tutorAccount);
                        editPopup.dispose();
                    }
                });

                Button2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        editPopup.dispose();
                    }
                });

                editPopup.add(Label1); editPopup.add(Field1);
                editPopup.add(Label2); editPopup.add(Field2);
                editPopup.add(Label4); editPopup.add(subjectChoice);
                editPopup.add(Label5); editPopup.add(levelChoice);
                editPopup.add(Label6); editPopup.add(Field4);
                editPopup.add(Button1); editPopup.add(Button2);

                editPopup.setVisible(true);
            }
        });

        popup.add(Labelrole);
        popup.add(Label1); popup.add(value1);
        popup.add(Label2); popup.add(value2); 
        popup.add(Label4); popup.add(value4);
        popup.add(Label5); popup.add(value5);
        popup.add(Label6); popup.add(value6);
        popup.add(Label7); popup.add(value7);
        popup.add(Button1);
        popup.add(editButton);

        popup.setVisible(true);  
    }
});


        
        ScrollPane scrollPane = new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);
        scrollPane.setBounds(30, 100, 800, 400); 
        scrollPane.add(roleDisplayPanel);  
        frame.add(scrollPane);
        
        
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent){
                frame.dispose();
            }
        });
        
        roleDisplayPanel.validate();
        roleDisplayPanel.repaint();
    }
                                                                                                                   

public class TutorLaucher {

    public static void main(String[] args) {
        
        new Tutor(0); // Pass a default or test index
    }
}
}