package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InfoDao {
    private static final String URL = "jdbc:mysql://localhost:3306/DB_SCOLARITE_ISI_GA?useSSL=false&serverTimezone="
            + java.util.TimeZone.getDefault().getID();

    // Chaque ligne : tableau des colonnes demandées, en texte
    private List<String[]> query(String sql, int id) {
        List<String[]> list = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(URL, "root", "");
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    int n = rs.getMetaData().getColumnCount();
                    while (rs.next()) {
                        String[] row = new String[n];
                        for (int i = 0; i < n; i++) row[i] = rs.getString(i + 1);
                        list.add(row);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<String[]> matieresDuProf(int idProf) {
        return query("select NAME_SUBJECT, HOURS from SUBJECTS where ID_PROFESSOR = ?", idProf);
    }

    public List<String[]> contactEtudiant(int idStudent) {
        return query("select EMAIL, PHONE from STUDENTS where ID_STUDENT = ?", idStudent);
    }
}
