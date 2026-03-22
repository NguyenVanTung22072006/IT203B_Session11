import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class ss11_bai2 {
    static class DBContext {
        private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
        private static final String USER = "admin";
        private static final String PASSWORD = "med123";
        public static Connection getConnection() throws Exception {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

    public static void main(String[] args) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = DBContext.getConnection();
            stmt = conn.createStatement();
            String sql = "SELECT medicine_name, stock FROM Pharmacy";
            rs = stmt.executeQuery(sql);
            boolean isEmpty = true;
            while (rs.next()) {
                isEmpty = false;
                String name = rs.getString("medicine_name");
                int stock = rs.getInt("stock");
                System.out.println("Thuốc: " + name + " | Tồn kho: " + stock);
            }
            if (isEmpty) {
                System.out.println("Danh mục thuốc đang trống");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}