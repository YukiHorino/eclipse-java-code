import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class Main {

    public static void main(String[] args) {

        System.out.println("[INFO] 夜間バッチ開始");

        String jdbcUrl = "jdbc:mariadb://127.0.0.1:3306/batch_execution_log"; // ★ここを修正
        String user = "root";
        String password = "";

        String sql =
            "INSERT INTO batch_execution_log " +
            "(batch_name, status, message, executed_at) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(jdbcUrl, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.println("[INFO] DB接続成功");

            ps.setString(1, "NightBatchSample");
            ps.setString(2, "SUCCESS");
            ps.setString(3, "正常終了（Javaから）");
            ps.setTimestamp(4, new Timestamp(System.currentTimeMillis()));

            ps.executeUpdate();

            System.out.println("[INFO] DB登録成功");

        } catch (Exception e) {
            System.err.println("[ERROR] DB登録中にエラー発生");
            e.printStackTrace();
        }

        System.out.println("[INFO] 夜間バッチ終了");
    }
}
