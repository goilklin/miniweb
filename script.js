// On récupère le bouton js du index.html
const boutonJS = document.getElementById("bouton-js");
const boutonJava = document.getElementById("bouton-java");
const reponseJava = document.getElementById("reponse-java");

// On définit le comportement du bouton JS
boutonJS.addEventListener("click", function() {
    alert("Tu as cliqué sur Backend JavaScript !");
});



boutonJava.addEventListener("click", async () => {

    reponseJava.textContent = "Chargement...";

    try {

        // Envoi d'une requête HTTP au backend Java
        const response = await fetch(
            "http://127.0.0.1:8080/api/reponse"
        );

        // Vérification du statut HTTP
        if (!response.ok) {
            throw new Error("Erreur HTTP : " + response.status);
        }

        // Conversion de la réponse JSON en objet JavaScript
        const data = await response.json();

        // Affichage du message dans la page HTML
        reponseJava.textContent = data.message;

    } catch (error) {

        console.error("Erreur :", error);

        reponseJava.textContent =
            "Impossible de contacter le serveur Java.";
    }
});