package EmployeeManagementSystem;

import java.sql.*;

public class Link {

    Connection c;
    Statement s;

    public Link() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://sql7.freesqldatabase.com:3306/sql7793325", "sql7793325",
                    "kmintkYisK");
            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
