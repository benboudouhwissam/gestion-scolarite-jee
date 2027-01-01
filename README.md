# Gestion de scolarité (Java EE)

Application web de gestion de scolarité avec trois espaces : administration, professeur et étudiant.

## Fonctionnalités

| Espace | Fonctions principales |
|---|---|
| Administration | Gestion des étudiants, professeurs, matières et absences, salaires, statistiques, bulletins |
| Professeur | Saisie et modification des notes, matières, rémunération, messages |
| Étudiant | Consultation des notes, moyenne, absences, envoi de messages aux professeurs |

## Technologies

- Java 17
- Servlets et JSP (Jakarta EE), architecture MVC
- JDBC et MySQL
- Apache Tomcat 10.1
- Bootstrap 5 et Chart.js (chargés depuis Internet)

## Structure

    src/main/java
      dao/       accès aux données
      service/   calculs (moyennes, salaires)
      mvc/       contrôleurs
      util/      outils (base de données, affichage)
    src/main/webapp
      WEB-INF/views/   pages JSP
      WEB-INF/lib/     driver MySQL

## Installation

1. Cloner le dépôt.
2. Créer la base `DB_SCOLARITE_ISI_GA` dans MySQL et importer `sql/database.sql`.
3. Vérifier les identifiants MySQL dans les classes d'accès aux données (par défaut : `root`, sans mot de passe).
4. Vérifier que `mysql-connector-java-8.0.13.jar` est dans `WEB-INF/lib`.
5. Lancer avec Tomcat 10.1 (Eclipse, ou IntelliJ IDEA avec Smart Tomcat).
6. Ouvrir `http://localhost:8080/DemoMVC/login`.

## Remarque

Projet scolaire. Le compte administrateur de démonstration est défini dans le code : à changer avant toute utilisation réelle.
