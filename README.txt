Pour ce projet, il faut une base de données MySQL "miniweb" avec un utilisateur "miniweb_app'@'localhost" et un mot de passe "mdp".
Le Main va se connecter à la DB MySQL et lancer HTTPServerConnection qui va choisir au hasard une ligne de la base de données et la renvoyer 
comme réponse à la requête HTTP faite au backend lorsqu'on clique sur le bouton "Backend" du frontend. La requête SQL est faite avc ReponseDAO.java. 
On compile avec : javac --add-modules jdk.httpserver -cp "lib/*" -d out $(find src -name "*.java")
On lance le serveur sur un terminal avec : java --add-modules jdk.httpserver -cp "out:lib/*" minimweb.backend.src.Main
On vérifie que tout marche avec :  ss -ltnp | grep 8080 ET curl.exe -i http://127.0.0.1:8080/api/reponse (windows Powershell, projet fait avec WSL)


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