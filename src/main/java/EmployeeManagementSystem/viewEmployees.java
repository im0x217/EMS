package EmployeeManagementSystem;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import javax.swing.JButton;
import java.awt.*;
import java.awt.event.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class viewEmployees extends JFrame implements ActionListener,ItemListener  {
    
    JTable Table;
    Choice choice;
    JTextField searchf;
    JButton searchbtn; 
    JButton updatebtn;
    JButton printbtn ;
    JButton deletebtn, recordbtn, refreshbtn;
    JPanel buttonsPanel;
    String[] branches = {"","الفرع الرئيسي","الفرع الثاني"};
    JComboBox branchBox = new JComboBox(branches);
    String[] jobs = {"","مبيعات الصالة","مبيعات الجملة","شيف","نظافة"};
    JComboBox jobBox = new JComboBox(jobs);
    JLabel[] totals = new JLabel[4];
    JLabel totalSalaries,totalCuts,totalBonuses,totalPay;
    ResultSet rs;
    Link link = new Link();
    int access;
    
    public viewEmployees(int passedAccess){
        access = passedAccess;
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                
                try {
                    link.c.close();
                    link.s.close();
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(viewEmployees.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
        
        
        setBounds(100,40,800,500);
        setBackground(new Color(230, 179, 30));
        setResizable(false);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        searchf = new JTextField();
    searchf.setBounds(554, 70, 233, 42);
    searchf.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
    searchf.setFont(new Font("Segoe UI", 1,20));
    searchf.setHorizontalAlignment(JTextField.RIGHT);
    add(searchf);
    searchf.addActionListener(e -> {searchEmployee();});
    
    branchBox.setBounds(555, 112, 232, 31);
    branchBox.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
    branchBox.addItemListener(this);
    branchBox.setFont(new Font(null,1,14));
    add(branchBox);
    
    jobBox.setBounds(324, 112, 232, 31);
    jobBox.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
    jobBox.addItemListener(this);
    jobBox.setFont(new Font(null,1,14));
    add(jobBox);
   
    buttonsPanel = new JPanel();
    buttonsPanel.setLayout(new GridLayout());
    buttonsPanel.setBounds(0,70,554,42);
    buttonsPanel.setBackground(Color.BLACK);
    add(buttonsPanel);
    
    searchbtn = new JButton("بحث");
    updatebtn = new JButton("تعديل");
    printbtn = new JButton("طباعة");
    deletebtn = new JButton("حذف");
    recordbtn = new JButton("السجل");
    refreshbtn = new JButton("الكل");
    
    JButton[] buttons = new JButton[6];
    buttons[5] = searchbtn;
    buttons[4] = refreshbtn;
    buttons[3] = updatebtn;
    buttons[2] = printbtn;
    buttons[1] = deletebtn;
    buttons[0] = recordbtn;
    
    for(int i=0;i<6;i++){
        buttons[i].setSize(90, 31);
        buttons[i].setLocation(465-i*96, 70);
        buttons[i].setFont(new Font("Segoe UI",1,24));
        buttons[i].setBackground(new Color(202, 202, 202));
        buttons[i].setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
        buttons[i].setFocusable(false);
        buttons[i].addActionListener(this);
        buttonsPanel.add(buttons[i]);
        
    }
    
    
    
    
        
        
        
        Table = new JTable(){
        @Override
            public boolean isCellEditable(int row, int column) {
                // Make all cells uneditable
                return false;
            }
        };
        Table.setFont(new Font("Segoe UI",1,12));
        JLabel searchlbl = new JLabel("الموظفين");
    try{
            rs = link.s.executeQuery("select * from employees");
            Table.setModel(DbUtils.resultSetToTableModel(rs));
            
        }catch(Exception e){e.printStackTrace();}
    
   

    
    JScrollPane jsp = new JScrollPane(Table);
    jsp.setBounds(0,142,800,270);
    add(jsp);
    
    JPanel totalsPanel = new JPanel();
    totalsPanel.setLayout(new FlowLayout());
    totalsPanel.setBounds(0,412,800,188);
    totalsPanel.setBackground(new Color(202, 202, 202));
    totalsPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
    add(totalsPanel);
    
    totalSalaries = new JLabel("lala");
    totalCuts = new JLabel("ss");
    totalBonuses = new JLabel("gg");
    totalPay = new JLabel("dd");
    
    totals[3] = totalSalaries;
    totals[2] = totalCuts;
    totals[1] = totalBonuses;
    totals[0] = totalPay;
    
    try{
        rs = link.s.executeQuery("select SUM(`الراتب`) from employees");
        rs.next();
        totals[3].setText("مجموع الرواتب:"+rs.getString(1)+"       ");
        
        rs = link.s.executeQuery("select SUM(`القيمة`) from salaries where `النوع` = 'خصم'");
        rs.next();
        totals[2].setText("الخصومات:"+rs.getString(1)+"        ");
        
        rs = link.s.executeQuery("select SUM(`القيمة`) from salaries where `النوع` = 'مكافئة'");
        rs.next();
        totals[1].setText("المكافئات:"+rs.getString(1)+"        ");
          
        rs = link.s.executeQuery("select(select sum(`الراتب`) from employees) +(select SUM(case when `النوع` = 'خصم' then -`القيمة` when `النوع` = 'مكافئة' then `القيمة`END) from salaries)");
        rs.next();
        totals[0].setText("الصافي:"+rs.getString(1));
    
    }catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
    
    
    for(int i=0;i<4;i++){
        
        totals[i].setFont(new Font(null,1,24));
        totalsPanel.add(totals[i]);
        
    }   
    
    JPanel header = new JPanel(); 
    header = new JPanel();
    header.setBounds(0, 0, 800, 70);
    header.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 3, true));
    header.setBackground(new Color(230, 179, 30));
    add(header);
        
    searchlbl.setBounds(650,10,120,40);
    searchlbl.setFont(new Font(null,1,38));
    header.add(searchlbl);
    
    
    
    
    
    
    
    repaint();
    
    }
        
        
   
    void searchEmployee(){
        try{
            ResultSet rs = link.s.executeQuery("select * from employees where الاسم = '"+searchf.getText()+"'");
            Table.setModel(DbUtils.resultSetToTableModel(rs));
            }
            catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
    }
    
    
    

    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()== searchbtn){ 
            searchEmployee();
        }
        else if(ae.getSource()==recordbtn){
            setVisible(false);
            new employeeRecord(Table.getModel().getValueAt(Table.getSelectedRow(),0).toString()).setVisible(true);
            
            
        }
        else if (ae.getSource() == updatebtn){
            String name = Table.getModel().getValueAt(Table.getSelectedRow(), 0).toString();
            String dateOfBirth = Table.getModel().getValueAt(Table.getSelectedRow(), 1).toString();
            String phone = Table.getModel().getValueAt(Table.getSelectedRow(), 2).toString();
            float salary = (float)Table.getModel().getValueAt(Table.getSelectedRow(), 3);
            setVisible(false);
            new AddEmployee(name,dateOfBirth,phone, salary,false,access);
            
        }
        else if (ae.getSource()==deletebtn){
            int row = Table.getSelectedRow();
            int option = JOptionPane.showConfirmDialog(
                        viewEmployees.this,
                        "هل انت متاكد ؟",
                        "",
                        JOptionPane.YES_NO_OPTION
                );
            if(option == JOptionPane.YES_OPTION){
            if(row>= 0){
                String name = Table.getModel().getValueAt(row, 0).toString();
                try{
                link.s.executeUpdate("DELETE FROM employees WHERE الاسم= '"+name+"'");
                rs = link.s.executeQuery("select * from employees");
                Table.setModel(DbUtils.resultSetToTableModel(rs));
                }catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
            }
            else{JOptionPane.showMessageDialog(null, "قم بتحديد الموظف المراد حذفه");}
            }
            
        }
        else if (ae.getSource()==refreshbtn){
            try{
                rs = link.s.executeQuery("select * from employees");
                Table.setModel(DbUtils.resultSetToTableModel(rs));
            
            }catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
            
        }
        else if (ae.getSource()==printbtn){
            String name =  Table.getValueAt(Table.getSelectedRow(), 0).toString();
            String salary, cuts, bonuses;
            int choice = JOptionPane.showConfirmDialog(null, "هل تريد صرف المرتب لهذا الموظف؟", " ", JOptionPane.YES_NO_CANCEL_OPTION);
            if(choice != JOptionPane.CANCEL_OPTION){
            try{
                   ResultSet rs;
                   
                   rs = link.s.executeQuery("select `الراتب` from employees where `الاسم` = '"+name+"';");
                   rs.next();
                   salary = rs.getString(1);
                   
                   rs = link.s.executeQuery("select ifnull(SUM(`القيمة`),0) from salaries where `النوع` = 'خصم' AND `الاسم` = '"+name+"';");
                   rs.next();
                   cuts = rs.getString(1);
                   
                   rs = link.s.executeQuery("select ifnull(SUM(`القيمة`),0) from salaries where `النوع` = 'مكافئة' AND `الاسم` = '"+name+"';");
                   rs.next();
                   bonuses = rs.getString(1);
                   
                   rs = link.s.executeQuery("select `القيمة`,`النوع`,`التاريخ`,`السبب` from salaries where `الاسم` = '"+name+"';");
                   JTable table = new JTable();
                   table.setModel(DbUtils.resultSetToTableModel(rs));
                   
                   rs = link.s.executeQuery("select(select `الراتب` from employees where `الاسم` = '"+name+"')+(select ifnull(SUM(case when `النوع` = 'خصم' then -`القيمة` when `النوع` = 'مكافئة' then `القيمة`END),0) from salaries where `الاسم` = '"+name+"' )");
                   rs.next();
                   String Sum = rs.getString(1);
                   new PrintPayment(name,salary,cuts,bonuses,table,Sum);
                   
            }catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
            
            }
            if(choice == JOptionPane.YES_OPTION){
            try{
            link.s.executeUpdate("delete from salaries where `الاسم` = '"+name+"';");
            JOptionPane.showMessageDialog(null, "تم صرف المرتب بنجاح");
            }catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent ie) {
        if(ie.getSource()==branchBox){
        try{
            ResultSet rs = link.s.executeQuery("select * from employees where `مكان العمل` = '"+branchBox.getSelectedItem().toString()+"' AND `الوظيفة` = '"+jobBox.getSelectedItem().toString()+"';");
            Table.setModel(DbUtils.resultSetToTableModel(rs));
            }
            catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
        }
        
        else if(ie.getSource()==jobBox){
        try{
            ResultSet rs = link.s.executeQuery("select * from employees where `مكان العمل` = '"+branchBox.getSelectedItem().toString()+"' AND `الوظيفة` = '"+jobBox.getSelectedItem().toString()+"';");
            Table.setModel(DbUtils.resultSetToTableModel(rs));
            }
            catch(Exception e){JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");}
        }
    }
}
