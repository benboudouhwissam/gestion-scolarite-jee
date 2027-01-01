<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="haut.jspf" %>
<div class="row g-4 align-items-stretch mt-2" style="min-height:75vh">
  <div class="col-lg-7 d-none d-lg-flex">
    <div class="visuel d-flex flex-column justify-content-between w-100">
      <div class="fw-bold fs-4">Campus</div>
      <div>
        <h1>Toute votre scolarité,<br>au même endroit.</h1>
        <p class="opacity-75 fs-5">Notes, absences, matières et échanges avec les professeurs.</p>
      </div>
      <div class="d-flex gap-4 small opacity-75"><span>Étudiants</span><span>Professeurs</span><span>Administration</span></div>
    </div>
  </div>
  <div class="col-lg-5 d-flex align-items-center">
    <form method="post" class="carte w-100 p-4 p-md-5">
      <h1 class="mt-0 mb-1">Bon retour</h1>
      <p class="text-secondary mb-4">Choisissez votre espace et connectez-vous.</p>
      <div class="btn-group w-100 mb-3">
        <input class="btn-check" type="radio" name="role" id="r1" value="etudiant" checked><label class="btn btn-outline-secondary" for="r1">Étudiant</label>
        <input class="btn-check" type="radio" name="role" id="r2" value="prof"><label class="btn btn-outline-secondary" for="r2">Professeur</label>
        <input class="btn-check" type="radio" name="role" id="r3" value="admin"><label class="btn btn-outline-secondary" for="r3">Admin</label>
      </div>
      <input class="form-control mb-3" type="email" name="email" id="email" placeholder="Adresse e-mail" required>
      <div class="input-group mb-4">
        <input class="form-control" type="password" name="mdp" id="mdp" placeholder="Mot de passe" required>
        <button class="btn btn-outline-secondary" type="button" id="voir">Afficher</button>
      </div>
      <button class="btn btn-primary w-100">Se connecter</button>
    </form>
  </div>
</div>
<script>
  // l'administration n'a pas d'e-mail
  document.querySelectorAll('[name=role]').forEach(r => r.onchange = () => {
    const champ = document.getElementById('email');
    champ.hidden = r.value === 'admin';
    champ.required = r.value !== 'admin';
  });
  document.getElementById('voir').onclick = e => {
    const m = document.getElementById('mdp');
    m.type = m.type === 'password' ? 'text' : 'password';
    e.target.textContent = m.type === 'password' ? 'Afficher' : 'Masquer';
  };
</script>
<%@ include file="bas.jspf" %>
