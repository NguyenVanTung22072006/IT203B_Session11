import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ss11_bai1 {
    static class DBContext {
        private static final String URL = "jdbc:mysql://localhost:3306/Hospital_DB";
        private static final String USER = "admin";
        private static final String PASSWORD = "med123";
        public static Connection getConnection() throws Exception {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }
    }

    static class PatientDAO {
        public void getPatients() {
            Connection conn = null;
            PreparedStatement ps = null;
            ResultSet rs = null;
            try {
                conn = DBContext.getConnection();
                String sql = "SELECT * FROM patients";
                ps = conn.prepareStatement(sql);
                rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println("Name: " + rs.getString("name"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try { if (rs != null) rs.close(); } catch (Exception e) {}
                try { if (ps != null) ps.close(); } catch (Exception e) {}
                try { if (conn != null) conn.close(); } catch (Exception e) {}
            }
        }
    }

    public static void main(String[] args) {
        PatientDAO dao = new PatientDAO();
        dao.getPatients();
    }
}