/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginform;
import com.mycompany.mavenproject1.Mavenproject1;
import com.mycompany.receptionistdb.ReceptionistDB;
import com.mycompany.tutordb.Tutor;
import com.mycompany.studentdb.Assignment;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
/**
 *
 * @author Loh Kah Kin
 */

public class LoginForm extends Frame implements ActionListener {
     
     Label lblUsername, lblPassword, lblMessage;
     TextField txtUsername, txtPassword;
     Button btnLogin, btnClear;
     String tutorFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\tutor.txt";
     String rcpFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\receptionist.txt";
     String adminFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\admin.txt";
     String stdFile = "loginForm - Copy\\src\\main\\java\\com\\mycompany\\students.txt" ;
     int attempt = 3;
     
     public LoginForm(){
         lblUsername = new Label("Username:");
        lblPassword = new Label("Password:");
        lblMessage = new Label("");
        lblMessage.setAlignment(Label.CENTER);
        txtUsername = new TextField();
        txtPassword = new TextField();
        btnLogin = new Button("Login");
        btnClear = new Button("Clear");

        txtPassword.setEchoChar('*');

        lblUsername.setBounds(50, 60, 80, 30);
        txtUsername.setBounds(140, 60, 150, 30);
        lblPassword.setBounds(50, 110, 80, 30);
        txtPassword.setBounds(140, 110, 150, 30);
        btnLogin.setBounds(90, 160, 80, 30);
        btnClear.setBounds(180, 160, 80, 30);
        lblMessage.setBounds(50, 200, 250, 30);
        

        btnLogin.addActionListener(this);
        btnClear.addActionListener(this);

        add(lblUsername);
        add(txtUsername);
        add(lblPassword);
        add(txtPassword);
        add(btnLogin);
        add(btnClear);
        add(lblMessage);

        setTitle("Login Form");
        setSize(350, 280);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
     }
     
      public String[] login(String name, String password) {
          // COmpare the name in all files
        String[] files = {rcpFile, tutorFile, adminFile, stdFile };
        for (String file : files) {
            try (Scanner reader = new Scanner(new File(file))) {
                while (reader.hasNextLine()) {
                    String[] parts = reader.nextLine().split(",");
                    if (parts.length >= 2 && parts[0].trim().equals(name) && parts[1].trim().equals(password)) {
                        System.out.println("You've login successfully!");
                        
                       char firstChar = Character.toLowerCase(password.charAt(0));       
                       switch(firstChar){
                           case 'a':
                             Mavenproject1 adminDashboard = new Mavenproject1(); 
                             adminDashboard.adProfile(parts);
                             adminDashboard.setVisible(true);
                             break;
                             
                           case 'r': 
                             ReceptionistDB rcpDashboard = new ReceptionistDB(); 
                              rcpDashboard.rcpProfile(parts);
                             rcpDashboard.setVisible(true);
                             break; 
                             
                            case 't':
                            try (Scanner tutorReader = new Scanner(new File(tutorFile))) {
                                int index = -1;
                                if(tutorReader.hasNextLine()) tutorReader.nextLine();
                                
                                while (tutorReader.hasNextLine()) {
                                    String line = tutorReader.nextLine();
                                    index++;
                                    
                                    String[] partsT = line.split(",");
                                    if (partsT.length >= 2 && partsT[0].trim().equals(name) && partsT[1].trim().equals(password)) {
                                        new Tutor(index); 
                                        break;
                                    }
                                  
                                }
                            } catch (FileNotFoundException ex) {
                                System.out.println("Error reading tutor file.");
                                ex.printStackTrace();
                            }
                            break;
                            
                            case 's':
                                Assignment stdDashboard = new Assignment(); 
                                stdDashboard.stdProfile(parts);
                                stdDashboard.setVisible(true);
                            break;
                           
                       }
                       return parts;
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Error reading file: " + file);
                e.printStackTrace();
            }
          }
        return null;
      }
      
      
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnClear) {
            txtUsername.setText("");
            txtPassword.setText("");
            lblMessage.setText("");
        } else if (e.getSource() == btnLogin) {
            String user = txtUsername.getText().trim();
            String pass = txtPassword.getText().trim();
            String[] data = login(user, pass);
            if (data == null) {
                 attempt -= 1;
                lblMessage.setText("Login error, you've " + attempt + "attempts left!");
                lblMessage.setForeground(Color.RED);
                if(attempt == 0){
                    System.exit(0);
                }
            } else {
                lblMessage.setText("Login successful.");
                lblMessage.setForeground(Color.GREEN);
                this.setVisible(false); // hide login form
            }
        }
    }

      
    public static void main(String[] args) {
        
     new LoginForm();
    }
}
