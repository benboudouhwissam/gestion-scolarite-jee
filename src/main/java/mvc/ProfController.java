package mvc;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import service.PaieService;
import util.Db;
import util.Securite;

@WebServlet("/prof")
public class ProfController extends BaseController {
    private static final long serialVersionUID = 1L;

    @Override
    protected String role() { return "prof"; }

    @Override
    protected void charger(HttpServletRequest q, Object moi) {
        var mats = Db.query("select ID_SUBJECT ID, NAME_SUBJECT LABEL, HOURS HEURES from SUBJECTS where ID_PROFESSOR=?", moi);
        int h = mats.stream().mapToInt(m -> ((Number) m.get("HEURES")).intValue()).sum();
        PaieService paie = new PaieService();
        q.setAttribute("matieres", mats);
        q.setAttribute("heures", h);
        q.setAttribute("net", paie.netHeures(h));
        q.setAttribute("brut", paie.brutHeures(h));
        q.setAttribute("etudiants", Db.query(ETU));
        q.setAttribute("notes", Db.query(NOTES + " where s.ID_PROFESSOR=?", moi));
        q.setAttribute("absences", Db.query(ABS + " where s.ID_PROFESSOR=?", moi));
        q.setAttribute("messages", Db.query(MSG + " where m.ID_PROFESSOR=?", moi));
        q.setAttribute("aRepondre", Db.query("select m.ID_MESSAGE ID, concat(e.LAST_NAME_STUDENT,' : ',left(m.CONTENT,40)) LABEL from MESSAGES m join STUDENTS e using(ID_STUDENT) where m.ID_PROFESSOR=?", moi));
        q.setAttribute("edt", Db.query(EDT + " where s.ID_PROFESSOR=?" + TRI, moi));
    }

    // le professeur n'agit que sur ses propres matières
    @Override
    protected void agir(String action, String id, Object moi, HttpServletRequest q) {
        switch (action) {
            case "addNote" -> Db.exec("insert into GRADES(ID_STUDENT,ID_SUBJECT,VALUE_GRADE) select ?,ID_SUBJECT,? from SUBJECTS where ID_SUBJECT=? and ID_PROFESSOR=?",
                    v(q, "etudiant"), note(q), v(q, "matiere"), moi);
            case "editNote" -> Db.exec("update GRADES g join SUBJECTS s using(ID_SUBJECT) set g.VALUE_GRADE=? where g.ID_GRADE=? and s.ID_PROFESSOR=?", note(q), id, moi);
            case "delNote" -> Db.exec("delete g from GRADES g join SUBJECTS s using(ID_SUBJECT) where g.ID_GRADE=? and s.ID_PROFESSOR=?", id, moi);
            case "addAbs" -> Db.exec("insert into ABSENCES(ID_STUDENT,ID_SUBJECT,DATE_ABSENCE) select ?,ID_SUBJECT,? from SUBJECTS where ID_SUBJECT=? and ID_PROFESSOR=?",
                    v(q, "etudiant"), v(q, "date"), v(q, "matiere"), moi);
            case "password" -> Db.exec("update PROFESSORS set PASSWORD=? where ID_PROFESSOR=?", Securite.hacher(v(q, "mdp")), moi);
            case "addAnnonce" -> Db.exec("insert into ANNOUNCEMENTS(AUTHOR,CONTENT) select concat('Pr. ',LAST_NAME_PROFESSOR),? from PROFESSORS where ID_PROFESSOR=?", v(q, "texte"), moi);
            case "repondre" -> Db.exec("update MESSAGES set REPLY=? where ID_MESSAGE=? and ID_PROFESSOR=?", v(q, "texte"), id, moi);
            default -> { }
        }
    }

    private double note(HttpServletRequest q) {
        double n = Double.parseDouble(q.getParameter("note"));
        if (n < 0 || n > 20) throw new IllegalArgumentException();
        return n;
    }
}
