package mvc;

import java.util.Map;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import service.PaieService;
import util.Db;

@WebServlet("/admin")
public class AdminController extends BaseController {
    private static final long serialVersionUID = 1L;

    @Override
    protected String role() { return "admin"; }

    @Override
    protected void charger(HttpServletRequest q, Object moi) {
        q.setAttribute("etudiants", Db.query(ETU));
        var profs = Db.query(PROF);
        PaieService paie = new PaieService();
        for (Map<String, Object> p : profs) {
            var t = Db.query("select coalesce(sum(HOURS),0) H from SUBJECTS where ID_PROFESSOR=?", p.get("ID"));
            int h = ((Number) t.get(0).get("H")).intValue();
            p.put("HEURES", h);
            p.put("BRUT", paie.brutHeures(h));
            p.put("NET", paie.netHeures(h));
        }
        q.setAttribute("profs", profs);
        q.setAttribute("matieres", Db.query("select s.ID_SUBJECT ID, s.NAME_SUBJECT LABEL, s.HOURS HEURES, s.COEF, p.LAST_NAME_PROFESSOR PROF from SUBJECTS s left join PROFESSORS p using(ID_PROFESSOR)"));
        q.setAttribute("groupes", Db.query("select g.ID_GROUPE ID, g.NAME_GROUPE LABEL, count(e.ID_STUDENT) EFFECTIF from GROUPES g left join STUDENTS e using(ID_GROUPE) group by g.ID_GROUPE, g.NAME_GROUPE"));
        q.setAttribute("absences", Db.query(ABS));
        q.setAttribute("messages", Db.query(MSG));
        q.setAttribute("edt", Db.query(EDT + TRI));
        bulletin(q);
    }

    private void bulletin(HttpServletRequest q) {
        String id = q.getParameter("bulletin");
        if (id == null || !id.matches("\\d{1,9}")) return;
        var eleve = Db.query(ETU + " where ID_STUDENT=?", id);
        if (eleve.isEmpty()) return;
        var lignes = Db.query("select s.NAME_SUBJECT MATIERE, g.VALUE_GRADE NOTE, s.COEF from GRADES g join SUBJECTS s using(ID_SUBJECT) where g.ID_STUDENT=?", id);
        double total = 0, coefs = 0;
        for (var n : lignes) {
            double c = n.get("COEF") == null ? 1 : ((Number) n.get("COEF")).doubleValue();
            total += ((Number) n.get("NOTE")).doubleValue() * c;
            coefs += c;
        }
        q.setAttribute("eleve", eleve.get(0).get("LABEL"));
        q.setAttribute("bulletinNotes", lignes);
        q.setAttribute("moyenne", coefs == 0 ? 0.0 : total / coefs);
    }

    @Override
    protected void agir(String action, String id, Object moi, HttpServletRequest q) {
        switch (action) {
            case "addEtu" -> Db.exec("insert into STUDENTS(FIRST_NAME_STUDENT,LAST_NAME_STUDENT,DATE_BIRTH_STUDENT,EMAIL,PHONE) values(?,?,?,?,?)",
                    v(q, "prenom"), v(q, "nom"), v(q, "date"), v(q, "email"), v(q, "tel"));
            case "editEtu" -> Db.exec("update STUDENTS set EMAIL=coalesce(?,EMAIL), PHONE=coalesce(?,PHONE), ID_GROUPE=coalesce(?,ID_GROUPE) where ID_STUDENT=?",
                    v(q, "email"), v(q, "tel"), v(q, "groupe"), id);
            case "delEtu" -> { Db.exec("delete from GRADES where ID_STUDENT=?", id); Db.exec("delete from STUDENTS where ID_STUDENT=?", id); }
            case "addProf" -> Db.exec("insert into PROFESSORS(FIRST_NAME_PROFESSOR,LAST_NAME_PROFESSOR,EMAIL_PROFESSOR) values(?,?,?)",
                    v(q, "prenom"), v(q, "nom"), v(q, "email"));
            case "delProf" -> Db.exec("delete from PROFESSORS where ID_PROFESSOR=?", id);
            case "addMat" -> Db.exec("insert into SUBJECTS(NAME_SUBJECT,HOURS,ID_PROFESSOR,COEF) values(?,?,?,coalesce(?,1))",
                    v(q, "nom"), v(q, "heures"), v(q, "prof"), v(q, "coef"));
            case "editMat" -> Db.exec("update SUBJECTS set HOURS=coalesce(?,HOURS), ID_PROFESSOR=coalesce(?,ID_PROFESSOR), COEF=coalesce(?,COEF) where ID_SUBJECT=?",
                    v(q, "heures"), v(q, "prof"), v(q, "coef"), id);
            case "delMat" -> { Db.exec("delete from GRADES where ID_SUBJECT=?", id); Db.exec("delete from SUBJECTS where ID_SUBJECT=?", id); }
            case "addGroupe" -> Db.exec("insert into GROUPES(NAME_GROUPE) values(?)", v(q, "nom"));
            case "addAbs" -> Db.exec("insert into ABSENCES(ID_STUDENT,ID_SUBJECT,DATE_ABSENCE) values(?,?,?)", v(q, "etudiant"), v(q, "matiere"), v(q, "date"));
            case "justifier" -> Db.exec("update ABSENCES set JUSTIFIED=true where ID_ABSENCE=?", id);
            case "delAbs" -> Db.exec("delete from ABSENCES where ID_ABSENCE=?", id);
            case "addCours" -> Db.exec("insert into SCHEDULE(ID_GROUPE,ID_SUBJECT,DAY_NAME,START_AT,END_AT,ROOM) values(?,?,?,?,?,?)",
                    v(q, "groupe"), v(q, "matiere"), v(q, "jour"), v(q, "debut"), v(q, "fin"), v(q, "salle"));
            case "delCours" -> Db.exec("delete from SCHEDULE where ID_COURSE=?", id);
            case "addAnnonce" -> Db.exec("insert into ANNOUNCEMENTS(AUTHOR,CONTENT) values('Administration',?)", v(q, "texte"));
            case "delAnnonce" -> Db.exec("delete from ANNOUNCEMENTS where ID_ANNOUNCEMENT=?", id);
            default -> { }
        }
    }
}
