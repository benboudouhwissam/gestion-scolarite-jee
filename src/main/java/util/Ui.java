package util;

import java.util.List;
import java.util.Map;

public class Ui {
    @SuppressWarnings("unchecked")
    private static List<Map<String, Object>> rows(Object o) { return (List<Map<String, Object>>) o; }

    // cols : "COLONNE:Titre,..."  ;  del : action de suppression (ou null)
    public static String table(Object data, String cols, String del) {
        StringBuilder b = new StringBuilder("<div class='carte table-responsive mb-3'><table class='table mb-0'><tr>");
        for (String c : cols.split(",")) b.append("<th>").append(c.split(":")[1]).append("</th>");
        b.append("<th></th></tr>");
        for (Map<String, Object> r : rows(data)) {
            b.append("<tr>");
            for (String c : cols.split(",")) b.append("<td>").append(Db.h(r.get(c.split(":")[0]))).append("</td>");
            b.append("<td class='text-end'>");
            if (del != null) b.append("<form method='post' onsubmit=\"return confirm('Supprimer ?')\"><input type='hidden' name='action' value='")
                    .append(del).append("'><button class='btn btn-sm btn-outline-danger' name='id' value='").append(r.get("ID")).append("'>Supprimer</button></form>");
            b.append("</td></tr>");
        }
        return b.append("</table></div>").toString();
    }

    public static String chart(Object data, String titre) {
        StringBuilder l = new StringBuilder(), v = new StringBuilder();
        for (Map<String, Object> r : rows(data)) {
            l.append(Db.h(r.get("LABEL"))).append('|');
            v.append(r.get("V")).append('|');
        }
        return "<div class='col-lg-6'><div class='carte'><h6>" + titre + "</h6><canvas data-labels=\"" + l + "\" data-values='" + v + "'></canvas></div></div>";
    }

    // champ : "nom|Libellé|type"
    public static String input(String champ) {
        String[] c = champ.split("\\|");
        return "<div class='col-md'><input class='form-control' name='" + c[0] + "' placeholder='" + c[1] + "' title='" + c[1]
                + "' type='" + c[2] + "' step='any'></div>";
    }

    // liste déroulante : les lignes ont les colonnes ID et LABEL
    public static String select(String name, String label, Object data) {
        StringBuilder b = new StringBuilder("<div class='col-md'><select class='form-select' name='" + name + "'><option value=''>" + label + "</option>");
        for (Map<String, Object> r : rows(data))
            b.append("<option value='").append(r.get("ID")).append("'>").append(Db.h(r.get("LABEL"))).append("</option>");
        return b.append("</select></div>").toString();
    }

    public static String form(String action, String titre, String... champs) {
        return "<form method='post' class='carte mb-3'><h6>" + titre + "</h6><input type='hidden' name='action' value='" + action
                + "'><div class='row g-2'>" + String.join("", champs)
                + "<div class='col-md-auto'><button class='btn btn-primary'>Valider</button></div></div></form>";
    }
}
