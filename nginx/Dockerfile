# Image officielle Nginx
FROM nginx:alpine

# Suppression de la configuration par défaut
RUN rm /etc/nginx/conf.d/default.conf

# Copie de notre configuration personnalisée
COPY nginx/default.conf /etc/nginx/conf.d/default.conf

# Copie des fichiers frontend
COPY index.html script.js style.css /usr/share/nginx/html/

# Port HTTP
EXPOSE 80