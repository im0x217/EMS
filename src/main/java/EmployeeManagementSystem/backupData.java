package EmployeeManagementSystem;

import java.io.*;
import java.sql.*;

public class backupData {

    private final String url = "jdbc:mysql://sql7.freesqldatabase.com:3306/sql7793325";
    private final String user = "sql7793325";
    private final String password = "kmintkYisK";
    private final String[] tables = { "employees", "login_info", "record", "salaries" };

    public backupData() {
        if (exportDatabase("backup.sql")) {
            System.out.println("Backup completed successfully.");
        } else {
            System.out.println("Backup failed.");
        }
    }

    public boolean exportDatabase(String outputFilePath) {
        try (Connection conn = DriverManager.getConnection(url, user, password);
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            for (String table : tables) {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + table);
                ResultSetMetaData meta = rs.getMetaData();
                int columnCount = meta.getColumnCount();

                while (rs.next()) {
                    StringBuilder insert = new StringBuilder("INSERT INTO " + table + " VALUES(");
                    for (int i = 1; i <= columnCount; i++) {
                        Object val = rs.getObject(i);
                        if (val == null) {
                            insert.append("NULL");
                        } else {
                            String str = val.toString().replace("'", "''");
                            insert.append("'").append(str).append("'");
                        }
                        if (i < columnCount)
                            insert.append(", ");
                    }
                    insert.append(");\n");
                    writer.write(insert.toString());
                }

                writer.write("\n\n");
                rs.close();
                stmt.close();
            }

            writer.flush();
            return true;

        } catch (SQLException | IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        // This would be called when the app closes
        new backupData();
    }
}
