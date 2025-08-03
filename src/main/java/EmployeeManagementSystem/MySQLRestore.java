package EmployeeManagementSystem;

import java.io.*;
import java.sql.*;

public class MySQLRestore {
    private String dbName;
    private String dbUser;
    private String dbPassword;
    private String dbHost;
    private String dbPort;
    private String backupFilePath;

    public MySQLRestore(String dbHost, String dbPort, String dbName, String dbUser, String dbPassword,
            String backupFilePath) {
        this.dbHost = dbHost;
        this.dbPort = dbPort;
        this.dbName = dbName;
        this.dbUser = dbUser;
        this.dbPassword = dbPassword;
        this.backupFilePath = backupFilePath;
    }

    public void restore() throws SQLException, IOException {
        String jdbcURL = "jdbc:mysql://" + dbHost + ":" + dbPort + "/" + dbName + "?allowMultiQueries=true";
        Connection conn = DriverManager.getConnection(jdbcURL, dbUser, dbPassword);
        Statement stmt = conn.createStatement();

        // Disable foreign key checks to allow table truncation
        stmt.execute("SET FOREIGN_KEY_CHECKS = 0;");
        DatabaseMetaData meta = conn.getMetaData();
        ResultSet tables = meta.getTables(null, null, "%", new String[] { "TABLE" });
        while (tables.next()) {
            String tableName = tables.getString("TABLE_NAME");
            stmt.execute("TRUNCATE TABLE `" + tableName + "`;");
        }
        stmt.execute("SET FOREIGN_KEY_CHECKS = 1;");

        // Read and execute SQL statements from file
        BufferedReader br = new BufferedReader(new FileReader(backupFilePath));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            sb.append(line);
            if (line.trim().endsWith(";")) {
                String query = sb.toString();
                stmt.execute(query);
                sb.setLength(0);
            }
        }

        br.close();
        stmt.close();
        conn.close();
    }
}
