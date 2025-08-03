package EmployeeManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.formdev.flatlaf.*;
import java.sql.*;
import java.lang.String;
public class Login extends  JFrame  implements ActionListener{

    JPasswordField  passwordTextField;
    JComboBox usernameBox;
    Home home;
    int access;

    public Login(){
        
        setBounds(150, 40, 950, 550);
        setTitle("Login");
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        JPanel goldPanel = new JPanel();
        goldPanel.setLayout(null);
        goldPanel.setBounds(getWidth()/2, 0, getWidth()/2, getHeight());
        goldPanel.setBackground(new Color(228,178,45));
        add(goldPanel);


        

        //USERNAME

        JLabel usernameLabel = new JLabel("المستخدم:");
        usernameLabel.setHorizontalAlignment(JLabel.RIGHT);
        usernameLabel.setBounds(250, 150, 100, 30);
        usernameLabel.setFont(new Font(null, 1,22));
        add(usernameLabel);
        
        Link link = new Link();
        ResultSet rs;
        
        usernameBox = new JComboBox();
        usernameBox.setFont(new Font(null, 0,15));
        usernameBox.addItem("");
        try{
            rs = link.s.executeQuery("select username from login_info");
            while(rs.next())
                usernameBox.addItem(rs.getString(1));                
        }catch(Exception e){e.printStackTrace();}
        
        usernameBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        usernameBox.setBounds(100, usernameLabel.getY()+40, 250, 30);
        add(usernameBox);

        //PASSWORD

        JLabel passwordLabel = new JLabel("كلمة السر:");
        passwordLabel.setHorizontalAlignment(JLabel.RIGHT);
        passwordLabel.setBounds(250, 230, 100, 30);
        passwordLabel.setFont(new Font(null, 1,22));
        add(passwordLabel);

        passwordTextField = new JPasswordField();
        passwordTextField.setBounds(100, 230+40, 250, 30);
        passwordTextField.setFont(new Font(null, 1,22));
        passwordTextField.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        add(passwordTextField);
        passwordTextField.addActionListener(e -> {
            EnterHome();
        });


        //LOGIN BUTTON

        JButton loginButton = new JButton("دخول");
        loginButton.setFont(new Font(null, 1, 20));
        loginButton.setBounds(150, 400, 140, 40);
        loginButton.setFocusable(false);
        loginButton.setBackground(new Color(228,178,45));
        loginButton.addActionListener(this);
        loginButton.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        add(loginButton);
        repaint();
        
        ImageIcon iconLogo = new ImageIcon(getClass().getResource("logo.jpg"));
       Image logo = iconLogo.getImage();
       Image scaledLogo = logo.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
       ImageIcon resizedIcon = new ImageIcon(scaledLogo);
        JLabel Logo = new JLabel(resizedIcon);
        Logo.setBounds(100,115,300,300);
        goldPanel.add(Logo);
        goldPanel.revalidate();
        goldPanel.repaint(); 

        
        
        


        
    }
    
    void EnterHome(){
        try {
            String username = usernameBox.getSelectedItem().toString();
            String password = passwordTextField.getText();

            Link link = new Link();
            
            String query = "Select * from login_info where username = '"+username+"' and password = '"+ password+"'";
            ResultSet rs = link.s.executeQuery(query);
            
            if (rs.next()) {
                access = Integer.valueOf(rs.getString(3));
                setVisible(false);
                link.c.close();
                link.s.close();
                System.out.print(username);
                new Home(access,username).setVisible(true);
            }else{JOptionPane.showMessageDialog(null,"كلمة السر خاطئة");}
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        EnterHome();
    }

    public static void main(String[] args) {
        
        FlatLightLaf.setup();
        new Login();
        
    }

}
