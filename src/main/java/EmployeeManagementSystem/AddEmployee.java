package EmployeeManagementSystem;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.lang.String;
import com.github.lgooddatepicker.components.DatePicker;

public class AddEmployee extends JFrame implements ActionListener {
    
    JLabel label, namelbl, dateOfBirthlbl, phonelbl, salarylbl,branchlbl,joblbl,healthlbl;
    JLabel[] labels = new JLabel[7];
    JTextField namef, dateOfBirthf, phonef, salaryf;
    String[] branches = {"الفرع الرئيسي","الفرع الثاني"};
    String[] jobs = {"مبيعات الصالة","مبيعات الجملة","شيف","نظافة"};
    JComboBox branchBox , jobBox;
    JTextField[] textFields = new JTextField[5];
    JButton updatebtn , backbtn;
    JPanel panel = new JPanel(); 
    JPanel header;
    DatePicker datePicker = new DatePicker();
    Link link;
    int access;
    Boolean switcher;
    String oldName;
    
    public AddEmployee(String name, String dateOfBirth, String phone, float salary,Boolean passedSwitcher, int passedAccess){
        access = passedAccess;
        switcher = passedSwitcher;
        oldName = name;
        
        setSize(800,500);
        setLayout(null);
        setBackground(new Color(230, 179, 30));
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
        
        
        header = new JPanel();
        header.setBounds(0, 0, 800, 70);
        header.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        header.setBackground(new Color(230, 179, 30));
        add(header);
        
        panel.setBounds(0, 70, 800, 430);
        panel.setBackground(new Color(202, 202, 202));
        panel.setLayout(null);
        add(panel);
        
        

        if(switcher)label = new JLabel("اضافة موظف");else{label = new JLabel("تعديل بيانات موظف");}
        label.setBounds(300,15,200,50);
        label.setFont(new Font(null, 1, 50));
        label.setForeground(new Color(52, 52, 5));
        header.add(label);
        
        namelbl = new JLabel("الاسم:");
        dateOfBirthlbl = new JLabel("تاريخ الميلاد:");
        phonelbl = new JLabel("الهاتف:");
        salarylbl = new JLabel("الراتب:");
        branchlbl = new JLabel("الفرع:");
        joblbl = new JLabel("الوظيفة:");
        healthlbl = new JLabel("الشهادة الصحية:");
        
        labels[0] = namelbl;
        labels[1] = dateOfBirthlbl;
        labels[2] = phonelbl;
        labels[3] = salarylbl;
        labels[4] = branchlbl;
        labels[5] = joblbl;
        labels[6] = healthlbl;
        
        for(int i=0;i<7;i++){
            labels[i].setBounds(670,50+i*80,100,40);
            labels[i].setFont(new Font(null, 1, 30));
            labels[i].setForeground(new Color(52, 52, 5));
            labels[i].setHorizontalAlignment(JLabel.RIGHT);
            panel.add(labels[i]);
        }
        
        labels[1].setBounds(611,130,160,50);
        labels[4].setBounds(290,50,100,40);
        labels[5].setBounds(290,130,100,40);
        labels[6].setBounds(300,210,120,40);
        labels[6].setFont(new Font(null, 1, 22));
        
        
        branchBox = new JComboBox(branches);
        branchBox.setEditable(false);
        branchBox.setBounds(100,50,200,40);
        branchBox.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        branchBox.setBackground(Color.WHITE);
        branchBox.setFont(new Font(null,1,27));
        panel.add(branchBox);
        
        jobBox = new JComboBox(jobs);
        jobBox.setEditable(false);
        jobBox.setBounds(100,130,200,40);
        jobBox.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        jobBox.setBackground(Color.WHITE);
        jobBox.setFont(new Font(null,1,27));
        panel.add(jobBox);
        
        datePicker.setBounds(100,210,200,40);
        datePicker.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        datePicker.setBackground(Color.WHITE);
        datePicker.setFont(new Font(null,1,27));
        
        panel.add(datePicker);
        
        
        
        
        namef = new JTextField(name);
        dateOfBirthf = new JTextField(dateOfBirth);
        phonef = new JTextField(phone);
        salaryf = new JTextField((String.valueOf(salary)));
        
        textFields[0] = namef;
        textFields[1] = dateOfBirthf;
        textFields[2] = phonef;
        textFields[3] = salaryf;
        
        
        for(int i=0;i<4;i++){
            textFields[i].setBounds(430,50+i*80,200,40);
            textFields[i].setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
            textFields[i].setFont(new Font(null, 0, 24));
            textFields[i].setHorizontalAlignment(JLabel.RIGHT);
            panel.add(textFields[i]);
        }
        
        
        if(switcher)updatebtn = new JButton("اضافة");else{updatebtn = new JButton("تعديل");}
        updatebtn.setBounds(250, 290, 100, 40);
        updatebtn.setFocusable(false);
        updatebtn.setFont(new Font(null, 1, 27));
        updatebtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        updatebtn.setBackground(new Color(230, 179, 30));
        updatebtn.addActionListener(this);
        panel.add(updatebtn);
        
        
        backbtn = new JButton("رجوع");
        backbtn.setBounds(100,290, 100, 40);
        backbtn.setFocusable(false);
        backbtn.setFont(new Font(null, 1, 27));
        backbtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        backbtn.setBackground(new Color(230, 179, 30));
        backbtn.addActionListener(this);
        panel.add(backbtn);
        
        repaint();
        
        
    }
    
    
    
    
    
    
  
    

   
    
    @Override
    public void actionPerformed(ActionEvent ae) {
            if(ae.getSource()==updatebtn){
            String newName = namef.getText();
            String dateOfBirth = dateOfBirthf.getText();
            String phone = phonef.getText();
            String salary = salaryf.getText();
            String healthDate = datePicker.getDateStringOrEmptyString();
            
            if(switcher){try{
            link = new Link();
            link.s.executeUpdate("insert into employees values('"+newName+"','"+dateOfBirth+"','"+phone+"','"+salary+"','"+branchBox.getSelectedItem().toString()+"','"+jobBox.getSelectedItem().toString()+"','"+healthDate+"')");
            JOptionPane.showInternalMessageDialog(null,"تمت اضافة الموظف بنجاح");

            }catch(Exception e){JOptionPane.showMessageDialog(null, "هناك موظف بهذا الاسم");}
            
            }else{
            try{
            link = new Link();
            link.s.executeUpdate("update employees set `الاسم` = '"+newName+"', `تاريخ الميلاد` = '"+dateOfBirth+"', `الهاتف` = '"+phone+"', `الراتب` = '"+salary+"', `مكان العمل` = '"+branchBox.getSelectedItem().toString()+"', `الوظيفة` = '"+jobBox.getSelectedItem().toString()+"', `الشهادة الصحية` = '"+healthDate+"' where `الاسم` = '"+oldName+"'");
            JOptionPane.showInternalMessageDialog(null,"تم تعديل الموظف بنجاح");
            link.c.close();
            link.s.close();

            }catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر تعديل الموظف");}
            }
               
        }else{
            setVisible(false);
            }
            
        
    }

 public static void main(String[] args) {
        
        FlatLightLaf.setup();
        new AddEmployee("","","",15,true,0);
        
    }
    

    
    
    
}
