
# ------------ Compilation de l'application ------------

FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

# Copie des sources et de la dépendance JDBC
COPY src ./src
COPY lib ./lib

# Compilation des fichiers Java
RUN javac --add-modules jdk.httpserver \
    -cp "lib/*" \
    -d out \
    $(find src -name "*.java")



# ---------- Exécution de l'application -----------

FROM eclipse-temurin:21-jre

WORKDIR /app

# Récupération des fichiers compilés et du driver JDBC
COPY --from=build /app/out ./out
COPY --from=build /app/lib ./lib

# Création d'un utilisateur et groupe sans privilèges root
RUN groupadd --system appgroup \
    && useradd --system \
       --gid appgroup \
       --no-create-home \
       --shell /usr/sbin/nologin \
       appuser

# Exécution de Java avec cet utilisateur
USER appuser:appgroup

# Port HTTP utilisé par le backend
EXPOSE 8080

# Démarrage du serveur Java
CMD ["java", "--add-modules", "jdk.httpserver", "-cp", "out:lib/*", "minimweb.backend.src.Main"]
