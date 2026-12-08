
"use strict";

document.addEventListener("DOMContentLoaded", () => {
  const formulaire = document.getElementById("form-tache");
  const liste = document.getElementById("liste-taches");
  const messageVide = document.getElementById("message-vide");

  const CLE_STOCKAGE = "gestitaches.taches";

  function chargerTaches() {
    try {
      const donnees = JSON.parse(
        localStorage.getItem(CLE_STOCKAGE) || "[]"
      );
      return Array.isArray(donnees) ? donnees : [];
    } catch {
      return [];
    }
  }

  let taches = chargerTaches();

  function enregistrerTaches() {
    localStorage.setItem(CLE_STOCKAGE, JSON.stringify(taches));
  }

  function afficherTaches() {
    liste.replaceChildren();

    taches.forEach((tache) => {
      const element = document.createElement("li");

      const titre = document.createElement("strong");
      titre.textContent = tache.titre;
      element.appendChild(titre);

      // Afficher le statut
      const statut = document.createElement("span");
      statut.textContent = tache.terminee
        ? " — Terminée"
        : " — À faire";
      element.appendChild(statut);

      // Marquer une tâche comme terminée
      if (!tache.terminee) {
        const boutonTerminer = document.createElement("button");
        boutonTerminer.textContent = "Terminer";

        boutonTerminer.addEventListener("click", () => {
          tache.terminee = true;

          try {
            enregistrerTaches();
          } catch {
            tache.terminee = false;
            alert("Impossible d'enregistrer le statut.");
            return;
          }

          afficherTaches();
        });

        element.appendChild(boutonTerminer);
      }

      // Supprimer une tâche avec confirmation
      const boutonSupprimer = document.createElement("button");
      boutonSupprimer.textContent = "Supprimer";

      boutonSupprimer.addEventListener("click", () => {
        const confirmation = confirm(
          "Voulez-vous vraiment supprimer cette tâche ?"
        );

        if (!confirmation) {
          return;
        }

        const anciennesTaches = [...taches];

        taches = taches.filter(
          (item) => item.id !== tache.id
        );

        try {
          enregistrerTaches();
        } catch {
          taches = anciennesTaches;
          alert("Impossible de supprimer la tâche.");
          return;
        }

        afficherTaches();
      });

      element.appendChild(boutonSupprimer);

      // Afficher la description
      if (tache.description) {
        const description = document.createElement("p");
        description.textContent = tache.description;
        element.appendChild(description);
      }

      // Afficher la date d'échéance
      if (tache.date) {
        const echeance = document.createElement("small");
        echeance.textContent = "Échéance : " + tache.date;
        element.appendChild(echeance);
      }

      liste.appendChild(element);
    });

    messageVide.hidden = taches.length > 0;
  }

  // Créer une nouvelle tâche
  formulaire.addEventListener("submit", (evenement) => {
    evenement.preventDefault();

    const titre = document.getElementById("titre").value.trim();
    const description = document
      .getElementById("description").value.trim();
    const date = document.getElementById("date").value;

    if (!titre) {
      alert("Le titre de la tâche est obligatoire.");
      return;
    }

    const nouvelleTache = {
      id: crypto.randomUUID(),
      titre,
      description,
      date,
      terminee: false
    };

    taches.push(nouvelleTache);

    try {
      enregistrerTaches();
    } catch {
      taches.pop();
      alert("Impossible d'enregistrer la tâche.");
      return;
    }

    afficherTaches();
    formulaire.reset();
  });

  afficherTaches();
});
