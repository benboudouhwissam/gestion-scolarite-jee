package mvc;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import util.Db;
import util.Securite;

@WebServlet({"/login", "/logout"})
public class LoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest q, HttpServletResponse r) throws ServletException, IOException {
        if (q.getServletPath().equals("/logout")) { q.getSession().invalidate(); r.sendRedirect("login"); return; }
        q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q, r);
    }

    @Override
    protected void doPost(HttpServletRequest q, HttpServletResponse r) throws IOException {
        q.setCharacterEncoding("UTF-8");
        HttpSession s = q.getSession();
        String role = q.getParameter("role"), email = BaseController.v(q, "email"), mdp = BaseController.v(q, "mdp");
        Object uid = null;
        if ("admin".equals(role) && "admin".equals(mdp)) uid = 0;
        else if ("etudiant".equals(role) || "prof".equals(role)) {
            String table = role.equals("prof") ? "PROFESSORS" : "STUDENTS";
            String cle = role.equals("prof") ? "ID_PROFESSOR" : "ID_STUDENT";
            String colonne = role.equals("prof") ? "EMAIL_PROFESSOR" : "EMAIL";
            for (var t : Db.query("select " + cle + " ID, PASSWORD from " + table + " where " + colonne + "=?", email)) {
                String stocke = (String) t.get("PASSWORD");
                if (!Securite.verifier(mdp, stocke)) continue;
                uid = t.get("ID");
                if (!stocke.startsWith("pbkdf2:"))
                    Db.exec("update " + table + " set PASSWORD=? where " + cle + "=?", Securite.hacher(mdp), uid);
                break;
            }
        }
        if (uid == null) { s.setAttribute("erreur", "Identifiants incorrects."); r.sendRedirect("login"); return; }
        q.changeSessionId();
        s.setAttribute("role", role);
        s.setAttribute("uid", uid);
        r.sendRedirect(role);
    }
}
