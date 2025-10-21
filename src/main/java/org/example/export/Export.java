package org.example.export;
import org.example.database.Database;
import org.example.models.CustomerTurnover;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
public class Export {

    public static void exportData(List<CustomerTurnover> customerTurnovers) throws SQLException {
        String dateSuffix = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String tableName = "test_export_" + dateSuffix;

        Connection conn = Database.getConnection();

        // Create table if not exists
        createTableIfNotExists(conn, tableName);

        // Insert or update data
        upsertData(conn, tableName, customerTurnovers);
    }

    private static void createTableIfNotExists(Connection conn, String tableName) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS " + tableName + " (" +
                    "CustomerID BIGINT PRIMARY KEY, " +
                    "Email VARCHAR(255), " +
                    "CA DECIMAL(10, 2))";
            stmt.executeUpdate(sql);
        }
    }

    private static void upsertData(Connection conn, String tableName, List<CustomerTurnover> customerTurnovers) throws SQLException {
        String sql = "INSERT INTO " + tableName + " (CustomerID, Email, CA) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE Email = VALUES(Email), CA = VALUES(CA)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);
            for (CustomerTurnover ct : customerTurnovers) {
                pstmt.setLong(1, ct.getCustomerID());
                pstmt.setString(2, ct.getEmail());
                pstmt.setBigDecimal(3, ct.getTurnover());
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            conn.commit();
            conn.setAutoCommit(true);
        }
    }}
