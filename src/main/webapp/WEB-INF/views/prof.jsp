<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="util.Ui" %>
<%@ include file="haut.jspf" %>
<h1>Espace professeur</h1>
<div class="carte">Heures : <b><%= request.getAttribute("heures") %></b> · Rémunération brute : <b><%= request.getAttribute("brut") %> DH</b> · nette : <b><%= request.getAttribute("net") %> DH</b></div>
<ul class="nav nav-pills gap-2 my-4">
<li><button class="nav-link active" data-bs-toggle="pill" data-bs-target="#t0">Notes</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t2">Matières</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t3">Messages</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t4">Compte</button></li>
</ul><div class="tab-content">
<section class="tab-pane fade show active" id="t0">
<%= Ui.form("addNote", "Déposer une note", Ui.select("etudiant", "Étudiant", request.getAttribute("etudiants")), Ui.select("matiere", "Matière", request.getAttribute("matieres")), Ui.input("note|Note sur 20|number")) %>
<%= Ui.form("editNote", "Modifier une note (numéro)", Ui.input("id|Numéro|number"), Ui.input("note|Nouvelle note|number")) %>
<%= Ui.table(request.getAttribute("notes"), "ID:N°,ETUDIANT:Étudiant,MATIERE:Matière,NOTE:Note", "delNote") %></section>
<section class="tab-pane fade" id="t2">
<%= Ui.table(request.getAttribute("matieres"), "LABEL:Matière,HEURES:Heures", null) %></section>
<section class="tab-pane fade" id="t3">
<%@ include file="messages.jspf" %>
</section>
<section class="tab-pane fade" id="t4">
<%= Ui.form("password", "Changer mon mot de passe", Ui.input("mdp|Nouveau mot de passe|password")) %></section></div>
<%@ include file="bas.jspf" %>
