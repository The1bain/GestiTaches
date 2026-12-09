
"use strict";

document.addEventListener("DOMContentLoaded", () => {
  const formulaire = document.getElementById("form-tache");
  const liste = document.getElementById("liste-taches");
  const messageVide = document.getElementById("message-vide");
  const filtreStatut = document.getElementById("filtre-statut");
  const rechercheTache = document.getElementById("recherche-tache");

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

  // Filtrer les tâches par statut et par titre
  function obtenirTachesFiltrees() {
    const recherche = rechercheTache.value
      .trim()
      .toLocaleLowerCase("fr");

    return taches.filter((tache) => {
      const correspondTitre = tache.titre
        .toLocaleLowerCase("fr")
        .includes(recherche);

      const correspondStatut =
        filtreStatut.value === "toutes" ||
        (filtreStatut.value === "encours" && !tache.terminee) ||
        (filtreStatut.value === "terminees" && tache.terminee);

      return correspondTitre && correspondStatut;
    });
  }

  function afficherDetails(tache) {
    liste.hidden = true;
    messageVide.hidden = true;

    const anciensDetails = document.getElementById("details-tache");
    if (anciensDetails) anciensDetails.remove();

    const details = document.createElement("div");
    details.id = "details-tache";

    const titre = document.createElement("h3");
    titre.textContent = tache.titre;

    const description = document.createElement("p");
    description.textContent =
      "Description : " + (tache.description || "Aucune description");

    const echeance = document.createElement("p");
    echeance.textContent =
      "Échéance : " + (tache.date || "Non définie");

    const statut = document.createElement("p");
    statut.textContent =
      "Statut : " + (tache.terminee ? "Terminée" : "À faire");

    const boutonRetour = document.createElement("button");
    boutonRetour.textContent = "Retour";

    boutonRetour.addEventListener("click", () => {
      details.remove();
      liste.hidden = false;
      afficherTaches();
    });

    details.append(
      titre,
      description,
      echeance,
      statut,
      boutonRetour
    );

    liste.after(details);
  }

  function afficherTaches() {
    liste.replaceChildren();

    const tachesFiltrees = obtenirTachesFiltrees();

    tachesFiltrees.forEach((tache) => {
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

      // Consulter les détails
      const boutonDetails = document.createElement("button");
      boutonDetails.textContent = "Détails";

      boutonDetails.addEventListener("click", () => {
        afficherDetails(tache);
      });

      element.appendChild(boutonDetails);

      // Modifier une tâche
      const boutonModifier = document.createElement("button");
      boutonModifier.textContent = "Modifier";

      boutonModifier.addEventListener("click", () => {
        const nouveauTitre = prompt(
          "Modifier le titre :", tache.titre
        );

        if (nouveauTitre === null) return;

        if (!nouveauTitre.trim()) {
          alert("Le titre ne peut pas être vide.");
          return;
        }

        const nouvelleDescription = prompt(
          "Modifier la description :", tache.description || ""
        );

        if (nouvelleDescription === null) return;

        const nouvelleDate = prompt(
          "Modifier la date (AAAA-MM-JJ) :", tache.date || ""
        );

        if (nouvelleDate === null) return;

        if (
          nouvelleDate &&
          !/^\d{4}-\d{2}-\d{2}$/.test(nouvelleDate)
        ) {
          alert("Format de date invalide.");
          return;
        }

        const anciennesValeurs = {
          titre: tache.titre,
          description: tache.description,
          date: tache.date
        };

        tache.titre = nouveauTitre.trim();
        tache.description = nouvelleDescription.trim();
        tache.date = nouvelleDate;

        try {
          enregistrerTaches();
        } catch {
          Object.assign(tache, anciennesValeurs);
          alert("Impossible d'enregistrer les modifications.");
          return;
        }

        afficherTaches();
      });

      element.appendChild(boutonModifier);

      // Supprimer une tâche avec confirmation
      const boutonSupprimer = document.createElement("button");
      boutonSupprimer.textContent = "Supprimer";

      boutonSupprimer.addEventListener("click", () => {
        if (!confirm("Voulez-vous vraiment supprimer cette tâche ?")) {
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

    if (!liste.hidden) {
      messageVide.hidden = tachesFiltrees.length > 0;

      if (tachesFiltrees.length === 0) {
        messageVide.textContent = rechercheTache.value.trim()
          ? "Aucune tâche trouvée."
          : "Aucune tâche enregistrée pour le moment.";
      }
    }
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

  // Actualiser la liste lorsque le filtre change
  filtreStatut.addEventListener("change", afficherTaches);

  // Rechercher automatiquement pendant la saisie
  rechercheTache.addEventListener("input", afficherTaches);

  afficherTaches();
});
