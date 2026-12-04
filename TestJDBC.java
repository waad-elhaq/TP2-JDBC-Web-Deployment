import java.sql.*;

public class TestJDBC {
    private static final String URL = "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        PreparedStatement pstSelect = null;
        PreparedStatement pstInsert = null;
        PreparedStatement pstUpdate = null;
        PreparedStatement pstDelete = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Liste initiale des etudiants");
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            afficherResultSet(rs);
            rs.close();

            System.out.println("\n--- Etudiants de la section GL ---");
            pstSelect = con.prepareStatement("SELECT * FROM students WHERE section = ?");
            pstSelect.setString(1, "GL");
            rs = pstSelect.executeQuery();
            afficherResultSet(rs);
            rs.close();

            pstInsert = con.prepareStatement("INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
            pstInsert.setString(1, "Sami");
            pstInsert.setString(2, "GL");
            pstInsert.setDouble(3, 16.5);
            int rowsInserted = pstInsert.executeUpdate();
            System.out.println("\nINSERT -> Lignes affectees : " + rowsInserted);

            pstUpdate = con.prepareStatement("UPDATE students SET grade = ? WHERE name = ?");
            pstUpdate.setDouble(1, 18.0);
            pstUpdate.setString(2, "Sami");
            int rowsUpdated = pstUpdate.executeUpdate();
            System.out.println("UPDATE -> Lignes affectees : " + rowsUpdated);

            pstDelete = con.prepareStatement("DELETE FROM students WHERE name = ?");
            pstDelete.setString(1, "Sami");
            int rowsDeleted = pstDelete.executeUpdate();
            System.out.println("DELETE -> Lignes affectees : " + rowsDeleted);

            System.out.println("\n--- Verification finale de la table ---");
            rs = st.executeQuery("SELECT * FROM students");
            afficherResultSet(rs);

        } catch (ClassNotFoundException e) {
            System.err.println("Pilote JDBC introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
            try { if (st != null) st.close(); } catch (SQLException ignored) {}
            try { if (pstSelect != null) pstSelect.close(); } catch (SQLException ignored) {}
            try { if (pstInsert != null) pstInsert.close(); } catch (SQLException ignored) {}
            try { if (pstUpdate != null) pstUpdate.close(); } catch (SQLException ignored) {}
            try { if (pstDelete != null) pstDelete.close(); } catch (SQLException ignored) {}
            try { if (con != null) con.close(); } catch (SQLException ignored) {}
        }
    }

    private static void afficherResultSet(ResultSet rs) throws SQLException {
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String section = rs.getString("section");
            double grade = rs.getDouble("grade");
            System.out.printf("ID: %d | Nom: %s | Section: %s | Note: %.2f%n", id, name, section, grade);
        }
    }
}