<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="util.Ui" %>
<%@ include file="haut.jspf" %>
<h1>Administration</h1>
<ul class="nav nav-pills gap-2 my-4">
<li><button class="nav-link active" data-bs-toggle="pill" data-bs-target="#t0">Étudiants</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t1">Professeurs</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t2">Matières</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t3">Absences</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t4">Salaires</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t5">Messages</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t6">Statistiques</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t7">Bulletins</button></li>
</ul><div class="tab-content">
<section class="tab-pane fade show active" id="t0">
<%= Ui.form("addEtu", "Ajouter un étudiant", Ui.input("prenom|Prénom|text"), Ui.input("nom|Nom|text"), Ui.input("date|Naissance|date"), Ui.input("email|E-mail|email"), Ui.input("tel|Téléphone|text")) %>
<%= Ui.form("editEtu", "Modifier un étudiant", Ui.select("id", "Étudiant", request.getAttribute("etudiants")), Ui.input("email|Nouvel e-mail|email"), Ui.input("tel|Nouveau téléphone|text"), Ui.select("groupe", "Groupe", request.getAttribute("groupes"))) %>
<%= Ui.table(request.getAttribute("etudiants"), "LABEL:Nom,EMAIL:E-mail,PHONE:Téléphone,NAISSANCE:Naissance", "delEtu") %>
<%= Ui.form("addGroupe", "Ajouter un groupe", Ui.input("nom|Nom du groupe|text")) %>
<%= Ui.table(request.getAttribute("groupes"), "LABEL:Groupe,EFFECTIF:Effectif", null) %></section>
<section class="tab-pane fade" id="t1">
<%= Ui.form("addProf", "Ajouter un professeur", Ui.input("prenom|Prénom|text"), Ui.input("nom|Nom|text"), Ui.input("email|E-mail|email")) %>
<%= Ui.table(request.getAttribute("profs"), "LABEL:Nom,EMAIL:E-mail", "delProf") %></section>
<section class="tab-pane fade" id="t2">
<%= Ui.form("addMat", "Ajouter une matière", Ui.input("nom|Matière|text"), Ui.input("heures|Heures|number"), Ui.select("prof", "Professeur", request.getAttribute("profs"))) %>
<%= Ui.form("editMat", "Modifier une matière", Ui.select("id", "Matière", request.getAttribute("matieres")), Ui.input("heures|Heures|number"), Ui.select("prof", "Professeur", request.getAttribute("profs"))) %>
<%= Ui.table(request.getAttribute("matieres"), "LABEL:Matière,HEURES:Heures,PROF:Professeur", "delMat") %></section>
<section class="tab-pane fade" id="t3">
<%= Ui.form("addAbs", "Ajouter une absence", Ui.select("etudiant", "Étudiant", request.getAttribute("etudiants")), Ui.select("matiere", "Matière", request.getAttribute("matieres")), Ui.input("date|Date|date")) %>
<%= Ui.form("justifier", "Justifier une absence (numéro)", Ui.input("id|Numéro|number")) %>
<%= Ui.table(request.getAttribute("absences"), "ID:N°,ETUDIANT:Étudiant,MATIERE:Matière,JOUR:Date,JUSTIFIEE:Justifiée", "delAbs") %></section>
<section class="tab-pane fade" id="t4">
<%@ include file="etat.jspf" %>
</section>
<section class="tab-pane fade" id="t5">
<%@ include file="messages.jspf" %>
</section>

<section class="tab-pane fade" id="t6">
<%@ include file="stats.jspf" %>
</section>

<section class="tab-pane fade" id="t7">
<%@ include file="bulletin.jspf" %>
</section></div>
<%@ include file="bas.jspf" %>
