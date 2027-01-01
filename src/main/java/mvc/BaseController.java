package mvc;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import util.Db;

public abstract class BaseController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected static final String ETU = "select ID_STUDENT ID, concat(FIRST_NAME_STUDENT,' ',LAST_NAME_STUDENT) LABEL, EMAIL, PHONE, DATE_BIRTH_STUDENT NAISSANCE from STUDENTS";
    protected static final String PROF = "select ID_PROFESSOR ID, concat(FIRST_NAME_PROFESSOR,' ',LAST_NAME_PROFESSOR) LABEL, EMAIL_PROFESSOR EMAIL from PROFESSORS";
    protected static final String NOTES = "select g.ID_GRADE ID, concat(e.FIRST_NAME_STUDENT,' ',e.LAST_NAME_STUDENT) ETUDIANT, s.NAME_SUBJECT MATIERE, g.VALUE_GRADE NOTE from GRADES g join STUDENTS e using(ID_STUDENT) join SUBJECTS s using(ID_SUBJECT)";
    protected static final String ABS = "select a.ID_ABSENCE ID, concat(e.FIRST_NAME_STUDENT,' ',e.LAST_NAME_STUDENT) ETUDIANT, s.NAME_SUBJECT MATIERE, a.DATE_ABSENCE JOUR, if(a.JUSTIFIED,'Oui','Non') JUSTIFIEE, a.REASON MOTIF from ABSENCES a join STUDENTS e using(ID_STUDENT) join SUBJECTS s using(ID_SUBJECT)";
    protected static final String MSG = "select m.ID_MESSAGE ID, concat(e.FIRST_NAME_STUDENT,' ',e.LAST_NAME_STUDENT) ETUDIANT, p.LAST_NAME_PROFESSOR PROF, m.CONTENT TEXTE, m.SENT_AT ENVOYE, m.REPLY REPONSE from MESSAGES m join STUDENTS e using(ID_STUDENT) join PROFESSORS p using(ID_PROFESSOR)";
    protected static final String EDT = "select c.ID_COURSE ID, c.DAY_NAME JOUR, c.START_AT DEBUT, c.END_AT FIN, s.NAME_SUBJECT MATIERE, g.NAME_GROUPE GROUPE, c.ROOM SALLE from SCHEDULE c join SUBJECTS s using(ID_SUBJECT) join GROUPES g using(ID_GROUPE)";
    protected static final String TRI = " order by field(c.DAY_NAME,'Lundi','Mardi','Mercredi','Jeudi','Vendredi','Samedi'), c.START_AT";

    // Chaque espace définit son rôle, son affichage et ses actions
    protected abstract String role();
    protected abstract void charger(HttpServletRequest q, Object moi);
    protected abstract void agir(String action, String id, Object moi, HttpServletRequest q);

    @Override
    protected void doGet(HttpServletRequest q, HttpServletResponse r) throws ServletException, IOException {
        HttpSession s = q.getSession();
        if (!role().equals(s.getAttribute("role"))) { r.sendRedirect("login"); return; }
        q.setAttribute("annonces", Db.query("select ID_ANNOUNCEMENT ID, AUTHOR AUTEUR, CONTENT TEXTE, SENT_AT ENVOYE from ANNOUNCEMENTS order by SENT_AT desc limit 5"));
        charger(q, s.getAttribute("uid"));
        q.getRequestDispatcher("/WEB-INF/views/" + role() + ".jsp").forward(q, r);
    }

    @Override
    protected void doPost(HttpServletRequest q, HttpServletResponse r) throws IOException {
        q.setCharacterEncoding("UTF-8");
        HttpSession s = q.getSession();
        if (!role().equals(s.getAttribute("role"))) { r.sendRedirect("login"); return; }
        try {
            agir(String.valueOf(q.getParameter("action")), v(q, "id"), s.getAttribute("uid"), q);
        } catch (RuntimeException e) {
            s.setAttribute("erreur", "Opération refusée : vérifiez les champs.");
        }
        r.sendRedirect(role());
    }

    protected static String v(HttpServletRequest q, String n) {
        String x = q.getParameter(n);
        return x == null || x.isBlank() ? null : x.trim();
    }
}
