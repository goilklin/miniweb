Ce projet est un exemple ayant pour but à terme de représenter les différentes pratiques du DevOps.
De la création d'une application web sans framework en local à sa conteneurisation avec Docker, son déploiement sur un serveur distant et sa mise en production, le tout en respectant les bonnes pratiques DevOps (sécurité, Healthcheck, Diagnostics, backups, CI/CD, cloud)

Les étapes du projet seront retrouvées dans ce README, mais les fichiers ne correspondront qu'a l'état actuel du projet. 

l'application web de départ est composée d'un frontend (Nginx), d'un backend (Java) et d'une base de données (MySQL).

Feuille de route globale : 

1 - Création d'une application web basique sans framework comme environnement de travail initial (HTML, CSS, JS, Java, MySQL).
2 - Conteneurisation simple : Docker, Dockerfile, réseau, reverse proxy, persistance MySQL.
3 - Orchestration avec Docker Compose : multi-conteneurs, réseau privé, volume persistant, fichier .env pour les secrets.
4 - Sécurité Docker : Utilisateurs non-root, privilèges minimaux
5 - Healthchecks : Surveiller les trois services
6 - CI/CD : Automatisation avec GitHub Actions
7 - Déploiement cloud : AWS, GCP ou  Azure
8 - CD - Continuous development
9 - Amélioration du frontend et backend avec des frameworks (Spring Boot, React, Angular, Vue, etc.) <- étape actuelle du projet

---------------------------------------------------------------------------------------------------------------

1 - Création d'une application web basique sans framework comme environnement de travail initial (HTML, CSS, JS, Java, MySQL).

Breve description de l'application et son fonctionnement (point de départ du projet, création de l'environnement de travail) :

Pour intitialiser ce projet, il faut une base de données MySQL "miniweb" avec un utilisateur "miniweb_app'@'localhost" et un mot de passe.
Le Main.java du backend va se connecter à la DB MySQL et lancer HTTPServerConnection.java qui va choisir au hasard une ligne de la base de données et la renvoyer comme réponse à la requête HTTP faite au backend lorsqu'on clique sur le bouton "Backend" du html. La requête SQL est faite avc ReponseDAO.java. 

On compile avec : javac --add-modules jdk.httpserver -cp "lib/*" -d out $(find src -name "*.java")
On lance le serveur sur un terminal avec : java --add-modules jdk.httpserver -cp "out:lib/*" minimweb.backend.src.Main
On vérifie que tout marche avec :  ss -ltnp | grep 8080 ET curl.exe -i http://127.0.0.1:8080/api/reponse (windows Powershell, projet fait avec WSL)

---------------------------------------------------------------------------------------------------------------

2 - Conteneurisation simple : Docker, Dockerfile, réseau, reverse proxy, persistance MySQL.

Partie Docker simple pour préparer le Compose :

Trois conteneurs : 

- Frontend
-> Nginx Port 8000

- Backend
-> Java Port 8080

- Database
-> MySQL Port 3306



Network Docker : Port publié 8000 : Nginx (Frontend)

Java Alias : backend

MySQL Nom réseau : mysql

---------------------------------------------------------------------------------------------------------------

3 - Orchestration avec Docker Compose : multi-conteneurs, réseau privé, volume persistant, fichier .env pour les secrets.

Une fois le Docker Compose créé, Les conteneurs précédents sont arrêtés afin que tout tourne via Docker Compose. 

Dans mon docker compose : 
- Nginx pour servir le frontend et faire office de reverse proxy.
- Java pour gérer les requêtes applicatives.
- MySQL pour stocker les données.
- Un réseau Docker privé pour les communications entre services.
- Un volume persistant pour les données MySQL.
- Un fichier .env pour isoler les secrets de la configuration versionnée.

----------------------------------------------------------------------------------------------------------------

Rappel - feuille de route pour la suite : 

4 - Sécurité Docker : Utilisateurs non-root, privilèges minimaux
5 - Healthchecks : Surveiller les trois services
6 - CI/CD : Automatisation avec GitHub Actions
7 - Déploiement cloud : AWS ou GCP
8 - Incorporation d'agents IA
9 - Amélioration du frontend et backend avec des frameworks (Spring Boot, React, Angular, Vue, etc.)

