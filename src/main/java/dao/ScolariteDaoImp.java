package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ScolariteDaoImp implements IScolariteDao {

	private static final String URL =
	        "jdbc:mysql://localhost:3306/DB_SCOLARITE_ISI_GA?useSSL=false&serverTimezone="
	        + java.util.TimeZone.getDefault().getID();
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL introuvable", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void execute(String sql, Object... params) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addProfessor(Professor p) {
        execute("insert into PROFESSORS(FIRST_NAME_PROFESSOR, LAST_NAME_PROFESSOR, EMAIL_PROFESSOR) values(?,?,?)",
                p.getFirstName(), p.getLastName(), p.getEmail());
    }

    @Override
    public List<Professor> getAllProfessor() {
        List<Professor> list = new ArrayList<>();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("select * from PROFESSORS");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Professor p = new Professor();
                p.setIdProfessor(rs.getInt("ID_PROFESSOR"));
                p.setFirstName(rs.getString("FIRST_NAME_PROFESSOR"));
                p.setLastName(rs.getString("LAST_NAME_PROFESSOR"));
                p.setEmail(rs.getString("EMAIL_PROFESSOR"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void assignProfessorToSubject(int idSubject, int idProfessor) {
        execute("update SUBJECTS set ID_PROFESSOR = ? where ID_SUBJECT = ?", idProfessor, idSubject);
    }

    @Override
    public void addGroupe(Groupe g) {
        execute("insert into GROUPES(NAME_GROUPE) values(?)", g.getNameGroupe());
    }

    @Override
    public List<Groupe> getAllGroupe() {
        List<Groupe> list = new ArrayList<>();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("select * from GROUPES");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Groupe g = new Groupe();
                g.setIdGroupe(rs.getInt("ID_GROUPE"));
                g.setNameGroupe(rs.getString("NAME_GROUPE"));
                list.add(g);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void assignStudentToGroupe(int idStudent, int idGroupe) {
        execute("update STUDENTS set ID_GROUPE = ? where ID_STUDENT = ?", idGroupe, idStudent);
    }

    @Override
    public List<Student> getStudentsByGroupe(int idGroupe) {
        List<Student> list = new ArrayList<>();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("select * from STUDENTS where ID_GROUPE = ?")) {
            ps.setInt(1, idGroupe);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = new Student();
                    s.setIdStudent(rs.getInt("ID_STUDENT"));
                    s.setFirstNameStudent(rs.getString("FIRST_NAME_STUDENT"));
                    s.setLastNameStudent(rs.getString("LAST_NAME_STUDENT"));
                    s.setDateBirthStudent(rs.getDate("DATE_BIRTH_STUDENT"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addAbsence(Absence a) {
        execute("insert into ABSENCES(ID_STUDENT, ID_SUBJECT, DATE_ABSENCE, JUSTIFIED) values(?,?,?,?)",
                a.getIdStudent(), a.getIdSubject(), a.getDateAbsence(), a.isJustified());
    }

    @Override
    public List<Absence> getAbsencesByStudent(int idStudent) {
        List<Absence> list = new ArrayList<>();
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("select * from ABSENCES where ID_STUDENT = ?")) {
            ps.setInt(1, idStudent);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Absence a = new Absence();
                    a.setIdAbsence(rs.getInt("ID_ABSENCE"));
                    a.setIdStudent(rs.getInt("ID_STUDENT"));
                    a.setIdSubject(rs.getInt("ID_SUBJECT"));
                    a.setDateAbsence(rs.getDate("DATE_ABSENCE"));
                    a.setJustified(rs.getBoolean("JUSTIFIED"));
                    list.add(a);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public int countSubjectsByProfessor(int idProfessor) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "select count(*) from SUBJECTS where ID_PROFESSOR = ?")) {
            ps.setInt(1, idProfessor);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
