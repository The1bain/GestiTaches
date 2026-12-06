
const test = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");

const fichier = path.join(__dirname, "..", "frontend", "index.html");

test("Le fichier HTML de GestiTaches existe", () => {
    assert.equal(fs.existsSync(fichier), true);
});

test("Le formulaire de creation de tache existe", () => {
    const html = fs.readFileSync(fichier, "utf8");
    assert.match(html, /id="form-tache"/);
});

test("La liste des taches existe", () => {
    const html = fs.readFileSync(fichier, "utf8");
    assert.match(html, /id="liste-taches"/);
});


const fichierJS = path.join(
  __dirname, "..", "frontend", "app.js"
);

test("Le fichier JavaScript existe", () => {
  assert.equal(fs.existsSync(fichierJS), true);
});

test("Le JavaScript est connecté au HTML", () => {
  const html = fs.readFileSync(fichier, "utf8");

  assert.match(
    html,
    /<script[^>]+src=["']app\.js["'][^>]*><\/script>/
  );
});

test("Le titre est obligatoire", () => {
  const html = fs.readFileSync(fichier, "utf8");

  assert.match(
    html,
    /<input[^>]*id="titre"[^>]*required/
  );
});

test("Le JavaScript gère la soumission", () => {
  const js = fs.readFileSync(fichierJS, "utf8");

  assert.match(js, /addEventListener\("submit"/);
  assert.match(js, /preventDefault\(\)/);
});

test("Le JavaScript utilise localStorage", () => {
  const js = fs.readFileSync(fichierJS, "utf8");

  assert.match(js, /localStorage\.setItem/);
  assert.match(js, /localStorage\.getItem/);
});

test("Le JavaScript affiche les tâches", () => {
  const js = fs.readFileSync(fichierJS, "utf8");

  assert.match(js, /afficherTaches\(\)/);
  assert.match(js, /liste\.appendChild/);
});

test("Le JavaScript refuse un titre vide", () => {
  const js = fs.readFileSync(fichierJS, "utf8");

  assert.match(js, /if \(!titre\)/);
});