----------------------------------------------------------------------------------------------------------------

4 - Sécurité Docker : Utilisateurs non-root, privilèges minimaux


Avec Docker inspect et Docker top, on vérifie les utilisateurs ayant les permissions pour chaque conteneur.
Le backend Java est exécuté en utilisateur root, ce qu'il faut changer.
On modifie les dockerfile afin de créer un utilisateur non-root et de l'utiliser pour exécuter le backend Java.

- Nouveau user dans le Dockerfile backend
- reconstruction de l'image java uniquement : docker compose build backend
- redemarrage du conteneur backend uniquement : docker compose up -d --no-deps backend 
- verification : docker compose exec backend whoami
- modifier les privilèges Linux du backend dans le Compose.yaml (protection supplémentaire)
- On recrée pour finir le conteneur backend avec : docker compose up -d --no-deps backend

Avec ça, on a un backend Java qui tourne avec un utilisateur non-root, ce qui est une bonne pratique de sécurité. Le processus applicatif peut utiliser 
son code mais pas le réécrire, et les modifications concentrées sur le backend n'ont pas eu d'impact sur les autres conteneurs.

Idem frontend Nginx, on fait attention aux ports d'écoute et aux privilèges (processus maître).

----------------------------------------------------------------------------------------------------------------

5 - Healthchecks : Surveiller les trois services


On vérifie que les applications contenues dans chaque conteneur soit healthy pour différencier un conteneur qui tourne mais dont l'application est plantée.

MySQL est déjà surveillé : 
- Vérification toutes les 5 secondes.
- Délai maximal de 5 secondes
- Période de démarrage de 30 secondes
- 20 tentatives avant de déclarer le service en échec

On ajoute des healthchecks similaires pour le backend et le frontend dans le fichier compose.yaml .

PARTIES OPTIONELLES (POUR PLUS TARD)
- Logs : Faciliter le diagnostic
- Ressources : CPU, mémoire et redémarrage
- Images Docker : Optimisation et versionnage
- Sauvegardes MySQL : Backup et restauration

----------------------------------------------------------------------------------------------------------------

6 - CI/CD : Automatisation avec GitHub Actions

CI : 

Déclenchement à chaque push sur main et à chaque pull request vers main.

-> Récupération du dépôt.
-> Préparation des variables d'environnement fictives.
-> Vérification de la configuration Docker Compose.
-> Construction de l'image backend (et compilation Java).
-> Construction de l'image frontend.
-> Verification d'execution correcte.
-> Publication automatique des images Docker sur GitHub Container Registry (GHCR)
-> Package public disponible sur github


----------------------------------------------------------------------------------------------------------------


7 - Déploiement cloud : GCP

Optimisation des coûts

machine choisie : 
- Type de machine : e2-medium
- Architecture : x86_64
- Système : Ubuntu Server 24.04 LTS
- IP publique : 34.155.134.182

Configuration d'un environnement de production séparé (compose.prod.yaml) 


----------------------------------------------------------------------------------------------------------------


8 - CD : Continuous development

- Sécurisation des connexions SSH avec OS Login et IAP.
- Configuration de Workload Identity Federation (OIDC) entre GitHub Actions et GCP, sans clé de service permanente.
- Création d'un compte de service dédié miniweb-deployer avec permissions.
- Adaptation de Compose pour déployer des images Docker versionnées par SHA de commit.

Pipeline GitHub Actions :

a. Build : validation, construction et tests.

b. Publish : publication des images backend et frontend sur GHCR.

c. Deploy : authentification GCP, connexion SSH via IAP, récupération des images et mise à jour des conteneurs.

-> Résultat : chaque push sur main déclenche automatiquement le déploiement de la nouvelle version sur GCP, sans interrompre ni réinitialiser la base MySQL.


----------------------------------------------------------------------------------------------------------------


9 - Amélioration du frontend et backend avec des frameworks (Spring Boot, Angular)

Migration et modernisation du frontend vers Angular :

--> ### Avancement actuel du projet ### <--
