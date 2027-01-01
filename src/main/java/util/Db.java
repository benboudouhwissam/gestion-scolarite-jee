package util;

import java.sql.*;
import java.util.*;

public class Db {
    private static final String URL = "jdbc:mysql://localhost:3306/DB_SCOLARITE_ISI_GA?useSSL=false&serverTimezone="
            + TimeZone.getDefault().getID();

    private static PreparedStatement prepare(Connection c, String sql, Object... p) throws SQLException {
        PreparedStatement ps = c.prepareStatement(sql);
        for (int i = 0; i < p.length; i++) ps.setObject(i + 1, p[i]);
        return ps;
    }

    private static Connection open() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, "root", "");
    }

    public static List<Map<String, Object>> query(String sql, Object... p) {
        try (Connection c = open(); PreparedStatement ps = prepare(c, sql, p); ResultSet rs = ps.executeQuery()) {
            List<Map<String, Object>> list = new ArrayList<>();
            ResultSetMetaData m = rs.getMetaData();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= m.getColumnCount(); i++) row.put(m.getColumnLabel(i).toUpperCase(), rs.getObject(i));
                list.add(row);
            }
            return list;
        } catch (Exception e) { throw new RuntimeException(e); }
    }

    public static void exec(String sql, Object... p) {
        try (Connection c = open(); PreparedStatement ps = prepare(c, sql, p)) {
            ps.executeUpdate();
        } catch (Exception e) { throw new RuntimeException(e); }
    }

    public static String h(Object o) {
        return o == null ? "" : o.toString().replace("&", "&amp;").replace("<", "&lt;").replace("\"", "&quot;");
    }
}
