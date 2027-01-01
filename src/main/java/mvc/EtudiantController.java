package mvc;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import util.Db;
import util.Securite;

@WebServlet("/etudiant")
public class EtudiantController extends BaseController {
    private static final long serialVersionUID = 1L;

    @Override
    protected String role() { return "etudiant"; }

    @Override
    protected void charger(HttpServletRequest q, Object moi) {
        var notes = Db.query(NOTES + " where e.ID_STUDENT=?", moi);
        q.setAttribute("notes", notes);
        var classement = Db.query("select g.ID_STUDENT ID, sum(g.VALUE_GRADE*s.COEF)/sum(s.COEF) M from GRADES g join SUBJECTS s using(ID_SUBJECT) group by g.ID_STUDENT");
        double moyenne = classement.stream().filter(l -> l.get("ID").toString().equals(moi.toString()))
                .mapToDouble(l -> ((Number) l.get("M")).doubleValue()).findFirst().orElse(0);
        q.setAttribute("moyenne", moyenne);
        q.setAttribute("rang", notes.isEmpty() ? "-" : (1 + classement.stream().filter(l -> ((Number) l.get("M")).doubleValue() > moyenne).count()) + " / " + classement.size());
        q.setAttribute("eleve", Db.query(ETU + " where ID_STUDENT=?", moi).get(0).get("LABEL"));
        q.setAttribute("edt", Db.query(EDT + " where c.ID_GROUPE=(select ID_GROUPE from STUDENTS where ID_STUDENT=?)" + TRI, moi));
        q.setAttribute("aJustifier", Db.query("select a.ID_ABSENCE ID, concat(s.NAME_SUBJECT,' - ',a.DATE_ABSENCE) LABEL from ABSENCES a join SUBJECTS s using(ID_SUBJECT) where a.ID_STUDENT=? and not a.JUSTIFIED", moi));
        q.setAttribute("absences", Db.query(ABS + " where e.ID_STUDENT=?", moi));
        q.setAttribute("profs", Db.query(PROF));
        q.setAttribute("messages", Db.query(MSG + " where m.ID_STUDENT=?", moi));
    }

    @Override
    protected void agir(String action, String id, Object moi, HttpServletRequest q) {
        switch (action) {
            case "message" -> Db.exec("insert into MESSAGES(ID_STUDENT,ID_PROFESSOR,CONTENT) values(?,?,?)", moi, v(q, "prof"), v(q, "texte"));
            case "password" -> Db.exec("update STUDENTS set PASSWORD=? where ID_STUDENT=?", Securite.hacher(v(q, "mdp")), moi);
            case "justifier" -> Db.exec("update ABSENCES set REASON=? where ID_ABSENCE=? and ID_STUDENT=?", v(q, "motif"), id, moi);
            default -> { }
        }
    }
}
