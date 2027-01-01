<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="util.Ui" %>
<%@ include file="haut.jspf" %>
<h1>Espace étudiant</h1>
<% double m = (Double) request.getAttribute("moyenne"); %>
<div class="carte">Moyenne : <b><%= String.format("%.2f", m) %></b> · Mention : <b><%= m >= 16 ? "Très bien" : m >= 14 ? "Bien" : m >= 12 ? "Assez bien" : m >= 10 ? "Passable" : "Non validé" %></b></div>
<ul class="nav nav-pills gap-2 my-4">
<li><button class="nav-link active" data-bs-toggle="pill" data-bs-target="#t0">Mes notes</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t1">Mes absences</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t2">Professeurs</button></li>
<li><button class="nav-link" data-bs-toggle="pill" data-bs-target="#t3">Compte</button></li>
</ul><div class="tab-content">
<section class="tab-pane fade show active" id="t0">
<%= Ui.table(request.getAttribute("notes"), "MATIERE:Matière,NOTE:Note / 20", null) %></section>
<section class="tab-pane fade" id="t1">
<%= Ui.table(request.getAttribute("absences"), "MATIERE:Matière,JOUR:Date,JUSTIFIEE:Justifiée", null) %></section>
<section class="tab-pane fade" id="t2">
<%= Ui.form("message", "Contacter un professeur", Ui.select("prof", "Professeur", request.getAttribute("profs")), Ui.input("texte|Votre message|text")) %>
<%@ include file="messages.jspf" %>
<%= Ui.table(request.getAttribute("profs"), "LABEL:Professeur,EMAIL:E-mail", null) %></section>
<section class="tab-pane fade" id="t3">
<%= Ui.form("password", "Changer mon mot de passe", Ui.input("mdp|Nouveau mot de passe|password")) %></section></div>
<%@ include file="bas.jspf" %>
