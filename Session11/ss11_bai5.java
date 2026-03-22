import java.sql.*;
import java.util.*;

class Doctor {
    String id;
    String name;
    String specialty;
    public Doctor(String id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
    }
}

class DBContext {
    private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
    private static final String USER = "admin";
    private static final String PASSWORD = "med123";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class DoctorDAO {
    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM Doctors");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Doctor(
                        rs.getString("doctor_id"),
                        rs.getString("full_name"),
                        rs.getString("specialty")
                ));
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi lấy danh sách");
        }
        return list;
    }

    public boolean addDoctor(Doctor d) {
        String sql = "INSERT INTO Doctors VALUES (?, ?, ?)";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.id);
            ps.setString(2, d.name);
            ps.setString(3, d.specialty);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi thêm bác sĩ: " + e.getMessage());
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public void countBySpecialty() {
        String sql = "SELECT specialty, COUNT(*) AS total FROM Doctors GROUP BY specialty";
        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString("specialty") + ": " + rs.getInt("total"));
            }
        } catch (Exception e) {
            System.out.println("Lỗi thống kê");
        }
    }
}

class DoctorService {
    DoctorDAO dao = new DoctorDAO();
    public void showDoctors() {
        List<Doctor> list = dao.getAllDoctors();
        if (list.isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }
        for (Doctor d : list) {
            System.out.println(d.id + " | " + d.name + " | " + d.specialty);
        }
    }

    public void addDoctor(Scanner sc) {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();
        System.out.print("Nhập tên: ");
        String name = sc.nextLine();
        System.out.print("Nhập chuyên khoa: ");
        String spec = sc.nextLine();
        if (name.isEmpty()) {
            System.out.println("Tên không được rỗng!");
            return;
        }
        boolean result = dao.addDoctor(new Doctor(id, name, spec));
        if (result) {
            System.out.println("Thêm thành công");
        }
    }
    public void statistic() {
        dao.countBySpecialty();
    }
}

public class ss11_bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorService service = new DoctorService();
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ");
            System.out.println("3. Thống kê chuyên khoa");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    service.showDoctors();
                    break;
                case 2:
                    service.addDoctor(sc);
                    break;
                case 3:
                    service.statistic();
                    break;
                case 4:
                    System.out.println("Thoát...");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}