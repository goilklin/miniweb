Ce projet est un exemple censé représenter les étapes principales du DevOps, de la création d'une application web sans framework en local à sa conteneurisation 
avec Docker, son déploiement sur un serveur distant et sa mise en production avec Docker Compose, le tout en respectant les bonnes pratiques DevOps (sécurité,
Healthcheck, Diagnostics, backups, CI/CD)

Les étapes du projet seront retrouvées dans ce README, mais les fichiers ne correspondront qu'a l'état final du projet. 

Etapes couvertes : conteneurisation, réseau, reverse proxy, orchestration Compose et persistance MySQL.

l'application est composée d'un frontend (Nginx), d'un backend (Java) et d'une base de données (MySQL).

---------------------------------------------------------------------------------------------------------------

Pour commencer ce projet, il faut une base de données MySQL "miniweb" avec un utilisateur "miniweb_app'@'localhost" et un mot de passe.
Le Main va se connecter à la DB MySQL et lancer HTTPServerConnection qui va choisir au hasard une ligne de la base de données et la renvoyer 
comme réponse à la requête HTTP faite au backend lorsqu'on clique sur le bouton "Backend" du html. La requête SQL est faite avc ReponseDAO.java. 

On compile avec : javac --add-modules jdk.httpserver -cp "lib/*" -d out $(find src -name "*.java")
On lance le serveur sur un terminal avec : java --add-modules jdk.httpserver -cp "out:lib/*" minimweb.backend.src.Main
On vérifie que tout marche avec :  ss -ltnp | grep 8080 ET curl.exe -i http://127.0.0.1:8080/api/reponse (windows Powershell, projet fait avec WSL)

---------------------------------------------------------------------------------------------------------------

Partie Docker pour préparer le Compose :

Trois conteneurs
Frontend

Nginx
Port 8000


Backend

Java
Port 8080


Database

MySQL
Port 3306



Network Docker, Port publié 8000 : 
Nginx
(Frontend)

Java
Alias : backend

MySQL
Nom réseau : mysql

---------------------------------------------------------------------------------------------------------------

Une fois le Docker Compose créé, Les conteneurs précédents sont arrêtés afin que tout tourne via Docker Compose. 

Dans mon docker compose : 
- Nginx pour servir le frontend et faire office de reverse proxy.
- Java pour gérer les requêtes applicatives.
- MySQL pour stocker les données.
- Un réseau Docker privé pour les communications entre services.
- Un volume persistant pour les données MySQL.
- Un fichier .env pour isoler les secrets de la configuration versionnée.

----------------------------------------------------------------------------------------------------------------

feuille de route pour la suite : 

1	Sécurité Docker : Utilisateurs non-root, privilèges minimaux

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

2	Healthchecks : Surveiller les trois services


3	Logs : Faciliter le diagnostic
4	Ressources : CPU, mémoire et redémarrage
5	Images Docker : Optimisation et versionnage
6	Sauvegardes MySQL : Backup et restauration
7	CI/CD : Automatisation avec GitHub Actions
8	Déploiement cloud : AWS ou GCP