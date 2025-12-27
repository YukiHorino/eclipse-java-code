package NightBatchSample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class NightBatch {

    public static void main(String[] args) {

        System.out.println("[INFO] NightBatch start");

        String jdbcUrl = "jdbc:mariadb://127.0.0.1:3306/batch_execution_log";
        String user = "root";
        String password = "";

        String sql =
            "INSERT INTO batch_execution_log " +
            "(batch_name, status, message, executed_at) " + // ★仕込み①
            "VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(jdbcUrl, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.println("[INFO] DB connected");

            ps.setString(1, "NightBatch");
            ps.setString(2, "SUCCESS");
            ps.setString(3, "正常終了");
            ps.setTimestamp(4, new Timestamp(System.currentTimeMillis()));

            ps.executeUpdate();

            System.out.println("[INFO] Insert success");

        } catch (Exception e) {
            System.err.println("[ERROR] Batch failed");
            System.err.println("[ERROR] SQL=" + sql);
            System.err.println("[ERROR] Message=" + e.getMessage());
        }

        System.out.println("[INFO] NightBatch end");
    }
}
